package jnpf.exception;

/**
 * 数据加密异常
 */
public class EncryptFailException extends RuntimeException{

    public EncryptFailException(String message) {
        super(message);
    }

    public EncryptFailException(String message, Throwable cause) {
        super(message, cause);
    }
}
