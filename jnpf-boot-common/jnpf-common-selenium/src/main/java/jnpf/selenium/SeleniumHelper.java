package jnpf.selenium;

import jnpf.selenium.consts.SeleniumConsts;
import jnpf.selenium.driver.SeleniumBrowser;
import jnpf.selenium.properties.SeleniumProperties;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class SeleniumHelper implements ApplicationContextAware {

    private static ApplicationContext applicationContext;

    private static SeleniumProperties seleniumProperties;

    public static void setSeleniumProperties(SeleniumProperties seleniumProperties) {
        SeleniumHelper.seleniumProperties = seleniumProperties;
    }

    public static SeleniumProperties getSeleniumProperties() {
        return seleniumProperties;
    }

    public static <T extends SeleniumBrowser<?, ?, ?>> T getBrowser() {
        SeleniumBrowser<?, ?, ?> seleniumBrowser = (SeleniumBrowser<?, ?, ?>) applicationContext.getBean(SeleniumConsts.BROWSER_BEAN_PREFIX + seleniumProperties.getBrowserType());
        return (T) seleniumBrowser;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        SeleniumHelper.applicationContext = applicationContext;
        SeleniumHelper.setSeleniumProperties(applicationContext.getBean(SeleniumProperties.class));
    }
}
