package jnpf.model.tenant;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * BaseTenant模型
 *
 * @版本： V3.1.0
 * @版权： 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @作者： JNPF开发平台组
 * @日期： 2020-12-17 16:09:07
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TenantVO  {


    /**
     * 无多租户
     */
    public static final int NONE = -1;
    /**
     * 库隔离
     */
    public static final int SCHEMA = 0;
    /**
     * 字段隔离
     */
    public static final int COLUMN = 1;
    /**
     * 指定数据源
     */
    public static final int  REMOTE = 2;


    /**
     * 数据库名称
     */
    private String dbName;

    /**
     * 租户编码
     */
    private String enCode;

    /**
     * 账号限额
     */
    private long accountNum;

    /**
     * 数据源模式
     */
    private int type;

    /**
     * 配置连接
     */
    private List<TenantLinkModel> linkList;

    /**
     * 卫翎信息 官网专用
     */
    private Map<String, String> wl_qrcode;

    /**
     * 当前应用名称
     */
    private String currentAppName;
    /**
     * 当前企业名称
     */
    private String companyName;

    /**
     * 租户关联应用应用id
     */
    private String appId;
    /**
     * 租户关联应用公钥
     */
    private String publicKey;
    /**
     * 租户关联应用数据id
     */
    private String appTenantRelationId;

    @JsonIgnore
    public boolean isSchema() {
        return type == SCHEMA;
    }

    @JsonIgnore
    public boolean isColumn() {
        return type == COLUMN;
    }

    @JsonIgnore
    public boolean isRemote() {
        return type == REMOTE;
    }

}
