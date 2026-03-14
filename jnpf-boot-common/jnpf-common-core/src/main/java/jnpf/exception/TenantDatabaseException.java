package jnpf.exception;

import lombok.experimental.Accessors;

/**
 * 租户数据库相关异常
 */
@Accessors(chain = true)
public class TenantDatabaseException extends TenantInvalidException {

    public TenantDatabaseException() {
        super();
    }

    public TenantDatabaseException(String message) {
        super(message);
    }

    public TenantDatabaseException(String message, Throwable cause) {
        super(message, cause);
    }
}
