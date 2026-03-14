package jnpf.selenium.consts;

import org.slf4j.Marker;
import org.slf4j.MarkerFactory;

public class SeleniumConsts {

    private SeleniumConsts() {
    }

    public static final String SELENIUM = "selenium";

    public static final Marker MARKER = MarkerFactory.getMarker(SELENIUM);

    public static final String BROWSER_TYPE_CHROME = "CHROME";

    public static final String BROWSER_BEAN_PREFIX = "SELENIUM_";
}
