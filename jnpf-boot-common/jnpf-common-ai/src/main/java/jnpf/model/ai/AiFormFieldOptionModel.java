package jnpf.model.ai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * AI生成表单字段可选字典模型
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 * @date 2024/10/17 15:08
 */
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AiFormFieldOptionModel {

    /**
     * 字典注释
     */
    private String fullName;

    /**
     * 字典值
     */
    private String id;
}
