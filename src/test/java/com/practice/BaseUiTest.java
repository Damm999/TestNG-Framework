package com.practice;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.config.FrameworkConfig;
import com.driver.DriverFactory;
import java.time.Duration;

/** Each TestNG invocation owns a browser, including when methods run in parallel. */
public abstract class BaseUiTest {
    protected final FrameworkConfig config = FrameworkConfig.load();
    private final ThreadLocal<WebDriver> sessions = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() {
        sessions.set(DriverFactory.create(config.browser(), config.headless(), config.pageLoadSeconds()));
    }
    protected WebDriver driver() {
        WebDriver d = sessions.get();
        if (d == null) throw new IllegalStateException("No browser session for this test");
        return d;
    }
    protected WebDriverWait waitFor() {
        return new WebDriverWait(driver(), Duration.ofSeconds(config.waitSeconds()));
    }
    protected void open(String path) { driver().get(config.baseUrl() + path); }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        WebDriver d = sessions.get();
        if (d == null) { sessions.remove(); return; }
        try {
            if (config.screenshots().equals("always") ||
                (config.screenshots().equals("failure") && result.getStatus() == ITestResult.FAILURE)) {
                try {
                    Path dir = Path.of("target", "specweft-evidence");
                    Files.createDirectories(dir);
                    Path file = dir.resolve(result.getMethod().getMethodName() + "-" + UUID.randomUUID() + ".png");
                    Files.write(file, ((TakesScreenshot) d).getScreenshotAs(OutputType.BYTES));
                    ITestResult previous = Reporter.getCurrentTestResult();
                    try {
                        Reporter.setCurrentTestResult(result);
                        Reporter.log("specweft:screenshot:" + file.toString().replace('\\', '/'), true);
                    } finally { Reporter.setCurrentTestResult(previous); }
                } catch (Exception e) {
                    Reporter.log("Screenshot unavailable: " + e.getClass().getSimpleName(), true);
                }
            }
        } finally {
            try { d.quit(); }
            catch (WebDriverException e) { Reporter.log("Browser cleanup failed: " + e.getClass().getSimpleName(), true); }
            finally { sessions.remove(); }
        }
    }
}
