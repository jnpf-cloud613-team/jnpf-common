package jnpf.util.wxutil.mp;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

@Data
public class WxTemplateMsg {

    /**
     * 接收者openId
     */
    private String touser;
    /**
     * 模板ID
     */
    private String templateId;

    /**
     * 模板跳转链接
     */
    private String url;

    /**
     * 跳转app
     */
    private JSONObject miniprogram;

    // "miniprogram":{ 未加入
    // "appid":"xiaochengxuappid12345",
    // "pagepath":"index?foo=bar"
    // },

    /**
     * data数据
     */
    private TreeMap<String, Map<String, String>> data = new TreeMap<>();

    /**
     * 参数
     *
     * @param value 值
     * @param color 颜色 可不填
     * @return params
     */
    public static Map<String, String> item(String value, String color) {
        Map<String, String> params = new LinkedHashMap<>();
        params.put("value", value);
        params.put("color", color);
        return params;
    }

    public static JSONObject miniprogramData(String appid,String pagepath){
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("appid",appid);
        jsonObject.put("pagepath",pagepath);
        return jsonObject;
    }
}
