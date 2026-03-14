package jnpf.emnus;

/**
 * 数据及关联数据类型枚举
 *
 * @author JNPF开发平台组
 * @version v5.0.0
 * @copyright 引迈信息技术有限公司
 * @date 2024/5/7 10:56:58
 */
public enum DataSetTypeEnum {

    PRINT_VER("printVersion", "打印版本"),
    REPORT_VER("reportVersion", "报表版本");

    private final String code;

    private final String msg;

    public String getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    DataSetTypeEnum(String code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
