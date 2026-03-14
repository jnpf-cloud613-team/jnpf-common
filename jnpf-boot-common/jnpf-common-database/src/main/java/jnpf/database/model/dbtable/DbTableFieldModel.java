package jnpf.database.model.dbtable;

import jnpf.database.enums.DbAliasEnum;
import jnpf.database.model.dbfield.DbFieldModel;
import jnpf.database.model.dbtable.base.DbTableModelBase;
import jnpf.database.model.dto.ModelDTO;
import jnpf.database.model.interfaces.JdbcGetMod;
import io.swagger.v3.oas.annotations.media.Schema;
import jnpf.database.source.DbBase;
import jnpf.util.StringUtil;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.sql.ResultSet;
import java.util.List;

/**
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/06/18 By:YanYu
 */
@Data
@NoArgsConstructor
@ToString(callSuper = true)
@Accessors(chain = true)
public class DbTableFieldModel extends DbTableModelBase implements JdbcGetMod {

    /**
     * 标识
     */
    @Schema(description = "标识")
    private String id;

    /**
     * 数据源主键
     */
    @Schema(description = "数据源主键")
    private String dbLinkId;

    /**
     * 数据库编码
     */
    @Schema(description = "数据库编码")
    private String dbEncode;

    /**
     * 更新时新表名
     */
    @Schema(description = "更新时新表名")
    private String updateNewTable;

    /**
     * 更新前的旧表名
     */
    @Schema(description = "更新前的旧表名")
    private String updateOldTable;

    /**
     * 字段信息集合
     */
    @Schema(description = "字段信息集合")
    private List<DbFieldModel> dbFieldModelList;

    /**
     * 表是否存在信息
     */
    @Schema(description = "表是否存在信息")
    private Boolean hasTableData;

    /**
     * 类型 0-表 1-视图
     */
    @Schema(description = "类型 0-表 1-视图")
    private Integer type;

    /**
     * 前端注释
     */
    public String getTableName() {
        return getComment();
    }

    public void setTableName(String comment) {
        super.setComment(comment);
    }

    public DbTableFieldModel(String table, String tableComment, List<DbFieldModel> dbFieldModelList) {
        this.setTable(table);
        this.setComment(tableComment);
        this.dbFieldModelList = dbFieldModelList;
    }

    @Override
    public void setMod(ModelDTO modelDTO) {
        try {
            String encode = modelDTO.getDbEncode();
            ResultSet resultSet = modelDTO.getResultSet();
            // ============== 表名 ==============
            String table = resultSet.getString(DbAliasEnum.TABLE_NAME.getAlias(encode));
            this.setTable(table);

            // ============== 表注释 ==============
            String tableComment = resultSet.getString(DbAliasEnum.TABLE_COMMENT.getAlias(encode));
            this.setComment(tableComment);

            // ============== 表总数 ==============
            this.setSum("0");
            String sum = resultSet.getString(DbAliasEnum.TABLE_SUM.getAlias(encode));
            if (sum != null) {
                this.setSum(sum);
            }
            this.setType(0);
            try {
                String tableType = resultSet.getString(DbAliasEnum.TABLE_TYPE.getAlias(encode));
                if (StringUtil.isNotEmpty(tableType)) {
                    if (encode.equals(DbBase.SQL_SERVER) && tableType.equalsIgnoreCase("V ")) {
                        this.setType(1);
                    } else if ((encode.equals(DbBase.ORACLE) || encode.equals(DbBase.MYSQL)
                            || encode.equals(DbBase.DM) || encode.equals(DbBase.POSTGRE_SQL) || encode.equals(DbBase.KINGBASE_ES)
                    )
                            && tableType.equalsIgnoreCase("VIEW")) {
                        this.setType(1);
                    }
                }
            } catch (Exception e) {
                // 忽略异常 不同来源的查询结果没有这个字段
            }

            // ============== 表大小（由于部分数据库，版本取消了此功能）==============
            this.setDbEncode(encode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
