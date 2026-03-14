package jnpf.i18n.provider;

import jnpf.constant.model.MCode;

import java.util.Locale;

/**
 * 动态翻译内容获取
 */
public interface I18nMessageProvider {

    MCode getI18nMessage(String code, Locale locale);
}
