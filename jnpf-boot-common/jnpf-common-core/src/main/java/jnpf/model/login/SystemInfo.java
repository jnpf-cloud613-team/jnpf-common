package jnpf.model.login;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 登陆时返回系统配置信息
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2022年3月7日08:58:52
 */
@Data
public class SystemInfo {
    /**
     * 系统名称
     */
    private String sysName;

    /**
     * 系统版本
     */
    private String sysVersion;

    /**
     * 登录图标
     */
    private String loginIcon;

    /**
     * 版权信息
     */
    private String copyright;

    /**
     * 公司名称
     */
    private String companyName;

    /**
     * 导航图标
     */
    private String navigationIcon;

    /**
     * Logo图片
     */
    private String workLogoIcon;

    /**
     * logo图标
     */
    private String logoIcon;

    /**
     * App图标
     */
    private String appIcon;

    @Schema(description = "窗口标题")
    private String title;

    /**
     * 后端服务器域名
     */
    private String jnpfDomain;


    /*以下日程相关属性添加*/
    @Schema(description = "默认视图")
    private String defaultView;
    @Schema(description = "显示农历")
    private Boolean showLunarCalendar;
    @Schema(description = "周第一天")
    private Integer firstDay;
    @Schema(description = "默认时长")
    private Integer duration;

    @Schema(description = "流程签收")
    private Integer flowSign = 0;
    @Schema(description = "流程待办")
    private Integer flowTodo = 0;
    /**
     * 1:无范围限制  2:同一部门  3:同一岗位  6:同一公司
     */
    @Schema(description = "委托范围")
    private Integer delegateScope = 1;
    @Schema(description = "委托确认")
    private Integer delegateAck = 0;
    @Schema(description = "代理范围")
    private Integer proxyScope = 1;
    @Schema(description = "代理确认")
    private Integer proxyAck = 0;
    @Schema(description = "加签层级")
    private Integer addSignLevel = 1;

    /**
     * 模块设置
     * 组织岗位层级1-9
     */
    @Schema(description = "组织层级设置")
    private Integer orgLevel = 9;
    @Schema(description = "岗位层级设置")
    private Integer positionLevel = 9;
    @Schema(description = "组织层级不验证（1-开启不验证，其他验证）")
    private Integer orgNotCheck = 1;
    @Schema(description = "系统岗位名称")
    private String sysPositionName = "默认岗位";
    @Schema(description = "是否开启身份")
    private Integer standingSwitch = 0;


    /** --------------- 安全设置 --------------- **/
    @Schema(description = "密码强度限制开关")
    private Integer passwordStrengthLimit;

    @Schema(description = "最小长度开关")
    private Integer passwordLengthMin;

    @Schema(description = "密码最小长度限制")
    private Integer passwordLengthMinNumber;

    @Schema(description = "是否包含数字")
    private Integer containsNumbers;

    @Schema(description = "是否包含小写字母")
    private Integer includeLowercaseLetters;

    @Schema(description = "是否包含大写字母")
    private Integer includeUppercaseLetters;

    @Schema(description = "是否包含字符")
    private Integer containsCharacters;

    @Schema(description = "初始密码强制修改开关")
    private Integer mandatoryModificationOfInitialPassword;

    /** --------------- 安全设置 --------------- **/
}
