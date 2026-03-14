package jnpf.model.ai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * AI生成表单模型
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 * @date 2024/10/17 15:07
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AiFormModel {

    /**
     * 表注释
     */
    private String tableTitle;

    /**
     * 表名
     */
    private String tableName;

    /**
     * 是否主表
     */
    private Boolean isMain;

    /**
     * 表字段
     */
    private List<AiFormFieldModel> fields;

}
