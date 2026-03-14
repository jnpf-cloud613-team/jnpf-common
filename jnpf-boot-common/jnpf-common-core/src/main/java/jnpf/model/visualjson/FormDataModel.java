package jnpf.model.visualjson;

import lombok.Data;

/**
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 8:49
 */
@Data
public class FormDataModel {
    /**
     * 模块
     */
    private String areasName;
    /**
     * 功能名称
     */
    private String className;
    /**
     * 后端目录
     */
    private String serviceDirectory;
    /**
     * 所属模块
     */
    private String module;
    /**
     * 子表名称集合
     */
    private String subClassName;


    private String formRef;
    private String formModel;
    private String size;
    private String labelPosition;
    private Integer labelWidth;
    private String formRules;
    private String drawerWidth;
    private Integer gutter;
    private Boolean disabled;
    private String span;
    private Boolean formBtns;
    private Integer idGlobal;
    private String fields;
    private String popupType;
    private String fullScreenWidth;
    private String formStyle;
    private String generalWidth;
    private Boolean hasCancelBtn;
    private String cancelButtonText;
    private String cancelButtonTextI18nCode;
    private Boolean hasConfirmBtn;
    private String confirmButtonText;
    private String confirmButtonTextI18nCode;
    private Boolean hasPrintBtn;
    private String printButtonText;
    private String printButtonTextI18nCode;
    private Boolean hasConfirmAndAddBtn;
    private String confirmAndAddText;
    private String labelSuffix;

    private String[] printId;

    private FieLdsModel children;

    //主键策略 默认 雪花
    private Integer primaryKeyPolicy = 1;
    //并发锁
    private Boolean concurrencyLock = false;
    // 过滤规则
    private String ruleList;
    // 过滤规则app
    private String ruleListApp;
    //逻辑删除
    private Boolean logicalDelete = false;
    //数据日志
    private boolean dataLog;
    //业务主键属性
    private boolean useBusinessKey;
    private String[] businessKeyList;
    private String businessKeyTip;
    //自定义表名
    private String tableName;

    public void setPrimaryKeyPolicy(Integer primaryKeyPolicy) {
        if (primaryKeyPolicy == null) {
            this.primaryKeyPolicy = 1;
        } else {
            this.primaryKeyPolicy = primaryKeyPolicy;
        }
    }
}
