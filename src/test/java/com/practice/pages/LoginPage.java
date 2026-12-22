package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final By FLASH = By.id("flash");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private void visibleClick(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    public String login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        visibleClick(By.cssSelector("button[type='submit']"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(FLASH)).getText();
    }

    public String logout() {
        visibleClick(By.cssSelector("a[href='/logout']"));
        // The secure page already contains a visible login flash. Wait for the
        // logout message so that a slow redirect cannot return the old text.
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                FLASH, "You logged out of the secure area!"));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(FLASH)).getText();
    }

    public boolean hasLogout() {
        return !driver.findElements(By.cssSelector("a[href='/logout']")).isEmpty();
    }
}
