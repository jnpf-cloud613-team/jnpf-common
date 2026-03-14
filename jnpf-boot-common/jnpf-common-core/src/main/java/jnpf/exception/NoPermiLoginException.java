package jnpf.exception;

import lombok.Getter;
import lombok.Setter;

/**
 * 无权限异常
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:53
 */
public class NoPermiLoginException extends RuntimeException {

    @Getter
    @Setter
    private Object data;
    public NoPermiLoginException(String message) {
        super(message);
    }

    public NoPermiLoginException(String message, Object data) {
        super(message);
        this.data = data;
    }

}
