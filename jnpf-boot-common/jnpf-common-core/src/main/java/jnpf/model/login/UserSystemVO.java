package jnpf.model.login;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 8:59
 */
@Data
public class UserSystemVO implements Serializable {

    @Schema(description = "系统id")
    private String id;
    @Schema(description = "系统名称")
    private String name;
    @Schema(description = "系统图标")
    private String icon;
    @Schema(description = "系统编码")
    private String enCode;
    @Schema(description = "是否当前系统")
    private boolean currentSystem;
    @Schema(description = "是否当前身份")
    private boolean currentStanding;
}
