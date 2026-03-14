package jnpf.model.visualjson.config;

import jnpf.model.visualjson.FieLdsModel;
import lombok.Data;

@Data
public class TabConfigModel {
    /**
     * 是否开启标签面板
     */
    private boolean on;
    /**
     * 标签面板关联字段
     */
    private String relationField;
    /**
     * 是否有：全部标签
     */
    private boolean hasAllTab;
    /**
     * 标签面板关联字段-属性
     */
    private FieLdsModel fieldsModel;

    /**
     * 标签面板是否生成代码
     */
    private boolean createTab;
}
