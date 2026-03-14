package jnpf.base.user;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户租户信息
 *
 * @author ：JNPF开发平台组
 * @version: V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date ：2022/5/10 16:13
 */
@Data
public class UserTenantModel implements Serializable {
    /**
     * 租户手机号
     */
    private String tenantId;

    public UserTenantModel() {
    }

    public UserTenantModel(String tenantId) {
        this.tenantId = tenantId;
    }
}
