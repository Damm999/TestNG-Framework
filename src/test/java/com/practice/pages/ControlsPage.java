package com.practice.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public final class ControlsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    public ControlsPage(WebDriver driver, WebDriverWait wait) { this.driver = driver; this.wait = wait; }
    private WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public WebElement firstCheckbox() { return visible(By.cssSelector("#checkboxes input[type='checkbox']")); }
    public String selectOption(String text) {
        Select select = new Select(visible(By.id("dropdown")));
        select.selectByVisibleText(text);
        return select.getFirstSelectedOption().getText();
    }
    public String addElement() {
        visible(By.cssSelector("button[onclick='addElement()']")).click();
        return visible(By.cssSelector("button.added-manually")).getText();
    }
    public void removeElement() {
        visible(By.cssSelector("button.added-manually")).click();
        wait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector("button.added-manually"), 0));
    }
}
