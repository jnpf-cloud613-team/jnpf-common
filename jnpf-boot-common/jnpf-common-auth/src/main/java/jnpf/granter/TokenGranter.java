package jnpf.granter;

import jnpf.base.ActionResult;
import jnpf.exception.LoginException;
import jnpf.model.logout.LogoutResultModel;

import java.util.Map;


/**
 *
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 */
public interface TokenGranter {

    ActionResult granter(Map<String, String> loginParameters) throws LoginException;


    ActionResult<LogoutResultModel> logout();

    boolean requiresAuthentication();

}
