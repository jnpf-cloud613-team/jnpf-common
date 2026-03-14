package jnpf.emnus;

/**
 * 功能分类枚举
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2021-10-27
 */
public enum ModuleTypeEnum {
    /**
     * 数据接口类型
     */
    SYSTEM_DATAINTEFASE("bd"),
    /**
     * 数据接口类型
     */
    SYSTEM_DATAINTEFASE_VARIATE("ffa"),
    /**
     * 单据规则
     */
    SYSTEM_BILLRULE("bb"),
    /**
     * 菜单
     */
    SYSTEM_MODULE("bm"),
    /**
     * 数据建模
     */
    SYSTEM_DBTABLE("bdb"),
    /**
     * 数据字典
     */
    SYSTEM_DICTIONARYDATA("bdd"),
    /**
     * 打印模板
     */
    SYSTEM_PRINT("bp"),
    /**
     * 表单套件
     */
    SYSTEM_KIT("bvk"),
    /**
     * 大屏导出
     */
    VISUAL_DATA("vd"),
    /**
     * 在线开发
     */
    VISUAL_DEV("vdd"),
    /**
     * APP导出
     */
    VISUAL_APP("va"),
    /**
     * 门户导出
     */
    VISUAL_PORTAL("vp"),
    /**
     * 流程设计
     */
    FLOW_FLOWENGINE("ffe"),
    /**
     * 账号配置
     */
    ACCOUNT_CONFIG("mac"),
    /**
     * 消息模板
     */
    MESSAGE_TEMPLATE("mes"),
    /**
     * 消息模板
     */
    MESSAGE_SEND_CONFIG("msc"),
    /**
     * 流程表单
     */
    FLOW_FLOWDFORM("fff"),
    /**
     * 流程表单
     */
    BASE_INTEGRATE("bi"),
    /**
     * 报表
     */
    REPORT_TEMPLATE("rp"),
    /**
     * 应用
     */
    BASE_SYSTEM("bs"),
    ;

    ModuleTypeEnum(String moduleName) {
        this.tableName = moduleName;
    }

    private String tableName;

    public String getTableName() {
        return tableName;
    }

}
