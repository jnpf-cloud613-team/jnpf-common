package jnpf.model.login;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 多租户列表属性
 *
 * @author JNPF开发平台组
 * @version v6.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2025/9/19 15:28:01
 */
@Data
@Schema(description = "多租户列表属性")
public class LoginSaasVo {
    @Schema(description = "id")
    @JsonIgnore
    private String id;
    @Schema(description = "企业名称")
    private String companyName;
    @Schema(description = "租户编码")
    private String tenantId;
    @Schema(description = "账号")
    private String account;
    @Schema(description = "是否当前租户")
    private Boolean currentTenant;
    @Schema(description = "当前账号")
    private String currentAccount;
}
