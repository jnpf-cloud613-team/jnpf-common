package jnpf.base.entity;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import jnpf.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Date;


@Data
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public abstract class SuperEntity<T> extends SuperBaseEntity<T> {

    /**
     * 租户id
     */
    @TableField(value = TableFieldsNameConst.F_TENANT_ID , fill = FieldFill.INSERT_UPDATE)
    private String tenantId;

    /**
     * 创建时间
     */
    @TableField(value = TableFieldsNameConst.F_CREATOR_TIME , fill = FieldFill.INSERT)
    private Date creatorTime;

    /**
     * 创建用户
     */
    @TableField(value = TableFieldsNameConst.F_CREATOR_USER_ID , fill = FieldFill.INSERT)
    private String creatorUserId;


    /**
     * 修改时间
     */
    @TableField(value = TableFieldsNameConst.F_LAST_MODIFY_TIME , fill = FieldFill.UPDATE)
    private Date lastModifyTime;

    /**
     * 修改用户
     */
    @TableField(value = TableFieldsNameConst.F_LAST_MODIFY_USER_ID , fill = FieldFill.UPDATE)
    private String lastModifyUserId;

    /**
     * 删除标志
     */
    @TableField(value = TableFieldsNameConst.F_DELETE_MARK , updateStrategy = FieldStrategy.ALWAYS)
    private Integer deleteMark;

    /**
     * 删除时间
     */
    @TableField(value = TableFieldsNameConst.F_DELETE_TIME , fill = FieldFill.UPDATE)
    private Date deleteTime;

    /**
     * 删除用户
     */
    @TableField(value = TableFieldsNameConst.F_DELETE_USER_ID , fill = FieldFill.UPDATE)
    private String deleteUserId;




}
