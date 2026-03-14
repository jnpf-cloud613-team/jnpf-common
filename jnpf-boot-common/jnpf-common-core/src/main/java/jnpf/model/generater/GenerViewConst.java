package jnpf.model.generater;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;

import java.io.Serializable;

@Data
public class GenerViewConst implements Serializable {
    /**
     * 列表类型
     */
    private Integer columnType = 0;
    /**
     * 分组字段
     */
    private String groupField;
    /**
     * 分组外第一个字段
     */
    private String firstField;
    /**
     * 视图接口id
     */
    private String interfaceId;
    /**
     * 视图接口参数
     */
    private JSONArray interfaceParam = new JSONArray();
    /**
     * 视图普通查询
     */
    private JSONArray searchList = new JSONArray();
    /**
     * 视图普通查询app
     */
    private JSONArray searchListApp = new JSONArray();
    /**
     * 视图列表字段
     */
    private JSONArray columnData = new JSONArray();
    /**
     * 视图列表字段app
     */
    private JSONArray columnDataApp = new JSONArray();
    /**
     * 复杂表头
     */
    private JSONArray complexHeaderList = new JSONArray();
}
