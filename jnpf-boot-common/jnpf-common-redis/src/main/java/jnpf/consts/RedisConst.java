package jnpf.consts;

import jnpf.util.CacheKeyUtil;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RedisConst {

    private String redisEventKey = "";

    private static final String REDIS_LOCK_4_J_PREFIX = CacheKeyUtil.LOCK;


    public static String getRedisLock4JPrefix() {
        return REDIS_LOCK_4_J_PREFIX;
    }
}
