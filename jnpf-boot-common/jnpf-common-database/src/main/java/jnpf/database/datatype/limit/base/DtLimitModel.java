package jnpf.database.datatype.limit.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * 类功能
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.3
 * @copyright 引迈信息技术有限公司
 * @date 2022-06-06
 */
@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class DtLimitModel {

    /**
     * 最大长度
     */
    private Object max;

    /**
     * 最小长度
     */
    private Object min;

    /**
     * 默认长度
     */
    private Object defaults;

    /**
     * 固定长度
     */
    private Object fixed;

    public DtLimitModel(Object fixed){
        this.fixed = fixed;
    }

    /**
     * 生成类型限制对象
     */
    public DtLimitModel(Object maxLength, Object minLength, Object defaultLength){
        this.max = maxLength;
        this.min = minLength;
        this.defaults = defaultLength;
        this.fixed = defaultLength;
    }

}
