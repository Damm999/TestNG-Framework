package com.driver;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import com.support.Browsers;

/** Creates a new session per invocation. Selenium Manager resolves drivers when needed. */
public final class DriverFactory {
    private DriverFactory() { }
    public static WebDriver create(Browsers browser, boolean headless, int pageLoadSeconds) {
        WebDriver driver;
        switch (browser) {
            case CHROME:
                ChromeOptions chrome = new ChromeOptions();
                if (headless) chrome.addArguments("--headless=new", "--window-size=1280,900");
                driver = new ChromeDriver(chrome);
                break;
            case FIREFOX:
                FirefoxOptions firefox = new FirefoxOptions();
                if (headless) firefox.addArguments("-headless");
                driver = new FirefoxDriver(firefox);
                break;
            case EDGE:
                EdgeOptions edge = new EdgeOptions();
                if (headless) edge.addArguments("--headless", "--window-size=1280,900");
                driver = new EdgeDriver(edge);
                break;
            default: throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
        try {
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadSeconds));
            return driver;
        } catch (RuntimeException e) {
            try { driver.quit(); } catch (RuntimeException cleanup) { e.addSuppressed(cleanup); }
            throw e;
        }
    }
}
