package jnpf.util;

import java.util.HashMap;
import java.util.Map;

/**
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2022/11/30 21:17
 */
public class LockObjectUtil {

    LockObjectUtil(){}

    private static Map<Object, Object> lockMap = new HashMap<>();

    public static synchronized Object addLockKey(Object key){
        return lockMap.computeIfAbsent(key, k -> key);
    }


}
