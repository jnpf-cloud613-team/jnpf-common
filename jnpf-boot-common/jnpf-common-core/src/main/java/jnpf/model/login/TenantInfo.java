package jnpf.model.login;

import lombok.Data;

import java.util.List;

/**
 * 企业信息
 *
 * @author JNPF开发平台组
 * @version v6.0.0
 * @copyright 引迈信息技术有限公司
 * @date 2025/9/25 17:49:05
 */
@Data
public class TenantInfo {
    //租户号
    private String enCode;
    // 企业名称
    private String companyName;
    // 联系人
    private String userName;
    // 手机号
    private String mobile;
    // 有效日期
    private String validTime;
    // 状态
    private Integer enabledMark;
    // 企业简介
    private String description;
    // App ID（企业编码）
    private String appId;
    // 成员数量
    private int memberNum;
    // 加入的企业
    private List<Object> tenantList;
}
