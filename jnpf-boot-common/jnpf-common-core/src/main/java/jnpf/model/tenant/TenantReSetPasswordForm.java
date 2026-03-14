package jnpf.model.tenant;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;


/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/12 15:31
 */
@Data
public class TenantReSetPasswordForm {
    @NotNull(message = "主键不能为空")
    @Schema(description ="主键")
    private String id;
    @NotNull(message = "新密码不能为空")
    @Schema(description ="新密码")
    private String userPassword;
    @NotNull(message = "确认新密码不能为空")
    @Schema(description ="确认新密码")
    private String validatePassword;
    @Schema(description ="tenantId")
    private String tenantId;
}
