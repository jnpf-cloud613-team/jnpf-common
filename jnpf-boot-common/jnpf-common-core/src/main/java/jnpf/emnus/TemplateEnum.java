package jnpf.emnus;


import cn.hutool.core.util.ObjectUtil;

/**
 * 接口类型
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2019年9月26日 上午9:18
 */
public enum TemplateEnum {
    //字段
    FIELD(1, "字段"),
    //自定义
    CUSTOM(2, "自定义"),
    //为空
    EMPTY(3, "为空"),
    //系统
    SYSTEM(4, "系统");

    private Integer code;
    private String message;

    TemplateEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * 根据状态code获取枚举名称
     *
     * @return
     */
    public static String getMessageByCode(Integer code) {
        for (TemplateEnum status : TemplateEnum.values()) {
            if (ObjectUtil.equal(status.getCode(), code)) {
                return status.message;
            }
        }
        return null;
    }

    /**
     * 根据状态code获取枚举值
     *
     * @return
     */
    public static TemplateEnum getByCode(Integer code) {
        for (TemplateEnum status : TemplateEnum.values()) {
            if (ObjectUtil.equal(status.getCode(), code)) {
                return status;
            }
        }
        return null;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
