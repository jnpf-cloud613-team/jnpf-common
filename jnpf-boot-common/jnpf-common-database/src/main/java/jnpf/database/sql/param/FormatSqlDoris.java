package jnpf.database.sql.param;

import jnpf.database.model.dbfield.DbFieldModel;
import jnpf.database.model.dbtable.DbTableFieldModel;
import jnpf.database.source.DbBase;
import lombok.Data;

import java.util.List;

/**
 * 类功能
 *
 * @author JNPF开发平台组 YanYu
 * @version v3.4.5
 * @copyrignt 引迈信息技术有限公司
 * @date 2022-12-23
 */
@Data
public class FormatSqlDoris {

    private String primaryField;

    /**
     * 添加主键相关内容
     * @param sql 建表SQL
     * @param dbTableFieldModel 表字段对象
     * @param dbType 数据类型
     * @return sql语句
     */
    public static String getPrimaryFieldSql(String sql, DbTableFieldModel dbTableFieldModel, String dbType){
        if(dbType.equals(DbBase.DORIS)) {
            List<DbFieldModel> dbFieldModelList = dbTableFieldModel.getDbFieldModelList();
            for (DbFieldModel dbFieldModel : dbFieldModelList) {
                if (Boolean.TRUE.equals(dbFieldModel.getIsPrimaryKey())) {
                    sql = sql.replace("{primary_column}", dbFieldModel.getField());
                }
            }
            sql = sql.replace("{tableComment}", dbTableFieldModel.getComment());
        }
        return sql;
    }


}
