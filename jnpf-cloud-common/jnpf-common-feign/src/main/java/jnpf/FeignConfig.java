package jnpf;

import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import jnpf.base.UserInfo;
import jnpf.constant.GlobalConst;
import jnpf.consts.AuthConsts;
import jnpf.properties.SecurityProperties;
import jnpf.util.Constants;
import jnpf.util.ServletUtil;
import jnpf.util.UserProvider;
import jnpf.utils.FeignHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:51
 */
@Configuration
public class FeignConfig implements RequestInterceptor {

    private SecurityProperties securityProperties;

    @Autowired
    public void setSecurityProperties(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }

    @Override
    public void apply(RequestTemplate template) {
        //添加token
        Map<String, String> headers = FeignHolder.get();
        String token = null;
        if(headers != null){
            //通过FeignHolder调用
            template.header(Constants.USER_AGENT, headers.get(Constants.USER_AGENT));
            template.header(Constants.AUTHORIZATION, headers.get(Constants.AUTHORIZATION));
            template.header(Constants.X_REAL_IP, headers.get(Constants.X_REAL_IP));
            template.header(Constants.X_FORWARDED_FOR, headers.get(Constants.X_FORWARDED_FOR));
            template.header(Constants.APP_CODE, headers.get(Constants.APP_CODE));
            template.header(Constants.JNPF_ORIGIN, headers.get(Constants.JNPF_ORIGIN));
        }else {
            //先获取当前本地缓存中UserInfo的TOKEN
            //适配临时切换用户
            UserInfo userInfo = UserProvider.getLocalLoginUser();
            if(userInfo != null && userInfo.getToken() != null){
                token = userInfo.getToken();
                template.header(Constants.AUTHORIZATION, token);
            }
            //Web环境直接调用
            HttpServletRequest request = ServletUtil.getRequest();
            if (request != null) {
                if(token == null) {
                    template.header(Constants.AUTHORIZATION, request.getHeader(Constants.AUTHORIZATION));
                }
                template.header(Constants.USER_AGENT, request.getHeader(Constants.USER_AGENT));
                template.header(Constants.X_REAL_IP, request.getHeader(Constants.X_REAL_IP));
                template.header(Constants.X_FORWARDED_FOR, request.getHeader(Constants.X_FORWARDED_FOR));
                template.header(Constants.APP_CODE, request.getHeader(Constants.APP_CODE));
                template.header(Constants.JNPF_ORIGIN, request.getHeader(Constants.JNPF_ORIGIN));
            }
        }
        if(securityProperties.isEnableInnerAuth() || securityProperties.isEnablePreAuth()) {
            template.header(AuthConsts.INNER_TOKEN_KEY, UserProvider.getInnerAuthToken());
        }
        template.header(GlobalConst.HEADER_HOST, ServletUtil.getRequestHost());
    }

    /**
     * Openfeign调用日志
     * NONE,BASIC,HEADERS,FULL共有四种等级
     * @return
     */
    @Bean
    Logger.Level feignLoggerLeave(){
        return Logger.Level.FULL;
    }
}
