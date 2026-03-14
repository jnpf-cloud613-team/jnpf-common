package jnpf.consts;

import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 *
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 */
@Getter
@AllArgsConstructor
public enum LoginTicketStatus {

    /**
     * 登录成功
     */
    SUCCESS(1),
    /**
     * 未登录
     */
    UN_LOGIN(2),
    /**
     * 登录失败
     */
    ERR_LOGIN(3),
    /**
     * 未绑定
     */
    UN_BIND(4),
    /**
     * 失效
     */
    INVALID(5),
    /**
     * 多租户
     */
    MULTITENANCY(6),
    /**
     * 第三方账号未绑定账号，请绑定后重试
     */
    UN_BIND_MES(7),;

    private int status;
}
