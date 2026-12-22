package com.driver;

import java.util.Locale;
import org.openqa.selenium.WebDriver;
import com.support.Browsers;

/** Compatibility facade for older tests. Prefer DriverFactory for new tests. */
public class Driver {
    private WebDriver driver;
    public WebDriver getDriver() { return driver; }
    public void setDriver(WebDriver driver) { this.driver = driver; }
    public WebDriver getWebdriver(String browserName) {
        if (browserName == null) throw new IllegalArgumentException("browserName is required");
        Browsers browser = Browsers.valueOf(browserName.trim().toUpperCase(Locale.ROOT));
        driver = DriverFactory.create(browser, false, 30);
        return driver;
    }
}
