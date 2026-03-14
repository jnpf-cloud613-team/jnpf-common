package jnpf.emnus;


/**
 * 查询功能
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2019年9月26日 上午9:18
 */
public enum SearchMethodEnum {
    /**
     * 等于
     */
    EQUAL("==", "等于"),
    /**
     * 介于
     */
    BETWEEN("between", "介于"),
    /**
     * 不等于
     */
    NOT_EQUAL("<>", "不等于"),
    /**
     * 大于
     */
    GREATER_THAN(">", "大于"),
    /**
     * 大于等于
     */
    GREATER_THAN_OR_EQUAL(">=", "大于等于"),
    /**
     * 小于
     */
    LESS_THAN("<", "小于"),
    /**
     * 小于等于
     */
    LESS_THAN_OR_EQUAL("<=", "小于等于"),
    /**
     * 包含任意一个
     */
    INCLUDED("in", "包含任意一个"),
    /**
     * 不包含任意一个
     */
    NOT_INCLUDED("notIn", "不包含任意一个"),
    /**
     * 为空
     */
    IS_NULL("null", "为空"),
    /**
     * 不为空
     */
    IS_NOT_NULL("notNull", "不为空"),
    /**
     * 包含
     */
    LIKE("like", "包含"),
    /**
     * 不包含
     */
    NOT_LIKE("notLike", "不包含"),
    /**
     * 并且
     */
    AND("and", "并且"),
    /**
     * 或者
     */
    OR("or", "或者");


    SearchMethodEnum(String symbol, String message) {
        this.symbol = symbol;
        this.message = message;
    }

    private String symbol;
    private String message;

    public String getSymbol() {
        return symbol;
    }


    public String getMessage() {
        return message;
    }

    public static SearchMethodEnum getSearchMethod(String symbol) {
        for (SearchMethodEnum status : SearchMethodEnum.values()) {
            if (status.getSymbol().equals(symbol)) {
                return status;
            }
        }
        return EQUAL;
    }

}
