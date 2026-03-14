package jnpf.database.model.interfaces;


import jnpf.database.model.entity.DbLinkEntity;
import jnpf.database.sql.model.DbStruct;

/**
 * 数据源接口
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/10/28
 */
public interface DbSourceOrDbLink {

    DbStruct getDbStruct();

    DbLinkEntity init();

    DbLinkEntity init(String dbName);

    String getDbName();

    String getTenantDbName();

}
