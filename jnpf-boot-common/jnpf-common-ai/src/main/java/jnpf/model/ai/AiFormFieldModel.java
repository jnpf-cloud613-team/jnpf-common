package jnpf.model.ai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * AI生成表单字段模型
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 * @date 2024/10/17 15:08
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AiFormFieldModel {

    /**
     * 字段注释
     */
    private String fieldTitle;

    /**
     * 字段名
     */
    private String fieldName;

    /**
     * 数据库类型
     */
    private String fieldDbType;

    /**
     * 前端组件
     */
    private String fieldComponent;

    /**
     * 字典选项
     */
    private List<AiFormFieldOptionModel> fieldOptions;
}
