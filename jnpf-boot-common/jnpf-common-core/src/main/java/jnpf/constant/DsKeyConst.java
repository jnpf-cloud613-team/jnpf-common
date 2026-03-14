package jnpf.constant;

import com.google.common.collect.ImmutableList;
import java.util.List;

/**
 * 数据集参数类型常量
 *
 * @author JNPF开发平台组
 * @version v5.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2024/9/13 16:15:14
 */
public class DsKeyConst {

    DsKeyConst(){}


    public static final String TEXT = "text";
    public static final String DOUBLE = "double";
    public static final String BIGINT = "bigint";
    public static final String DATE = "date";
    public static final String TIME = "time";

    private static final List<String> dateSelect = ImmutableList.of(DATE,TIME);

    private static final List<String> betweenSelect =ImmutableList.of(DATE,TIME,BIGINT,DOUBLE);

    public static List<String> getBetweenSelect() {
        return betweenSelect;
    }

    public static List<String> getDateSelect() {
        return dateSelect;
    }
}
