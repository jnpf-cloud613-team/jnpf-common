package jnpf.database.datatype.utils;

import java.util.regex.Pattern;

/**
 * 类功能
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.3
 * @copyright 引迈信息技术有限公司
 * @date 2022-06-07
 */
public class DataTypeUtil {

    private DataTypeUtil(){}

    /**
     * 数据类型判断
     */
    public static Boolean numFlag(String... nums){
        for (String num : nums) {
            if(!(Pattern.compile("^[-\\+]?[\\d]*$").matcher(num).matches())){
                return false;
            }
        }
        return true;
    }

}
