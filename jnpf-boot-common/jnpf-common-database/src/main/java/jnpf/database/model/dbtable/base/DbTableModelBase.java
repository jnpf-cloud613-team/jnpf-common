package jnpf.database.model.dbtable.base;
import lombok.Data;

/**
 * 类功能
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.3
 * @copyright 引迈信息技术有限公司
 * @date 2022-06-09
 */
@Data
public class DbTableModelBase {

    /**
     * 表名
     */
    private String table;

    /**
     * 表说明
     */
    private String comment;

    /**
     * 大小
     */
    private String size;

    /**
     * 数据条数
     */
    private String sum;

    /**
     * 主键
     */
    private String primaryKeyField;

}
