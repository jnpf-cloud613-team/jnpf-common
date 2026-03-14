package jnpf.i18n.util;

import jnpf.constant.model.MCode;
import jnpf.i18n.config.I18nProperties;
import jnpf.util.context.SpringContext;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * 国际化工具类
 *
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2024/3/21 14:00
 */
@Component
public class I18nUtil {

    I18nUtil(){}

    private static MessageSource messageSource = SpringContext.getBean(MessageSource.class);

    private static I18nProperties i18nProperties= SpringContext.getBean(I18nProperties.class);

    public static String getMessageStr(String code, String message, Locale locale, Object... args) {
        if (messageSource == null) {
            return message == null ? code : message;
        }
        if (message != null) {
            return messageSource.getMessage(code, args, message, locale);
        }
        return messageSource.getMessage(code, args, locale);
    }

    public static String getMessageStr(String code, String message, Object... args) {
        Locale locale;
        try {
            locale = LocaleContextHolder.getLocale();
        } catch (Exception e) {
            locale = Locale.forLanguageTag(i18nProperties.getDefaultLanguage());
        }
        return getMessageStr(code, message, locale, args);
    }


    public static String getMessageStr(MCode mCode, Locale locale, Object... args) {
        return getMessageStr(mCode.getCode(), mCode.getDesc(), locale, args);
    }

    public static String getMessageStr(MCode mCode, Object... args) {
        return getMessageStr(mCode.getCode(), mCode.getDesc(), args);
    }


}
