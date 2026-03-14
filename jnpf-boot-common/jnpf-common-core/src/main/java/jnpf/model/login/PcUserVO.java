package jnpf.model.login;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 8:54
 */
@Data
public class PcUserVO {
    @Schema(description = "菜单集合")
    private List<AllMenuSelectVO> menuList;
    @Schema(description = "权限集合")
    private List<PermissionModel> permissionList;
    @Schema(description = "用户信息")
    private UserCommonInfoVO userInfo;

    private String currentSystemId;

    /**
     * 系统配置
     */
    @Schema(description = "系统配置")
    private SystemInfo sysConfigInfo;

    public PcUserVO() {
    }

    public PcUserVO(List<AllMenuSelectVO> menuList, List<PermissionModel> permissionList, UserCommonInfoVO userInfo, SystemInfo sysConfigInfo) {
        this.menuList = menuList;
        this.permissionList = permissionList;
        this.userInfo = userInfo;
        this.sysConfigInfo = sysConfigInfo;
    }
}
