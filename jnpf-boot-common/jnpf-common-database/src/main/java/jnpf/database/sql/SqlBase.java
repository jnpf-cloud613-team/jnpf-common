package jnpf.database.sql;

import jnpf.database.model.interfaces.DbSourceOrDbLink;
import jnpf.database.source.DbBase;
import jnpf.database.source.impl.DbMySQL;
import jnpf.database.util.DbTypeUtil;
import jnpf.exception.DataException;
import lombok.Data;


/**
 * SQL语句模板基类
 * 用以一些SQL语句不同库的特殊处理
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/10/6
 */
@Data
public abstract class SqlBase {

    /**
     * 数据基类
     */
    protected String dbEncode;




    protected DbBase getDb(){
        try {
            return DbTypeUtil.getEncodeDb(this.dbEncode);
        } catch (DataException e) {
            e.printStackTrace();
        }
        return new DbMySQL();
    }

    /**
     * 初始结构参数
     */
    public abstract void initStructParams(String table, DbSourceOrDbLink dbSourceOrDbLink);




}
