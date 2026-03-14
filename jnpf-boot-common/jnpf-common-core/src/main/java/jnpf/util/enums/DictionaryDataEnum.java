package jnpf.util.enums;

/**
 * 数据字典分类id
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2021-10-20
 */
public enum DictionaryDataEnum {

    BUSINESSTYPE(1,"businessType"),
    /**
     * 数据连接
     */
    SYSTEM_DBLINK(7, "dbType"),
    /**
     * 数据接口
     */
    SYSTEM_DATAINTERFACE(12, "DataInterfaceType"),
    /**
     * 角色类型
     */
    PERMISSION_ROLE(9, "RoleType"),
    /**
     * 分组id
     */
    PERMISSION_GROUP(12, "groupType"),
    /**
     * 企业性质
     */
    ENTERPRISE_NATURE(13, "EnterpriseNature"),
    /**
     * 行业类别
     */
    INDUSTRY_TYPE(14, "IndustryType"),
    /**
     * 性别
     */
    SEX_TYPE(15, "sex"),
    /**
     * 职级
     */
    RANK(16, "Rank"),
    /**
     * 民族
     */
    NATION(17, "Nation"),
    /**
     * 证件类型
     */
    CERTIFICATE_TYPE(18, "certificateType"),
    /**
     * 文化程度
     */
    EDUCATION(19, "Education"),

    /**
     * 岗位分类
     */
    POSITION_TYPE(20, "PositionType");

    private final Integer type;
    private final String dictionaryTypeId;

    DictionaryDataEnum(Integer type, String dictionaryTypeId) {
        this.type = type;
        this.dictionaryTypeId = dictionaryTypeId;
    }

    public Integer getType() {
        return type;
    }


    public String getDictionaryTypeId() {
        return dictionaryTypeId;
    }


    /**
     * 获取通过type获取数据字典分类id
     *
     * @param type 类型
     * @return
     */
    public static String getTypeId(Integer type) {
        for (DictionaryDataEnum value : DictionaryDataEnum.values()) {
            if (type.equals(value.getType())) {
                return value.getDictionaryTypeId();
            }
        }
        return "";
    }

}
