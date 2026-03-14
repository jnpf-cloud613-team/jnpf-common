package jnpf.handler;

import com.alibaba.fastjson.JSON;
import jnpf.consts.ProjectEventConst;
import jnpf.module.ProjectEvent;
import jnpf.event.ProjectEventSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;

/**
 * 自定义事件发布 MQ渠道
 */
@Slf4j
public class ProjectEventMQSender implements ProjectEventSender {

    private StreamBridge streamBridge;

    public ProjectEventMQSender(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    @Override
    public void send(ProjectEvent event) {
        streamBridge.send(ProjectEventConst.DEFAULT_TOPIC_NAME + "-out-0"
                , MessageBuilder.withPayload(event)
                        // 添加自定义事件标识
                        .setHeader(ProjectEventConst.DEFAULT_CHANNEL_PREFIX, event.getChannel())
                        .build());

        if (log.isDebugEnabled()) {
            log.debug("发送MQ自定义事件: {}", JSON.toJSONString(event));
        }
    }
}
