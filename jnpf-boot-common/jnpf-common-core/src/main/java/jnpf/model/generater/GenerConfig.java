package jnpf.model.generater;

import jnpf.model.visualjson.TemplateJsonModel;
import jnpf.model.visualjson.config.RegListModel;
import lombok.Data;

import java.util.List;

@Data
public class GenerConfig {
    /**
     * 子字段
     */
    private List<GenerField> children;
    /**
     * 字段名称
     */
    private String label;
    /**
     * 控件类型编码
     */
    private String jnpfKey;
    /**
     * 表名（主表表名）
     */
    private String tableName;
    /**
     * 关联表（副表，子表字段）
     */
    private String relationTable;
    /**
     * 数据类型
     */
    private String dataType;
    /**
     * 数据接口id(部分控件接口是config里)
     */
    private String propsUrl;
    /**
     * 字典id
     */
    private String dictionaryType;
    /**
     * 是否缓存
     */
    private Boolean useCache;
    /**
     * 接口参数
     */
    private List<TemplateJsonModel> templateJson;
    /**
     * 是否必填
     */
    private boolean required;
    /**
     * 谁否唯一
     */
    private Boolean unique;
    /**
     * 正则规则列表
     */
    private List<RegListModel> regList;
    /**
     * 是否参数（视图）
     */
    private Boolean isFromParam;
}
