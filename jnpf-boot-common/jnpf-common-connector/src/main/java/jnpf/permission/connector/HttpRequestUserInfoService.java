package jnpf.permission.connector;

import java.util.Map;

/**
 * 用户推送
 *
 * @author ：JNPF开发平台组
 * @version: V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date ：2022/8/3 13:50
 */
public interface HttpRequestUserInfoService {

    /**
     * 同步数据到本地数据库
     *
     * @param userEntity
     * @param method
     * @param tenantId
     */
    void syncUserInfo(Map<String, Object> userEntity, String method, String tenantId);

}
