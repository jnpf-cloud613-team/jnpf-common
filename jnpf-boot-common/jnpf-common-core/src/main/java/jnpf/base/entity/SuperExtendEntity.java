package jnpf.base.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import jnpf.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@ToString(callSuper = true)
@EqualsAndHashCode
public abstract class SuperExtendEntity<T> extends SuperEntity<T>{

    /**
     * 排序码
     */
    @TableField(TableFieldsNameConst.F_SORT_CODE)
    private Long sortCode;


    @Data
    @ToString(callSuper = true)
    @EqualsAndHashCode
    public abstract static class SuperExtendDescriptionEntity<T> extends SuperExtendEntity<T> {


        /**
         * 描述
         */
        @TableField(TableFieldsNameConst.F_DESCRIPTION)
        private String description;

    }


    @Data
    @ToString(callSuper = true)
    @EqualsAndHashCode
    public abstract static class SuperExtendEnabledEntity<T> extends SuperExtendEntity<T> {

        /**
         * 有效标志 (0-默认，禁用，1-启用)
         */
        @TableField(value =TableFieldsNameConst.F_ENABLED_MARK,fill = FieldFill.INSERT)
        private Integer enabledMark;


    }


    @Data
    @ToString(callSuper = true)
    @EqualsAndHashCode
    public abstract static class SuperExtendDEEntity<T> extends SuperExtendEntity<T> {


        /**
         * 描述
         */
        @TableField(TableFieldsNameConst.F_DESCRIPTION)
        private String description;

        /**
         * 有效标志 (0-默认，禁用，1-启用)
         */
        @TableField(value =TableFieldsNameConst.F_ENABLED_MARK,fill = FieldFill.INSERT)
        private Integer enabledMark;


    }



}
