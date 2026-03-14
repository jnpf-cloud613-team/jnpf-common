package jnpf.socials.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;


/**
 * 流程设计
 *
 * @author JNPF开发平台组
 * @version V3.4.2
 * @copyright 引迈信息技术有限公司
 * @date 2022/9/6 14:58:23
 */
@Component
@ConfigurationProperties(prefix = SocialsConfig.PREFIX)
public class SocialsConfig {

    public static final String PREFIX = "socials";

    private boolean socialsEnabled = false;

    private List<CustomAuthConfig> config;

    private Map<String, CustomAuthConfig> socialMap;

    public SocialsConfig() {
    }

    @Autowired
    public SocialsConfig(List<CustomAuthConfig> config, Map<String, CustomAuthConfig> socialMap) {
        this.config = config;
        this.socialMap = socialMap.entrySet().stream()
                .filter(item -> item.getValue().isEnabled())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (oldValue, newValue) -> oldValue,
                        LinkedHashMap::new
                ));
    }

    public boolean isSocialsEnabled() {
        return socialsEnabled;
    }

    public void setSocialsEnabled(boolean socialsEnabled) {
        this.socialsEnabled = socialsEnabled;
    }

    public void setConfig(List<CustomAuthConfig> config) {
        this.config = config;
        this.socialMap = new HashMap<>();
        config.stream().forEach(item ->
            this.socialMap.put(item.getProvider(), item)
        );
    }

    public List<CustomAuthConfig> getConfig() {
        return config;
    }

    public Map<String, CustomAuthConfig> getSocialMap() {
        return socialMap;
    }


}
