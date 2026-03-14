package jnpf.properties;


import jnpf.consts.ProjectEventConst;
import lombok.Data;

/**
 * 事件模块配置
 */
@Data
public class EventProperty {
    public static final String PREFIX = "event";

    /**
     * 默认事件发布、监听渠道: local, redis, mq
     * 使用local时, messageModel只有本地模式生效
     */
    public String eventPublishType = ProjectEventConst.EVENT_PUBLISH_TYPE_REDIS;

    /**
     * Redis监听模式：current, all
     */
    public String redisPublishType = ProjectEventConst.REDIS_PUBLISH_TYPE_CURRENT;
}
