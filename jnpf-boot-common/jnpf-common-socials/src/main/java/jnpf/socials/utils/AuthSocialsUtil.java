package jnpf.socials.utils;

import cn.hutool.core.text.StrPool;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.xkcoding.http.config.HttpConfig;
import jnpf.config.ConfigValueUtil;
import jnpf.constant.MsgCode;
import jnpf.consts.RedisConst;
import jnpf.socials.config.CustomAuthConfig;
import jnpf.socials.config.SocialsConfig;
import jnpf.socials.request.AuthDingTalkNewRequest;
import jnpf.socials.request.AuthWeChatEnterpriseWWQrcodeRequest;
import jnpf.util.Constants;
import jnpf.util.RedisUtil;
import jnpf.util.StringUtil;
import jnpf.util.context.SpringContext;
import me.zhyd.oauth.config.AuthSource;
import me.zhyd.oauth.enums.scope.*;
import me.zhyd.oauth.exception.AuthException;
import me.zhyd.oauth.request.*;
import me.zhyd.oauth.utils.AuthScopeUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;

/**
 * 流程设计
 *
 * @author JNPF开发平台组
 * @version V3.4.2
 * @copyright 引迈信息技术有限公司
 * @date 2022/7/21 12:00:56
 */
@Component
public class AuthSocialsUtil {

    private static String suitaccesstoken = "suitaccesstoken";

    private SocialsConfig socialsConfig;
    private ConfigValueUtil configValueUtil;

    private static RedisUtil redisUtil = SpringContext.getBean(RedisUtil.class);

    @Autowired
    public void setSocialsConfig(SocialsConfig socialsConfig) {
        this.socialsConfig = socialsConfig;
    }

    @Autowired
    public void setConfigValueUtil(ConfigValueUtil configValueUtil) {
        this.configValueUtil = configValueUtil;
    }

    // 针对国外平台配置代理
    private HttpConfig httpConfig = null;


    /**
     * 根据配置信息获取请求对象
     *
     * @param
     * @return
     * @copyright 引迈信息技术有限公司
     * @date 2022/7/21
     */
    public AuthRequest getAuthRequest(String source, String userId, boolean isLogin, String ticket, String tenantId) {
        AuthRequest authRequest = null;
        String addUrlStr = "";
        String urlStr = configValueUtil.getApiDomain() + "/api/oauth/Login/socials?source=" + source;
        if (!isLogin) {
            urlStr = configValueUtil.getApiDomain() + "/api/oauth/Login/socials?source=" + source;
        }
        if (StringUtil.isNotEmpty(userId)) {
            addUrlStr = "&userId=" + userId;
        }
        if (StringUtil.isNotEmpty(ticket)) {
            addUrlStr = "&jnpf_ticket=" + ticket;
        }
        if (StringUtil.isNotEmpty(tenantId)) {
            addUrlStr += "&tenantId=" + tenantId;
        }
        String url = urlStr + addUrlStr;
        String platform = source.toLowerCase();
        CustomAuthConfig socialConfig = socialsConfig.getSocialMap().get(platform);
        CustomAuthConfig newSocialConfig = new CustomAuthConfig();
        BeanUtils.copyProperties(socialConfig, newSocialConfig);
        newSocialConfig.setRedirectUri(url);
        String encode = null;
        try {
            encode = URLEncoder.encode(newSocialConfig.getRedirectUri(), Constants.UTF8);
        } catch (UnsupportedEncodingException e) {
            e.getStackTrace();
        }

        // 针对国外平台配置代理
        switch (platform) {
            case "dingtalk":
                authRequest = new AuthDingTalkNewRequest(newSocialConfig);
                break;
            case "qq":
                authRequest = new AuthQqRequest(newSocialConfig);
                break;
            case "wechat_open":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthWeChatOpenRequest(newSocialConfig);
                break;
            case "github":
                newSocialConfig.setRedirectUri(encode);
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGithubScope.values()));
                if (httpConfig != null) {
                    newSocialConfig.setHttpConfig(httpConfig);
                }
                authRequest = new AuthGithubRequest(newSocialConfig);
                break;
            case "wechat_enterprise":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthWeChatEnterpriseQrcodeRequest(newSocialConfig);
                break;
            case "wechat_enterprise_ww":
                newSocialConfig.setRedirectUri(encode);
                authRequest = new AuthWeChatEnterpriseWWQrcodeRequest(newSocialConfig);
                break;
            case "feishu":
                authRequest = new AuthFeishuRequest(newSocialConfig);
                break;
            case "baidu":
                newSocialConfig.setScopes(Arrays.asList(
                        AuthBaiduScope.BASIC.getScope(),
                        AuthBaiduScope.SUPER_MSG.getScope(),
                        AuthBaiduScope.NETDISK.getScope()
                ));
                authRequest = new AuthBaiduRequest(newSocialConfig);
                break;
            case "gitee":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGiteeScope.values()));
                authRequest = new AuthGiteeRequest(newSocialConfig);
                break;
            case "weibo":
                newSocialConfig.setScopes(Arrays.asList(
                        AuthWeiboScope.EMAIL.getScope(),
                        AuthWeiboScope.FRIENDSHIPS_GROUPS_READ.getScope(),
                        AuthWeiboScope.STATUSES_TO_ME_READ.getScope()
                ));
                authRequest = new AuthWeiboRequest(newSocialConfig);
                break;
            case "coding":
                newSocialConfig.setDomainPrefix("");
                newSocialConfig.setScopes(Arrays.asList(
                        AuthCodingScope.USER.getScope(),
                        AuthCodingScope.USER_EMAIL.getScope(),
                        AuthCodingScope.USER_PHONE.getScope()
                ));
                authRequest = new AuthCodingRequest(newSocialConfig);
                break;
            case "google":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGoogleScope.USER_EMAIL, AuthGoogleScope.USER_PROFILE, AuthGoogleScope.USER_OPENID));
                if (httpConfig != null) {
                    newSocialConfig.setHttpConfig(httpConfig);
                }
                authRequest = new AuthGoogleRequest(socialConfig);
                break;
            case "facebook":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthFacebookScope.values()));
                if (httpConfig != null) {
                    newSocialConfig.setHttpConfig(httpConfig);
                }
                authRequest = new AuthFacebookRequest(newSocialConfig);
                break;
            case "microsoft":
                newSocialConfig.setScopes(Arrays.asList(
                        AuthMicrosoftScope.USER_READ.getScope(),
                        AuthMicrosoftScope.USER_READWRITE.getScope(),
                        AuthMicrosoftScope.USER_READBASIC_ALL.getScope(),
                        AuthMicrosoftScope.USER_READ_ALL.getScope(),
                        AuthMicrosoftScope.USER_READWRITE_ALL.getScope(),
                        AuthMicrosoftScope.USER_INVITE_ALL.getScope(),
                        AuthMicrosoftScope.USER_EXPORT_ALL.getScope(),
                        AuthMicrosoftScope.USER_MANAGEIDENTITIES_ALL.getScope(),
                        AuthMicrosoftScope.FILES_READ.getScope()
                ));
                authRequest = new AuthMicrosoftRequest(newSocialConfig);
                break;
            case "pinterest":
                if (httpConfig != null) {
                    newSocialConfig.setHttpConfig(httpConfig);
                }
                authRequest = new AuthPinterestRequest(newSocialConfig);
                break;
            case "huawei":
                newSocialConfig.setScopes(Arrays.asList(
                        AuthHuaweiV3Scope.BASE_PROFILE.getScope(),
                        AuthHuaweiV3Scope.MOBILE_NUMBER.getScope(),
                        AuthHuaweiV3Scope.ACCOUNTLIST.getScope(),
                        AuthHuaweiV3Scope.SCOPE_DRIVE_FILE.getScope(),
                        AuthHuaweiV3Scope.SCOPE_DRIVE_APPDATA.getScope()
                ));
                authRequest = new AuthHuaweiV3Request(newSocialConfig);
                break;
            case "gitlab":
                newSocialConfig.setScopes(AuthScopeUtils.getScopes(AuthGitlabScope.values()));
                authRequest = new AuthGitlabRequest(newSocialConfig);
                break;
            case "twitter":
                if (httpConfig != null) {
                    newSocialConfig.setHttpConfig(httpConfig);
                }
                authRequest = new AuthTwitterRequest(newSocialConfig);
                break;
            default:
                break;
        }
        if (null == authRequest) {
            throw new AuthException(MsgCode.OA024.get());
        }
        return authRequest;
    }

    public static void setSuitTicket(String suitId, String ticket) {
        redisUtil.insert(RedisConst.getRedisLock4JPrefix() + "suitticket" + StrPool.COLON + suitId, ticket, 1800000);
        redisUtil.remove(RedisConst.getRedisLock4JPrefix() + suitaccesstoken + StrPool.COLON + suitId);
    }

    public static String getSuitTicket(String suitId) {
        String key = RedisConst.getRedisLock4JPrefix() + "suitticket" + StrPool.COLON + suitId;
        return (String) redisUtil.getString(key);
    }


    public static void setSuitAccessToken(String suitId, String token) {
        redisUtil.insert(RedisConst.getRedisLock4JPrefix() + suitaccesstoken + StrPool.COLON + suitId, token, 72000000);
    }

    public static String getSuitAccessToken(String suitId) {
        String key = RedisConst.getRedisLock4JPrefix() + suitaccesstoken + StrPool.COLON + suitId;
        return (String) redisUtil.getString(key);
    }

    public static JSONObject checkResponse(String response, AuthSource source) {
        JSONObject object = JSON.parseObject(response);
        if (object.containsKey("errcode") && object.getIntValue("errcode") != 0) {
            throw new AuthException(object.getString("errmsg"), source);
        } else {
            return object;
        }
    }

}
