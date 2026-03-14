package jnpf.config;

import jnpf.consts.ProjectEventConst;
import jnpf.handler.ProjectEventMQMessageHandler;
import jnpf.handler.ProjectEventMQSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

@Slf4j
@Configuration(proxyBeanMethods = false)
public class MqAutoConfiguration {

    @Bean
    @ConditionalOnMissingClass("org.springframework.cloud.stream.function.StreamBridge")
    public Object mqNotExistsBean(){
        log.error("请添加spring-cloud-stream 对应的消息队列依赖");
        return new Object();
    }

    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.cloud.stream.function.StreamBridge")
    public class MqExistsdConfiguration{

        @Bean(ProjectEventConst.DEFAULT_TOPIC_NAME)
        @ConditionalOnProperty(prefix = "event", name = "event-publish-type", havingValue = ProjectEventConst.EVENT_PUBLISH_TYPE_QUEUE)
        public ProjectEventMQMessageHandler getDefaultMqConsumer(){
            return new ProjectEventMQMessageHandler();
        }

        /**
         * 自定义事件发布渠道为QUEUE
         */
        @Bean
        @ConditionalOnProperty(prefix = "event", name = "event-publish-type", havingValue = ProjectEventConst.EVENT_PUBLISH_TYPE_QUEUE)
        public ProjectEventMQSender getProjectEventMQSender(StreamBridge streamBridge){
            return new ProjectEventMQSender(streamBridge);
        }

        /**
         * 单点用户同步默认空处理器
         */
        @Bean("ssoEventReceiver")
        @ConditionalOnMissingBean(name = "ssoEventReceiver")
        public <T> Consumer<Message<T>> getDefaultSsoConsumer(){
            return message->{};
        }
    }


}
