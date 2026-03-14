package jnpf.i18n.constant;


import jnpf.config.ConfigValueUtil;
import jnpf.util.context.SpringContext;

/**
 * 国际接口
 */
public class I18nApiConst {

    I18nApiConst(){}

    private static ConfigValueUtil configValueUtil = SpringContext.getBean(ConfigValueUtil.class);


    public static final String I18NLISTURL = configValueUtil.getApiDomain()+"/api/system/BaseLang/ServerLang";

}
