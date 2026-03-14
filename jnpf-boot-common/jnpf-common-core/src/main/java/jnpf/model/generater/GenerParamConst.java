package jnpf.model.generater;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Data
public class GenerParamConst implements Serializable {
    /**
     * 数据库连接
     */
    private String dbLinkId = "0";
    /**
     * 列表类型
     */
    private Integer columnType = 0;
    /**
     * 树形列表，父级字段
     */
    private String columnParentField;
    /**
     * 分组字段
     */
    private String groupField;
    /**
     * 分组外第一个字段
     */
    private String firstField;
    /**
     * 自增：1-雪花，2自增
     */
    private Integer primaryKeyPolicy = 1;
    /**
     * 逻辑删除
     */
    private Boolean logicalDelete = false;
    /**
     * 表单字段
     */
    private JSONArray fields = new JSONArray();
    /**
     * 数据过滤
     */
    private JSONObject ruleList = new JSONObject();
    /**
     * app数据过滤
     */
    private JSONObject ruleListApp = new JSONObject();
    /**
     * 复杂表头
     */
    private JSONArray complexHeaderList = new JSONArray();
    /**
     * 表列表
     */
    private JSONArray tableList = new JSONArray();
    /**
     * 表重命名
     */
    private Map<String, String> tableRenames = new HashMap<>();
    /**
     * 子表model名
     */
    private Map<String, String> tableFieldKey = new HashMap<>();
}
