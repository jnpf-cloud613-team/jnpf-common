package jnpf.model.tenant;


import cn.hutool.core.annotation.Alias;
import cn.hutool.core.bean.BeanUtil;
import lombok.Data;


/**
 * @author ：JNPF开发平台组
 * @version: V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date ：2022/3/31 17:41
 */
@Data
public class TenantLinkModel  {
    /**
     * id
     */
    private String id;

    /**
     * 数据库名
     */
    @Alias("dbName")
    private String serviceName;

    /**
     * 用户名
     */
    private String userName;

    /**
     * 端口
     */
    private String port;

    /**
     * 连接名称
     */
    private String fullName;

    /**
     * 主机地址
     */
    private String host;

    /**
     * 密码
     */
    private String password;

    /**
     * 模式
     */
    private String dbSchema;

    /**
     * 连接配置（0：主，1：从）
     */
    private Integer configType;

    /**
     * 数据库类型
     */
    private String dbType;

    /**
     * 自定义连接语句
     */
    @Alias("prepareUrl")
    private String connectionStr;

    /**
     * 扩展参数
     */
    private String oracleParam;

    public <T> T toDbLink(T obj){
        BeanUtil.copyProperties(this, obj);
        return obj;
    }
}
