package jnpf.util;

import jnpf.exception.DataException;
import org.springframework.util.ReflectionUtils;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Java执行js代码工具类
 *
 * @author ：JNPF开发平台组
 * @version: V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date ：2022/5/28 9:44
 */
public class JScriptUtil {

    JScriptUtil(){}

    private static ScriptEngineFactory scriptEngineFactory;
    private static Method createMathod;


    static {
        ScriptEngineManager scriptEngineManager = new ScriptEngineManager();
        if(!scriptEngineManager.getEngineFactories().isEmpty()) {
            scriptEngineFactory = scriptEngineManager.getEngineFactories().get(0);
            createMathod = ReflectionUtils.findMethod(scriptEngineFactory.getClass(), "getScriptEngine", String[].class);
        }else{
            throw new DataException("JS引擎为空");
        }
    }

    /**
     * 数据接口通用定义函数
     */
    public static final String JSCONTENT = "var method = function(data) {" +
            "${jsContent}" +
            "};" +
            "var result = method(${data});" +
            "if(typeof(result)=='object'){JSON.stringify(result);}else{result;};;";

    /**
     * 调用js代码
     * @param script 脚本内容
     * @return 如果JS内返回的是对象 返回内容为ScriptObjectMirror
     * @throws ScriptException
     */
    public static Object callJs(String script) throws ScriptException {
        ScriptEngine scriptEngine = null;
        try {
            List<Object> list = new ArrayList<>();
            list.add(new String[]{"--no-java"});
            scriptEngine = (ScriptEngine) createMathod.invoke(scriptEngineFactory, list.toArray());
        } catch (Exception e) {
            throw new DataException(e.getMessage());
        }
        return scriptEngine.eval(script);
    }


    /**
     * 调用js代码, 处理JSON数据 返回JSON数据
     *
     * @param dataProcessing 数据处理函数
     * @param data JSON对象/数组
     * @return JSON对象/数组
     */
    public static Object callJs(String dataProcessing, Object data) throws ScriptException {
        String jsContent = getJsContent(dataProcessing);
        if (StringUtil.isEmpty(dataProcessing)) {
            return data;
        }
        String replace = JSCONTENT.replace("${jsContent}", jsContent);
        replace = replace.replace("${data}", JsonUtil.getObjectToString(data));
        Object result = callJs(replace);

        try {
            return JsonUtil.getJsonToListMap(result.toString());
        } catch (Exception e) {
            try {
                return JsonUtil.stringToMap(result.toString());
            } catch (Exception ee) {
                return result;
            }
        }
    }

    /**
     * 返回js内容
     *
     * @param dataProcessing
     * @return
     */
    public static String getJsContent(String dataProcessing) {
        if (StringUtil.isNotEmpty(dataProcessing) && !dataProcessing.isEmpty()) {
            // 获取位置
            int indexOf = dataProcessing.indexOf("{");
            if (indexOf > -1) {
                dataProcessing = dataProcessing.substring(indexOf + 1);
            }
            int lastIndexOf = dataProcessing.lastIndexOf("}");
            if (lastIndexOf > -1) {
                dataProcessing = dataProcessing.substring(0, lastIndexOf);
            }
            return dataProcessing;
        }
        return "";
    }

}
