package jnpf.database.model.dto;

import lombok.Data;

import java.sql.ResultSet;

/**
 * 自定义模板参数对象
 *
 * @author JNPF开发平台组
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/10/18
 */
@Data
public class ModelDTO {

    public ModelDTO(ResultSet resultSet, String dbEncode){
        this.resultSet = resultSet;
        this.dbEncode = dbEncode;
    }

    public ModelDTO(ResultSet resultSet){
        this.resultSet = resultSet;
    }

    /**
     * 结果集
     */
    private ResultSet resultSet;

    /**
     * 数据基类
     */
    private String dbEncode;

}
