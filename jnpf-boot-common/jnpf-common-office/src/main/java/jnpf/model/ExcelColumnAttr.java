package jnpf.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 表头属性
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelColumnAttr {
    /**
     * key
     */
    private String key;
    /**
     * 字段名称
     */
    private String name;
    /**
     * 是否必填
     */
    private boolean require;
    /**
     * 标题字体颜色
     */
    private short fontColor;
}
