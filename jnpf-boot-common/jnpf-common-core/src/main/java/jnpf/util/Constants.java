package jnpf.util;

/**
 * 通用常量信息
 *
 * @author jnpf
 */
public class Constants {

    private Constants(){}

    /**
     * token
     */
    public static final String AUTHORIZATION = "Authorization";

    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";

    /**
     * http请求
     */
    public static final String HTTP = "http://";

    /**
     * https请求
     */
    public static final String HTTPS = "https://";

    /**
     * 成功标记
     */
    public static final Integer SUCCESS = 200;

    /**
     * 失败标记
     */
    public static final Integer FAIL = 500;

    /**
     * 登录成功
     */
    public static final String LOGIN_SUCCESS = "Success";

    /**
     * 注销
     */
    public static final String LOGOUT = "Logout";

    /**
     * 注册
     */
    public static final String REGISTER = "Register";

    /**
     * 验证码 redis key
     */
    public static final String CAPTCHA_CODE_KEY = "captcha_codes:";

    /**
     * 验证码有效期（分钟）
     */
    public static final long CAPTCHA_EXPIRATION = 2;

    /**
     * 令牌有效期（分钟）
     */
    public static final long TOKEN_EXPIRE = 720;

    /**
     * swagger版本号
     */
    public static final String SWAGGER_VERSION = "3.4.8";

    /**
     * swagger版本号
     */
    public static final String USER_AGENT = "User-Agent";

    /**
     * 管理员账号
     */
    public static final String ADMIN_KEY = "admin";

    public static final String X_REAL_IP = "X-Real-IP";
    public static final String X_FORWARDED_FOR = "X-Forwarded-For";
    public static final String APP_CODE = "App-Code";
    public static final String JNPF_ORIGIN = "Jnpf-Origin";
}
