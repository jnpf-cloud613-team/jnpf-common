package jnpf.database.util;

import jnpf.base.Pagination;
import jnpf.constant.MsgCode;
import jnpf.database.enums.DbAliasEnum;
import jnpf.database.model.dbfield.JdbcColumnModel;
import jnpf.database.model.dto.JdbcResult;
import jnpf.database.model.dto.ModelDTO;
import jnpf.database.model.dto.PrepSqlDTO;
import jnpf.database.model.interfaces.JdbcCreUpDel;
import jnpf.database.model.interfaces.JdbcGetMod;
import jnpf.database.model.page.JdbcPageMod;
import jnpf.database.sql.util.SqlFastUtil;
import jnpf.exception.DataException;
import jnpf.util.XSSEscape;
import jnpf.util.context.SpringContext;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JDBC Dynamic
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.4.3
 * @copyright 引迈信息技术有限公司
 * @date 2022/10/10
 */
@Slf4j
public class JdbcUtil {

    JdbcUtil(){}

    private static final String SELECT_MAPPER = "jnpf.database.mapper.JdbcMapper.getListSql";
    private static final String UPDATE_MAPPER = "jnpf.database.mapper.JdbcMapper.updateSql";
    private static final String UPDATE_MAPPERS = "jnpf.database.mapper.JdbcMapper.updatesSql";
    private static final String DELETE_MAPPER = "jnpf.database.mapper.JdbcMapper.deleteSql";
    private static final String INSERT_MAPPER = "jnpf.database.mapper.JdbcMapper.insertSql";

    private static SqlSessionFactory getSqlSessionFactory(){
        return SpringContext.getBean(SqlSessionFactory.class);
    }

    /**
     * 批量执行一条SQL语句(适合增、删、改)
     * CRUD：增加(Create)、检索(Retrieve)、更新(Update)、删除(Delete)
     * @return 返回值：i>0 成功条数，i=0 执行失败
     */
    public static int creUpDe(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try{
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(UPDATE_MAPPER, dto.getMapParams());
        }finally{
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }

    /**
     * update更新语句
     */
    public static int update(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try{
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(UPDATE_MAPPERS, dto.getMapParams());
        }finally{
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }

    public static int delete(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try{
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(DELETE_MAPPER, dto.getMapParams());
        }finally{
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }

    public static int insert(PrepSqlDTO dto) throws SQLException {
        dto.switchConn();
        try{
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            return sqlSession.update(INSERT_MAPPER, dto.getMapParams());
        }finally{
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }

    /**
     * 同一条语句批量执行
     * 同数据源
     * @param dto SQL语句参数对象
     * @return 执行结果
     * @throws SQLException ignore
     */
    public static int[] creUpDeBatchOneSql(PrepSqlDTO dto) throws SQLException {
        @Cleanup Connection conn = ConnUtil.getConnOrDefault(dto.getDbLinkEntity());
        return JdbcCreUpDel.get(conn, () -> {
            @Cleanup PreparedStatement statement = conn.prepareStatement(dto.getSql());
            for(List<?> data : dto.getMultiDataList()){
                JdbcCreUpDel.setData(statement, data);
                statement.addBatch();
            }
            return statement.executeBatch();
        });
    }

    /*========================query查询语句==============================*/

    /*============ 模式一：MapList ============*/
    /**
     * 通用：单字段多条查询
     */
    public static JdbcResult<List<Map<String, Object>>> queryList(PrepSqlDTO dto)  {
        return new JdbcResult<>(jdbcResult-> {
            try {
                return JdbcUtil.getMybatisModel0(dto, jdbcResult.getIsLowerCase(), jdbcResult.getIsAlias());
            } catch (SQLException e) {
                throw new DataException(e.getMessage());
            }
        });
    }

    /**
     * 通用：单字段单条查询
     */
    public static Map<String, Object> queryOne(PrepSqlDTO dto) {
        List<Map<String, Object>> mapList = queryList(dto).get();
        return !mapList.isEmpty() ? mapList.get(0) : new HashMap<>();
    }

    /**
     * 查单条Int类型返回值
     */
    public static Integer queryOneInt(PrepSqlDTO dto, String keyWord)  {
        Map<String, Object> map = queryOne(dto);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, Object> mapEntity : map.entrySet()) {
                if(mapEntity.getKey().equalsIgnoreCase(keyWord)){
                    return Integer.parseInt(String.valueOf(mapEntity.getValue()));
                }
            }
        }
        throw new DataException(MsgCode.FA020.get());
    }

    public static JdbcResult<JdbcPageMod> queryPage(PrepSqlDTO dto, String sortType, Integer currentPage, Integer pageSize)  {
        final String finalSortType = sortType;
        return new JdbcResult<>(jdbcResult-> {
            String sortTypeStr = finalSortType;
            String orderSign = null;
            String dbEncode = dto.getDbLinkEntity().getDbType();
            String[] split = sortTypeStr.split(",");
            if (split.length > 1) {
                sortTypeStr = split[0];
                orderSign = split[1];
            }
            String selectSql = "";
            JdbcPageMod pageModel = new JdbcPageMod();
            try {
                String[] sqlArray = SqlFastUtil.getPageSql(dbEncode, dto.getSql(), sortTypeStr, orderSign, currentPage, pageSize);
                selectSql = sqlArray[0];
                //方便测试打印到控制台
                dto.setSql(selectSql);
                List<?> resultData = getMybatisModel0(dto, jdbcResult.getIsLowerCase(), jdbcResult.getIsAlias());
                pageModel.setDataList(resultData);
                selectSql = sqlArray[1];
                dto.setSql(selectSql);
                pageModel.setTotalRecord(queryOneInt(dto, DbAliasEnum.TOTAL_RECORD.getAlias(dbEncode)));
                pageModel.setCurrentPage(currentPage);
                pageModel.setPageSize(pageSize);
            } catch (Exception e) {
                log.error("在线列表sql语句错误：" + selectSql);
                throw new DataException(MsgCode.DB017.get(selectSql));
            }
            return pageModel;
        });
    }

    public static <T extends JdbcGetMod>JdbcResult<Pagination> queryModelPage(PrepSqlDTO dto, Pagination pagination, Class<T> modType) throws SQLException {
        String dbEncode = dto.getDbLinkEntity().getDbType();
        String[] sqlArray = SqlFastUtil.getPageSql(dbEncode, dto.getSql(), pagination);
        List<T> list = getMybatisModel2(dto.setSql(sqlArray[0]), modType);
        Integer total = queryOneInt(dto.setSql(sqlArray[1]), DbAliasEnum.TOTAL_RECORD.getAlias(dbEncode));
        return new JdbcResult<>(jdbcResult-> {
            pagination.setData(list, total);
            return pagination;
        });
    }

    /*============ 模式二：JdbcColumnModel ============*/
    /**
     * 专用：查询模板
     * 说明：DbJdbcModel对象，为通用的数据返回对象，每条信息不同字段对应的数据，包含此相应字段的信息
     */
    public static JdbcResult<List<List<JdbcColumnModel>>> queryJdbcColumns(PrepSqlDTO dto) {
        return new JdbcResult<>(jdbcResult-> {
            try {
                return getMybatisModel1(dto, jdbcResult.getIsLowerCase(), jdbcResult.getIsValue());
            } catch (SQLException e) {
                return new ArrayList<>();
            }
        });
    }

    /*============ 模式三：JdbcColumnModel ============*/
    /**
     * 自定义模板查询
     */
    public static <T extends JdbcGetMod> List<T> queryCustomMods(PrepSqlDTO dto, Class<T> modType) throws SQLException {
        return getMybatisModel2(dto, modType);
    }

    /*=========================== 基础方法 ==========================*/

    /**
     * 模式一：
     * ResultSet转Map
     *
     * @return 结果集的Map集合
     */
    public static List<Map<String, Object>> getMybatisModel0(PrepSqlDTO dto, Boolean isLowercase, Boolean isAlias) throws SQLException {
        dto.switchConn();
        try {
            List<Map<String, Object>> mapMods = new ArrayList<>();
            ResultHandler<?> handler = handle -> {
                try {
                    ResultSet rs = ResetSetHolder.getResultSet();
                    ResultSetMetaData md = rs.getMetaData();
                    Map<String, Object> map = new HashMap<>();
                    //获取字段集合信息
                    int columnCount = md.getColumnCount();
                    for (int i = 1; i <= columnCount; i++) {
                        String fieldName = Boolean.TRUE.equals(isAlias) ? md.getColumnLabel(i) : md.getColumnName(i);
                        fieldName = Boolean.TRUE.equals(isLowercase) ? fieldName.toLowerCase() : fieldName;
                        map.put(fieldName, XSSEscape.escapeObj(rs.getObject(i)));
                    }
                    mapMods.add(map);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            sqlSession.select(SELECT_MAPPER, dto.getMapParams(), handler);
            return mapMods;
        }finally {
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }

    /**
     * 模式二：
     * 内置基础结果对象 （包含类型）
     *
     * @return 包含字段信息的结果集对象
     */
    public static List<List<JdbcColumnModel>> getMybatisModel1(PrepSqlDTO dto, Boolean isLowercase, Boolean isValue) throws SQLException {
        dto.switchConn();
        try {
            List<List<JdbcColumnModel>> includeFieldMods = new ArrayList<>();
            ResultHandler<?> handler =handle -> {
                try {
                    ResultSet rs = ResetSetHolder.getResultSet();
                    do{
                        includeFieldMods.add(JdbcColumnModel.getList(rs, isLowercase, isValue));
                    }while (rs.next());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };
            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            sqlSession.select(SELECT_MAPPER, dto.getMapParams(), handler);
            return includeFieldMods;
        }finally {
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }

    /**
     * 模式三：
     * 获取自定义对象模型集合
     *
     * @param <T> 自定义对象模型类型
     * @return 自定义对象集合
     * @throws SQLException ignore
     */
    public static <T extends JdbcGetMod> List<T> getMybatisModel2(PrepSqlDTO dto, Class<T> modType) throws SQLException {
        dto.switchConn();
        try {
            List<T> customMods = new ArrayList<>();
            String dbEncode = dto.getDbLinkEntity().getDbType();
            ResultHandler<?> handler = handle -> {
                try {
                    T t = modType.getDeclaredConstructor().newInstance();
                    t.setMod(new ModelDTO(ResetSetHolder.getResultSet(), dbEncode));
                    t = XSSEscape.escapeObj(t);
                    customMods.add(t);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            };

            @Cleanup SqlSession sqlSession = getSqlSessionFactory().openSession();
            sqlSession.select(SELECT_MAPPER, dto.getMapParams(), handler);
            //返回值：自定义jdbc模型对象
            return customMods;
        }finally{
            if(dto.getPreConnection() == null) {
                DynamicDataSourceUtil.clearSwitchDataSource();
            }
        }
    }




}
