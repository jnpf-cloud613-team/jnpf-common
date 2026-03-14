package jnpf.consts;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ScanCodeTicketStatus {

    /**
     * 已失效
     */
    INVALID(-1),
    /**
     * 未扫码
     */
    UN_SCAN_CODE(0),
    /**
     * 已扫码
     */
    SCAN_CODE(1),
    /**
     * 登录成功
     */
    SUCCESS(2);


    private int status;
}
