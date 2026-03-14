package jnpf.model;

import lombok.Getter;

/**
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2022/9/26 20:32
 */
@Getter
public enum MultiTenantType1 {

    /**
     * 表中字段过滤租户数据
     */
    COLUMN("字段模式"),

    /**
     * 动态替换SQL
     * {租户ID}.表名
     */
    SCHEMA("SCHEMA模式");


    private String directions;

    MultiTenantType1(String directions) {
        this.directions = directions;
    }


    public boolean eq(String val) {
        return this.name().equalsIgnoreCase(val);
    }

    public boolean eq(MultiTenantType1 val) {
        if (val == null) {
            return false;
        }
        return eq(val.name());
    }
}
