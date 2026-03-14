package jnpf.database.config;

import com.github.yitter.contract.IdGeneratorOptions;
import com.github.yitter.idgen.YitIdHelper;
import jakarta.annotation.PreDestroy;
import jnpf.exception.DataException;
import jnpf.util.CacheKeyUtil;
import jnpf.util.ThreadPoolExecutorUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.support.atomic.RedisAtomicLong;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@Slf4j
@Component
public class IdGeneratorConfig implements InitializingBean {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String ID_IDX = CacheKeyUtil.IDGENERATOR + "Index:";
    //ID缓存有效时间 24小时
    private static final long CACHE_TIMEOUT = 60L * 60 * 24;
    //30分钟续期一次
    private static final long SCHEDULE_TIMEOUT = 60L * 30;
    private static final byte WORKER_ID_BIT_LENGTH = 16;
    // 32767
    private static final int MAX_WORKER_ID_NUMBER = Short.MAX_VALUE;
    private ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;

    private final RedisTemplate<String, Object> redisTemplate;

    private String cacheKey;
    private final AtomicBoolean initialized = new AtomicBoolean(false);

    public IdGeneratorConfig(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * 初始化雪花生成器WorkerID，通过Redis实现集群获取不同的编号
     */
    private void initIdWorker() {
        if (!initialized.compareAndSet(false, true)) {
            log.warn("ID生成器已经初始化过，跳过重复初始化");
            return;
        }

        try {
            short workerId;
            if (redisTemplate != null) {
                workerId = acquireWorkerIdFromRedis();
            } else {
                workerId = (short) RANDOM.nextInt(MAX_WORKER_ID_NUMBER + 1);
                log.warn("Redis模板未初始化，使用随机WorkerId: {}", workerId);
            }

            log.info("当前ID生成器编号: {}", workerId);

            // 配置ID生成器
            IdGeneratorOptions options = new IdGeneratorOptions(workerId);
            options.WorkerIdBitLength = WORKER_ID_BIT_LENGTH;
            YitIdHelper.setIdGenerator(options);

            // 启动定时续期任务
            startRenewalTask();

        } catch (Exception e) {
            log.error("ID生成器初始化失败", e);
            throw new DataException("ID生成器初始化失败: " + e.getMessage());
        }
    }

    /**
     * 从Redis获取WorkerId
     */
    private short acquireWorkerIdFromRedis() {
        RedisAtomicLong redisAtomicLong = new RedisAtomicLong(ID_IDX, redisTemplate.getConnectionFactory());

        for (int attempt = 0; attempt <= MAX_WORKER_ID_NUMBER; attempt++) {
            long atomicValue = redisAtomicLong.getAndIncrement();
            long candidateId = atomicValue % (MAX_WORKER_ID_NUMBER + 1);

            // 重置计数器避免溢出
            if (atomicValue >= MAX_WORKER_ID_NUMBER) {
                try {
                    redisAtomicLong.set(0L);
                } catch (Exception e) {
                    log.warn("重置Redis计数器失败，继续尝试获取WorkerId", e);
                }
            }

            String candidateKey = ID_IDX + candidateId;
            boolean lockAcquired = redisTemplate.opsForValue()
                    .setIfAbsent(candidateKey, System.currentTimeMillis(), CACHE_TIMEOUT, TimeUnit.SECONDS);

            if (lockAcquired) {
                this.cacheKey = candidateKey;
                return (short) candidateId;
            }

            // 随机延时避免惊群效应
            if (attempt > 0) {
                try {
                    Thread.sleep(RANDOM.nextInt(10) + 1L); // 1-10ms随机延时
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new DataException("ID生成器初始化被中断");
                }
            }
        }

        throw new DataException(
                String.format("已尝试获取%d个ID生成器编号，无法获取到可用编号", MAX_WORKER_ID_NUMBER + 1)
        );
    }

    /**
     * 启动定时续期任务
     */
    private void startRenewalTask() {
        scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(
                1,
                r -> {
                    Thread t = ThreadPoolExecutorUtil.getExecutor().getThreadPoolExecutor().getThreadFactory().newThread(r);
                    t.setName("id-generator-renewal-thread");
                    t.setDaemon(true);
                    return t;
                }
        );

        scheduledThreadPoolExecutor.scheduleWithFixedDelay(
                this::renewExpire,
                SCHEDULE_TIMEOUT,
                SCHEDULE_TIMEOUT,
                TimeUnit.SECONDS
        );

        log.info("ID生成器续期任务已启动，续期间隔: {}秒", SCHEDULE_TIMEOUT);
    }

    /**
     * 续期Redis中的WorkerId锁
     */
    private void renewExpire() {
        try {
            if (redisTemplate != null && cacheKey != null) {
                //重新设值, 如果Redis被意外清空或者掉线可以把当前编号重新锁定
                redisTemplate.opsForValue().set(cacheKey, System.currentTimeMillis(), CACHE_TIMEOUT, TimeUnit.SECONDS);
            }
        } catch (Exception e) {
            log.error("续期ID生成器锁失败", e);
        }
    }


    @PreDestroy
    private void onDestroy() {
        try {
            // 正常关闭时删除当前生成器编号
            if (redisTemplate != null && cacheKey != null) {
                redisTemplate.delete(cacheKey);
                log.info("已释放ID生成器锁: {}", cacheKey);
            }
        } catch (Exception e) {
            log.error("释放ID生成器锁失败", e);
        } finally {
            // 关闭定时任务线程池
            if (scheduledThreadPoolExecutor != null) {
                scheduledThreadPoolExecutor.shutdown();
                try {
                    if (!scheduledThreadPoolExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                        scheduledThreadPoolExecutor.shutdownNow();
                    }
                } catch (InterruptedException e) {
                    scheduledThreadPoolExecutor.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override
    public void afterPropertiesSet() {
        initIdWorker();
    }
}
