package jnpf.util;

import org.springframework.util.AntPathMatcher;
import org.springframework.util.ObjectUtils;

import java.util.List;

/**
 * URL匹配工具
 */
public class PathUtil {

    PathUtil(){}

    private static AntPathMatcher antPathMatcher = new AntPathMatcher();

    public static boolean isIgnorePath(String url, List<String> ignoreUrls){
        if(ObjectUtils.isEmpty(url)){
            return true;
        }
        if(ObjectUtils.isEmpty(ignoreUrls)){
            return false;
        }
        return ignoreUrls.stream().anyMatch(u -> url.startsWith(u) || antPathMatcher.match(u, url));
    }

}
