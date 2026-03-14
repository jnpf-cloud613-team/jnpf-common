package jnpf.exception;


/**
 * 登录异常
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:53
 */
public class LoginException extends RuntimeException {


    private Object  data ;
    public LoginException(String message) {
        super(message);
    }

    public LoginException(String message, Object data) {
        super(message);
        this.data = data;
    }

    public Object getData() {
        return data;
    }
}
