package jnpf.config;

import com.baomidou.lock.aop.LockAnnotationAdvisor;
import com.baomidou.lock.aop.LockInterceptor;
import org.springframework.aop.Pointcut;
import org.springframework.aop.aspectj.AspectJExpressionPointcut;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

/**
 * Lock4jAop开关
 */
@Configuration(proxyBeanMethods = false)
public class Lock4jAutoConfiguration {

    @Bean
    @ConditionalOnProperty(prefix = "lock4j.aop", name = "enabled", havingValue = "true", matchIfMissing = false)
    public LockAnnotationAdvisor lockAnnotationAdvisor(LockInterceptor lockInterceptor) {
        return createLockAnnotationAdvisor(lockInterceptor);
    }

    private LockAnnotationAdvisor createLockAnnotationAdvisor(LockInterceptor lockInterceptor) {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression("within(jnpf..*) && @annotation(com.baomidou.lock.annotation.Lock4j)");
        return new LockAnnotationAdvisor(lockInterceptor, Ordered.HIGHEST_PRECEDENCE){
            @Override
            public Pointcut getPointcut() {
                return pointcut;
            }
        };
    }

    @Bean
    @ConditionalOnProperty(prefix = "lock4j.aop", name = "enabled", havingValue = "false", matchIfMissing = true)
    public LockAnnotationAdvisor lockAnnotationAdvisor2(LockInterceptor lockInterceptor) {
       return createLockAnnotationAdvisor2(lockInterceptor);
    }


    private LockAnnotationAdvisor createLockAnnotationAdvisor2(LockInterceptor lockInterceptor) {
        AspectJExpressionPointcut pointcut = new AspectJExpressionPointcut();
        pointcut.setExpression("within(jnpf.config.*) && @annotation(com.baomidou.lock.annotation.Lock4j)");
        return new LockAnnotationAdvisor(lockInterceptor, Ordered.HIGHEST_PRECEDENCE){
            @Override
            public Pointcut getPointcut() {
                return pointcut;
            }
        };
    }
}
