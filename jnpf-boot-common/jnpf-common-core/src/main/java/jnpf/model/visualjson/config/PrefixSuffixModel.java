package jnpf.model.visualjson.config;

import lombok.Data;

/**
 * 前后缀对象属性
 *
 * @author JNPF开发平台组
 * @version v5.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2024/9/3 14:47:39
 */
@Data
public class PrefixSuffixModel {
    /**
     * 前后缀类型：2-自定义，1-表单字段
     */
    private Integer sourceType;

    /**
     * sourceType1-表单字段vmodel，sourceType2-值
     */
    private String relationField;
}
