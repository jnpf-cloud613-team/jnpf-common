package jnpf.emnus;

import java.util.ArrayList;
import java.util.List;

/**
 * 组织机构分类枚举
 *
 * @author JNPF开发平台组
 * @version v5.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2025/2/25 11:11:28
 */
public enum OrgTypeEnum {
    GROUP("group", "集团"),
    COMPANY("company", "公司"),
    SUBSIDIARY("subsidiary", "子公司"),
    DEPARTMENT("department", "部门"),

    AGENCY("agency", "机构"),
    OFFICE("office", "机关"),
    UNIT("unit", "单位");

    private final String code;
    private final String name;

    OrgTypeEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    /**
     * 不同分类下的分类控制
     * 集团  公司 部门
     * 公司	子公司 部门
     * 子公司 部门
     * 机构	机关	单位
     * 机关 单位	部门
     * 单位	部门
     * 部门 部门
     *
     * @return
     */
    public List<String> getChildType() {
        List<String> childType = new ArrayList<>();
        switch (this) {
            case GROUP:
                childType.add(COMPANY.code);
                childType.add(DEPARTMENT.code);
                break;
            case COMPANY:
                childType.add(SUBSIDIARY.code);
                childType.add(DEPARTMENT.code);
                break;
            case SUBSIDIARY:
                childType.add(DEPARTMENT.code);
                break;
            case AGENCY:
                childType.add(OFFICE.code);
                childType.add(UNIT.code);
                break;
            case OFFICE:
                childType.add(UNIT.code);
                break;
            case UNIT:
                childType.add(DEPARTMENT.code);
                break;
            default:
                childType.add(DEPARTMENT.code);
                break;
        }
        return childType;
    }

    /**
     * 根据编码获取组织类型
     *
     * @param code
     * @return
     */
    public static OrgTypeEnum get(String code) {
        for (OrgTypeEnum item : OrgTypeEnum.values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return GROUP;
    }

    /**
     * 根据名称获取组织类型
     *
     * @param name
     * @return
     */
    public static OrgTypeEnum getByName(String name) {
        for (OrgTypeEnum item : OrgTypeEnum.values()) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return GROUP;
    }
}
