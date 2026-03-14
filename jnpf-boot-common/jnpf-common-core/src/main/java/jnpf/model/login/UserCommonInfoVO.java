package jnpf.model.login;


import io.swagger.v3.oas.annotations.media.Schema;
import jnpf.base.KeyNameModel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class UserCommonInfoVO implements Serializable {
    @Schema(description = "用户id")
    private String userId;
    @Schema(description = "用户账号")
    private String userAccount;
    @Schema(description = "用户姓名")
    private String userName;
    @Schema(description = "用户头像")
    private String headIcon;
    @Schema(description = "组织主键")
    private String organizeId;
    @Schema(description = "组织名称")
    private String organizeName;
    @Schema(description = "岗位主键")
    private String positionId;
    @Schema(description = "岗位名称")
    private String positionName;

    @Schema(description = "上次登录")
    private Integer prevLogin;
    @Schema(description = "上次登录时间", example = "1")
    private Long prevLoginTime;
    @Schema(description = "上次登录IP")
    private String prevLoginIPAddress;
    @Schema(description = "上次登录地址")
    private String prevLoginIPAddressName;
    @Schema(description = "门户id")
    private String portalId;
    @Schema(description = "app门户id")
    private String appPortalId;

    /**
     * 偏好设置
     */
    @Schema(description = "偏好设置")
    private String preferenceJson;

    /**
     * 部门id
     */
    private String departmentId;

    /**
     * 部门名称 结构树
     */
    private String departmentName;

    private Boolean isAdministrator;
    private String signImg;
    private String signId;

    private Date changePasswordDate;

    private String systemId;
    private String systemName;
    private String systemCode;
    private String systemIcon;
    private String systemColor;

    private int workflowEnabled;
    private List<UserSystemVO> standingList;

    private List<KeyNameModel> organizeList;
    private List<KeyNameModel> positionList;
    private List<KeyNameModel> groupList;
    private List<KeyNameModel> roleList;
    private List<String> organizeIds;
    private List<String> positionIds;
    private List<String> groupIds;
    private List<String> roleIds;

    /**
     * 是否有后台管理
     */
    private Boolean hasBackend = false;

    /**
     * 是否开发者角色
     */
    private Boolean isDevRole = false;

    /**
     * 是否管理员角色
     */
    private Boolean isManageRole = false;

    /**
     * 是否使用者角色
     */
    private Boolean isUserRole = false;

    /**
     * 有其他自定义角色
     */
    private Boolean isOtherRole = false;

    /**
     * 是否运营者角色
     */
    private Boolean isOperaterRole = false;

    private Boolean isTenantRole = false;

    private String securityKey;

    /**
     * 租户编码
     */
    private String tenantId;

    /**
     * 是否企业角色
     */
    private Boolean isEnterprise  = false;

    /**
     * 当前应用APPID
     */
    private String saasAppId;
    /**
     * 当前应用名称
     */
    private String saasAppName;

    @Schema(description = "是否多租户")
    private Boolean isTenant = false;

    @Schema(description = "是否新多租户")
    private Boolean isSaas = false;
}
