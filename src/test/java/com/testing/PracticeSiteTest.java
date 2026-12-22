package com.testing;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.practice.BaseUiTest;
import com.practice.pages.ControlsPage;
import com.practice.pages.LoginPage;

/** Scenarios describe behavior; browser lifecycle and locators live in shared code. */
public class PracticeSiteTest extends BaseUiTest {
    private LoginPage loginPage() { return new LoginPage(driver(), waitFor()); }
    private ControlsPage controlsPage() { return new ControlsPage(driver(), waitFor()); }

    @Test(groups = {"sanity", "authentication"})
    public void validLoginAndLogout() {
        open("/login");
        LoginPage page = loginPage();
        Assert.assertTrue(page.login("tomsmith", "SuperSecretPassword!").contains("You logged into a secure area!"));
        Assert.assertTrue(page.logout().contains("You logged out of the secure area!"));
    }

    @Test(groups = {"regression", "authentication"})
    public void invalidPasswordIsRejected() {
        open("/login");
        LoginPage page = loginPage();
        Assert.assertTrue(page.login("tomsmith", "incorrect-password").contains("Your password is invalid!"));
        Assert.assertFalse(page.hasLogout());
    }

    @Test(groups = {"regression", "forms"})
    public void checkboxCanBeToggled() {
        open("/checkboxes");
        WebElement checkbox = controlsPage().firstCheckbox();
        boolean initial = checkbox.isSelected();
        checkbox.click();
        Assert.assertEquals(checkbox.isSelected(), !initial);
        checkbox.click();
        Assert.assertEquals(checkbox.isSelected(), initial);
    }

    @Test(groups = {"regression", "forms"})
    public void dropdownSelectsOption() {
        open("/dropdown");
        Assert.assertEquals(controlsPage().selectOption("Option 2"), "Option 2");
    }

    @Test(groups = {"sanity", "elements"})
    public void addAndRemoveElement() {
        open("/add_remove_elements/");
        ControlsPage page = controlsPage();
        Assert.assertEquals(page.addElement(), "Delete");
        page.removeElement();
    }
}
