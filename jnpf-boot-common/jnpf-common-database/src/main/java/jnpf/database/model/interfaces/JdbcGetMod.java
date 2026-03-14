package jnpf.database.model.interfaces;

import jnpf.database.model.dto.ModelDTO;

import java.sql.SQLException;

/**
 * 数据模板接口
 *
 * @author JNPF开发平台组 YY
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/10/06
 */
public interface JdbcGetMod {

     /**
      * 设置自定义模板接口
      * @param modelDTO 模板相关参数
      * @throws SQLException ignore
      */
     void setMod(ModelDTO modelDTO) throws SQLException;

}
