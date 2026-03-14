package jnpf.i18n.provider;


import jnpf.i18n.core.MyReloadableResourceBundleMessageSource;

import java.io.IOException;

/**
 * 自定义消息来源提供者
 *
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2024/3/21 14:00
 */
public interface MessageSourceProvider {

    String PROPERTIES_SUFFIX = ".properties";

    String loadMessageResource(String filename, MyReloadableResourceBundleMessageSource messageSource) throws IOException;
}
