package jnpf.exception;

import lombok.Data;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:57
 */
@Data
public class WorkFlowException extends Exception {

    private Integer code = 400;
    private String dataMsg;

    public WorkFlowException(Integer code,String message) {
        super(message);
        this.code = code;
    }

    public WorkFlowException(String message,Throwable e) {
        super(message,e);
    }

    public WorkFlowException(String message) {
        super(message);
    }

    public WorkFlowException(String message,String dataMsg) {
        super(message);
        this.dataMsg = dataMsg;
    }

}
