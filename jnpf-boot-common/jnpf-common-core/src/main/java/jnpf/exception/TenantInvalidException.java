package jnpf.exception;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * 租户无效异常
 */
@Accessors(chain = true)
public class TenantInvalidException  extends RuntimeException{

    @Getter
    @Setter
    private String logMsg;
    @Getter
    @Setter
    private Object data;

    public TenantInvalidException() {
        super();
    }

    public TenantInvalidException(String message) {
        super(message);
    }

    public TenantInvalidException(String message, Throwable cause) {
        super(message, cause);
    }
}
