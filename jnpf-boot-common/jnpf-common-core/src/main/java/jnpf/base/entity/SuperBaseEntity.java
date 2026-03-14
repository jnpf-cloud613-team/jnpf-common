package jnpf.base.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import jnpf.constant.TableFieldsNameConst;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.io.Serializable;

@Data
@ToString(callSuper = true)
@EqualsAndHashCode
public abstract class SuperBaseEntity<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(TableFieldsNameConst.F_ID)
    public T id;

}

