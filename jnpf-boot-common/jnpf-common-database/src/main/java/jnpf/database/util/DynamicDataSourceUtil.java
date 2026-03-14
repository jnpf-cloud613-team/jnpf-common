package jnpf.database.util;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.text.StrPool;
import com.alibaba.druid.pool.DruidDataSource;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.creator.DefaultDataSourceCreator;
import com.baomidou.dynamic.datasource.creator.druid.DruidConfig;
import com.baomidou.dynamic.datasource.ds.ItemDataSource;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import com.baomidou.dynamic.datasource.enums.DdConstants;
import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import jnpf.config.ConfigValueUtil;
import jnpf.database.constant.DbConst;
import jnpf.database.model.entity.DbLinkEntity;
import jnpf.database.source.impl.DbOracle;
import jnpf.exception.DataException;
import jnpf.util.JsonUtil;
import jnpf.util.LockObjectUtil;
import jnpf.util.StringUtil;
import jnpf.util.TenantHolder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.map.LRUMap;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Qualifier;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;
import java.util.Optional;
import java.util.Properties;

/**
 * 动态切换数据源， 配合DynamicDatasource数据源
 *
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2022/9/26 20:57
 */
@Slf4j
public class DynamicDataSourceUtil {

    private static int MAX_DATASOURCE_COUNT = 300;

    //最多保存三百个数据源， 按使用率淘汰
    private static LRUMap<String, DbLinkEntity> linksProperties = new LRUMap<>(MAX_DATASOURCE_COUNT);


    public static DataSourceUtil dataSourceUtil;
    @Getter
    public static DynamicRoutingDataSource dynamicRoutingDataSource;
    @Getter
    @Setter
    public static DynamicDataSourceProperties dynamicDataSourceProperties;
    private static DefaultDataSourceCreator defaultDataSourceCreator;

    private DynamicDataSourceUtil() {
    }

    public static void init(@Qualifier("dataSourceSystem") DataSource  dynamicRoutingDataSource
            , DynamicDataSourceProperties dynamicDataSourceProperties
            , DefaultDataSourceCreator defaultDataSourceCreator
            , DataSourceUtil dataSourceUtil){
        DynamicDataSourceUtil.dynamicRoutingDataSource = (DynamicRoutingDataSource) dynamicRoutingDataSource;
        DynamicDataSourceUtil.dynamicDataSourceProperties = dynamicDataSourceProperties;
        DynamicDataSourceUtil.defaultDataSourceCreator = defaultDataSourceCreator;
        DynamicDataSourceUtil.dataSourceUtil = new DataSourceUtil();
        BeanUtils.copyProperties(dataSourceUtil, DynamicDataSourceUtil.dataSourceUtil);
    }


    /**
     * 创建并切换至远程数据源
     *
     * @param userName
     * @param password
     * @param url
     * @throws DataException
     * @throws SQLException
     */
    public static DbLinkEntity switchToDataSource(String userName, String password, String url, String dbType) throws DataException, SQLException {
        String tenantId = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        String dbKey = tenantId + userName + password + url;
        DbLinkEntity dbLinkEntity = new DbLinkEntity();
        dbLinkEntity.setId(dbKey);
        dbLinkEntity.setUserName(userName);
        dbLinkEntity.setPassword(password);
        dbLinkEntity.setUrl(url);
        if (StringUtil.isEmpty(dbType)) {
            dbLinkEntity.setDbType(DbTypeUtil.getDb(url).getJnpfDbEncode());
        } else {
            dbLinkEntity.setDbType(dbType);
        }
        switchToDataSource(dbLinkEntity);
        return dbLinkEntity;
    }

    /**
     * 创建并切换至远程数据源
     * dbLinkEntity 为空不或ID为空切换为默认数据源 多数据源层级 +1
     *
     * @param dbLinkEntity
     * @throws DataException
     */
    public static void switchToDataSource(DbLinkEntity dbLinkEntity) throws DataException, SQLException {
        //切换目标为系统主库 数据源层级+1
        if (dbLinkEntity == null || StringUtils.isEmpty(dbLinkEntity.getId()) || "0".equals(dbLinkEntity.getId())) {
            if(TenantHolder.isRemote()){
                //租户指定数据源
                String dbKey = TenantHolder.getDatasourceId() + StrPool.DASHED + DdConstants.MASTER;
                DynamicDataSourceContextHolder.push(dbKey);
            }else {
                DynamicDataSourceContextHolder.push(null);
            }
            return;
        }
        String tenantId = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        String dbKey = tenantId + dbLinkEntity.getId();
        String removeKey = null;
        boolean insert = true;
        synchronized (LockObjectUtil.addLockKey(dbKey)) {
            if (dynamicRoutingDataSource.getDataSources().containsKey(dbKey)) {
                synchronized (linksProperties) {
                    if (linksProperties.get(dbKey).equals(dbLinkEntity)) {
                        insert = false;
                    }
                }
            }
            if (insert) {
                DataSource ds = createDataSource(dbLinkEntity);
                //单独设置动态切换的数据源参数
                if (ds instanceof ItemDataSource && ((ItemDataSource) ds).getRealDataSource() instanceof DruidDataSource) {
                        //运行中创建的连接， 30分钟空闲后不保留
                        ((DruidDataSource) ((ItemDataSource) ds).getRealDataSource()).setMinIdle(0);
                    }

                dynamicRoutingDataSource.addDataSource(dbKey, ds);
                synchronized (linksProperties) {
                    if (linksProperties.size() == MAX_DATASOURCE_COUNT) {
                        removeKey = linksProperties.firstKey();
                    }
                    linksProperties.put(dbKey, dbLinkEntity);
                }
            }
        }
        DynamicDataSourceContextHolder.push(dbKey);
        if (removeKey != null) {
            try {
                dynamicRoutingDataSource.removeDataSource(removeKey);
            } catch (Exception e) {
                log.error("移除数据源失败：{}", e.getMessage());
            }
        }
    }

    /**
     * 移除当前设置的远程数据源， 清除上次清除之后切换的所有数据源
     * 需要先调用 switchToDataSource切换数据源
     */
    public static void clearSwitchDataSource() {
        DynamicDataSourceContextHolder.poll();
    }

    /**
     * 获取当前数据源的数据链接(切库后的)
     * 用完之后一定要关闭
     *
     * @return
     * @throws SQLException
     */
    public static Connection getCurrentConnection() throws SQLException {
        return dynamicRoutingDataSource.getConnection();
    }

    /**
     * 创建数据源
     *
     * @param dbLinkEntity
     * @param <T>
     * @return
     * @throws DataException
     * @throws SQLException
     */
    public static <T extends DataSourceUtil> DataSource createDataSource(T dbLinkEntity) throws DataException, SQLException {
        return createDataSource(dbLinkEntity, dbLinkEntity.getUrl());
    }

    /**
     * 创建数据源
     *
     * @param dbLinkEntity
     * @param url          覆盖自动生成的连接地址
     * @param <T>
     * @return
     * @throws DataException
     * @throws SQLException
     */
    public static <T extends DataSourceUtil> DataSource createDataSource(T dbLinkEntity, String url) throws DataException {
        DataSourceProperty dataSourceProperty = createDataSourceProperty(dbLinkEntity, url);
        return defaultDataSourceCreator.createDataSource(dataSourceProperty);
    }

    public static <T extends DataSourceUtil> DataSourceProperty createDataSourceProperty(T dbLinkEntity, String url){
        if (StringUtil.isEmpty(url)) {
            url = ConnUtil.getUrl(dbLinkEntity, dbLinkEntity.getDbName());
        }
        DataSourceProperty dataSourceProperty = new DataSourceProperty();
        dataSourceProperty.setUsername(dbLinkEntity.getAutoUsername());
        dataSourceProperty.setPassword(dbLinkEntity.getAutoPassword());
        dataSourceProperty.setUrl(url);
        dataSourceProperty.setDriverClassName(DbTypeUtil.getDb(dbLinkEntity).getDriver());
        DruidConfig druidConfig = BeanUtil.copyProperties(dynamicDataSourceProperties.getDruid(), DruidConfig.class);
        dataSourceProperty.setLazy(true);
        druidConfig.setBreakAfterAcquireFailure(true);
        //不同库设置检查SQL语句,SqlServer, Mysql, Oracle, Postgre已有默认SQL检查器
        if (druidConfig.getValidationQuery() == null && (DbTypeUtil.checkKingbase(dbLinkEntity) || DbTypeUtil.checkDM(dbLinkEntity))) {
            druidConfig.setValidationQuery("select 1;");
        }
        // oracle参数处理
        if (Boolean.TRUE.equals(DbTypeUtil.checkOracle(dbLinkEntity))) {
            Properties connectionProperties = druidConfig.getConnectionProperties();
            Properties aDefault = DbOracle.setConnProp("Default", dbLinkEntity.getUserName(), dbLinkEntity.getPassword());
            if (connectionProperties == null) {
                connectionProperties = aDefault;
            } else {
                connectionProperties.putAll(aDefault);
            }
            druidConfig.setConnectionProperties(connectionProperties);
        }

        // 数据连接动态调整转码配置
        if (dbLinkEntity instanceof DbLinkEntity) {
            DbLinkEntity link  = (DbLinkEntity) dbLinkEntity;
            if(StringUtils.isNotEmpty(link.getId()) && !"0".equals(dbLinkEntity.getId())){
                String param = dbLinkEntity.getOracleParam();
                String serverEncoding = null;
                String clientEncoding = null;
                if(StringUtil.isNotEmpty(param)){
                    Map<String, Object> params = JsonUtil.stringToMap(dbLinkEntity.getOracleParam());
                    if(!params.isEmpty()){
                        serverEncoding = (String) params.get(DbConst.ENCODING_CONVERT_SERVER);
                        clientEncoding = (String) params.get(DbConst.ENCODING_CONVERT_CLIENT);
                    }
                }
                if((StringUtil.isEmpty(serverEncoding) || StringUtil.isEmpty(clientEncoding))){
                    if(dataSourceProperty.getDruid().getConnectionProperties() != null) {
                        dataSourceProperty.getDruid().getConnectionProperties().put(DbConst.ENCODING_CONVERT_SERVER, "");
                        dataSourceProperty.getDruid().getConnectionProperties().put(DbConst.ENCODING_CONVERT_CLIENT, "");
                    }
                }else{
                    String filters = dataSourceProperty.getDruid().getFilters();
                    if(StringUtil.isEmpty(filters)){
                        filters = DbConst.ENCODING_CONVERT_FILTER;
                    }else{
                        filters += "," + DbConst.ENCODING_CONVERT_FILTER;
                    }
                    dataSourceProperty.getDruid().setFilters(filters);
                    if(dataSourceProperty.getDruid().getConnectionProperties() == null) {
                        dataSourceProperty.getDruid().setConnectionProperties(new Properties());
                    }
                    dataSourceProperty.getDruid().getConnectionProperties().put(DbConst.ENCODING_CONVERT_SERVER, serverEncoding);
                    dataSourceProperty.getDruid().getConnectionProperties().put(DbConst.ENCODING_CONVERT_CLIENT, clientEncoding);
                }
            }
        }
        dataSourceProperty.setDruid(druidConfig);
        return dataSourceProperty;
    }



    /**
     * 当前是否是主库环境
     * @return
     */
    public static boolean isPrimaryDataSoure() {
        String dsKey = DynamicDataSourceContextHolder.peek();
        return StringUtil.isEmpty(dsKey) || dynamicDataSourceProperties.getPrimary().equals(dsKey);
    }

    /**
     * 获取主库数据源类型
     * @return
     */
    public static String getPrimaryDbType() {
        return dataSourceUtil.getDbType();
    }

    public static DataSourceUtil getDataSourceUtil(){
        return dataSourceUtil;
    }

    public static boolean containsLink(String key) {
        return linksProperties.containsKey(key);
    }

}
