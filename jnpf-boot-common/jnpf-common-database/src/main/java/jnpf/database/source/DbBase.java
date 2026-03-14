package jnpf.database.source;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.handler.TableNameHandler;
import com.google.common.collect.ImmutableList;
import jnpf.database.constant.DbConst;
import jnpf.database.datatype.db.interfaces.DtInterface;
import jnpf.database.datatype.model.DtModelDTO;
import jnpf.database.enums.DbAliasEnum;
import jnpf.database.model.dbfield.DbFieldModel;
import jnpf.database.model.entity.DbLinkEntity;
import jnpf.database.model.interfaces.DbSourceOrDbLink;
import jnpf.database.sql.model.DbStruct;
import jnpf.database.util.DbTypeUtil;
import jnpf.exception.DataException;
import jnpf.util.StringUtil;
import jnpf.util.TenantHolder;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.util.Collections;
import java.util.List;

/**
 * 数据库基础模型表
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/6/21
 */
@Data
@Slf4j
public abstract class DbBase {

    /**
     * JNPF数据库编码标准
     */
    public static final String MYSQL = "MySQL";
    public static final String DM = "DM";
    public static final String KINGBASE_ES = "KingbaseES";
    public static final String ORACLE = "Oracle";
    public static final String POSTGRE_SQL = "PostgreSQL";
    public static final String SQL_SERVER = "SQLServer";
    public static final String DORIS = "Doris";


    public static final List<String> DB_ENCODES = ImmutableList.of(MYSQL, ORACLE, SQL_SERVER, DM, KINGBASE_ES, POSTGRE_SQL, DORIS);

    /**
     * JNPF数据库编码
     */
    protected String jnpfDbEncode;
    /**
     * MybatisPlus数据库编码
     */
    protected DbType mpDbType;
    /**
     * DruidDbType
     */
    protected com.alibaba.druid.DbType druidDbType;
    /**
     * url里数据库标识
     */
    protected String connUrlEncode;
    /**
     * 数据库驱动
     */
    protected String driver;
    /**
     * 默认端口
     */
    protected String defaultPort;
    /**
     * 管理员用户名
     */
    protected String dbaUsername;
    /**
     * 默认预备url
     */
    protected String defaultPrepareUrl;

    /**
     * oracle连接扩展参数
     */
    protected String oracleParam;

    /**
     * 无参构造
     */
    protected DbBase() {
        init();
    }

    /**
     * 初始赋值
     */
    protected abstract void init();

    /**
     * 数据库对象初始化
     * 指定子类被创建时，需要提供的参数
     */
    protected void setInstance(String jnpfDbEncode, DbType mpDbType, com.alibaba.druid.DbType druidDbType, String defaultPort, String dbaUsername, String connUrlEncode,
                               String driver, String defaultPrepareUrl) {
        // 绑定：JNPF数据库编码
        this.jnpfDbEncode = jnpfDbEncode;
        // 绑定：MybatisPlus数据库编码
        this.mpDbType = mpDbType;
        this.druidDbType = druidDbType;
        // 绑定：Url数据库标识
        this.connUrlEncode = connUrlEncode;
        this.driver = driver;
        this.defaultPrepareUrl = defaultPrepareUrl;
        // 默认端口
        this.defaultPort = defaultPort;
        this.dbaUsername = dbaUsername;
    }

    private static List<String> dynamicAllTableName = Collections.emptyList();

    public static void setDynamicAllTableName(List<String> dynamicAllTableName) {
        DbBase.dynamicAllTableName = dynamicAllTableName;
    }

    /**
     * 获取最终动态表名， 处理是否动态表名
     *
     * @return
     */
    public TableNameHandler getDynamicTableNameHandler() {
        return (sql, tableName) -> {
            //是否指定数据源, 且在初始库中包含的表
            if (StringUtil.isNotEmpty(TenantHolder.getDatasourceName())) {
                return getDynamicTableName(tableName);
            }
            return tableName;
        };
    }

    /**
     * 获取动态组合表名
     *
     * @param tableName
     * @return
     */
    protected String getDynamicTableName(String tableName) {
        return TenantHolder.getDatasourceName() + "." + tableName;
    }

    /**
     * 不同库间设置字段信息
     *
     * @param model  字段模型
     * @param result 结果集
     * @return 表字段模型
     * @throws DataException ignore
     */
    public void setPartFieldModel(DbFieldModel model, ResultSet result) throws Exception {
        model.setDtModelDTO(new DtModelDTO(
                DtInterface.newInstanceByDt(model.getDataType(), this.getJnpfDbEncode()),
                result.getLong(DbAliasEnum.CHAR_LENGTH.getAlias(jnpfDbEncode)),
                result.getInt(DbAliasEnum.NUM_PRECISION.getAlias(jnpfDbEncode)),
                result.getInt(DbAliasEnum.NUM_SCALE.getAlias(jnpfDbEncode))
        ));
    }

    /**
     * 获取数据库连接Url   关键参数：
     * 1、地址
     * 2、端口
     * 3、数据库名
     * 4、模式 （参数：?currentSchema = schema）
     * 5、jdbc-url自定义参数
     * <p>
     * 此方法对DbTypeUtil与内部开放，对外关闭。外部调用url，用DbTypeUtil.getUrl()方法
     *
     * @return String 连接
     */
    protected String getConnUrl(String prepareUrl, String host, Integer port, DbStruct struct) {
        // 配置文件是否存在自定义数据连接url
        prepareUrl = StringUtil.isNotEmpty(prepareUrl) ? prepareUrl : defaultPrepareUrl;
        // 当地址为空，用本地回环地址
        prepareUrl = prepareUrl.replace(DbConst.HOST, StringUtil.isNotEmpty(host) ? host : "127.0.0.1");
        // 当端口为空，用数据库一般默认端口
        prepareUrl = prepareUrl.replace(DbConst.PORT, port != null ? port.toString() : defaultPort);
        return prepareUrl;
    }


    /*
     * 提供内部封装方法所独有的方法调用
     * 保持全局只有一处显性getUrl,getConn的方法（即在ConnUtil里）======================================
     */

    public static class BaseCommon {

        private BaseCommon() {
        }

        public static String getDbBaseConnUrl(DbSourceOrDbLink dbSourceOrDbLink, String dbName) {
            DbLinkEntity dsd = dbSourceOrDbLink.init(dbName);
            try {
                return DbTypeUtil.getDb(dbSourceOrDbLink).getConnUrl(dsd.getPrepareUrl(), dsd.getHost(), dsd.getPort(), dsd.getDbStruct());
            } catch (DataException e) {
                e.printStackTrace();
            }
            return "";
        }
    }


}
