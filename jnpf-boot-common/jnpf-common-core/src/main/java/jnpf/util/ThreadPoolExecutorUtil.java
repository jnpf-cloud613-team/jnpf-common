package jnpf.util;

import jnpf.util.context.SpringContext;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;


@Component
public class ThreadPoolExecutorUtil {

    private static ThreadPoolTaskExecutor executor;

    ThreadPoolExecutorUtil(){}

    static{
        executor = SpringContext.getBean(ThreadPoolTaskExecutor.class);
    }

    public static ThreadPoolTaskExecutor getExecutor() {
        return executor;
    }
}
