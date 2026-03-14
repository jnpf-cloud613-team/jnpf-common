package jnpf.database.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import jnpf.database.model.dto.PrepSqlDTO;
import jnpf.database.util.DataSourceUtil;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * 数据连接
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2019年9月27日 上午9:18
 */
@Data
@TableName("base_db_link")
@NoArgsConstructor
public class DbLinkEntity extends DataSourceUtil {

    /**
     * 连接名称
     */
    @TableField("f_full_name")
    private String fullName;

    /**
     * Oracle扩展开关
     */
    @TableField("f_oracle_extend")
    private Integer oracleExtend;

    public static DbLinkEntity newInstance(String dbLinkId){
        return PrepSqlDTO.getDbLinkFun().apply(dbLinkId);
    }

    public DbLinkEntity(String dbType){
        super.setDbType(dbType);
    }

}
