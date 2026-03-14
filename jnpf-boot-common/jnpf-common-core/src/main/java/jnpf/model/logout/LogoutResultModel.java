package jnpf.model.logout;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 退出接口返回结果
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 * @date 2024/11/11 14:19
 */
@Data
@Accessors(chain = true)
public class LogoutResultModel {

    //单点注销后端接口地址
    private String ssoLogoutApiUrl;
}
