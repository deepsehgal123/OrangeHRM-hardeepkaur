package com.orangehrmlive.demo.testsuite;


import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends Utility {

    By usernameField = By.name("username");
    By passwordField = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");
    By welcomeText = By.xpath("//h6[contains(text(),'Dashboard')]");
    By logoImage = By.xpath("//img[contains(@src,'orangehrm-logo.png')]");
    By userProfileIcon = By.xpath("//p[@class='oxd-userdropdown-name']");
    By logoutOption = By.xpath("//a[text()='Logout']");
    By loginPanelText = By.xpath("//h5[text()='Login']");
    By errorMessageField = By.xpath("//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']");

    @Test(groups = {"sanity,regression"})
    public void verifyUserShouldLoginSuccessfully() {
        sendTextToElement(By.name("username"), "Admin");
        sendTextToElement(By.name("password"), "admin123");
        clickOnElement(By.xpath("//button[@type='submit']"));


        Assert.assertTrue(verifyThatElementIsDisplayed(welcomeText));
    }

    @Test(groups = {"smoke,regression"})
    public void verifyThatTheLogoDisplayOnHomePage() {
        sendTextToElement(usernameField, "Admin");
        sendTextToElement(passwordField, "admin123");
        clickOnElement(loginButton);

        Assert.assertTrue(verifyThatElementIsDisplayed(logoImage));
    }

    @Test(groups = {"sanity,regression"})
    public void verifyUserShouldLogOutSuccessfully() {
        sendTextToElement(usernameField, "Admin");
        sendTextToElement(passwordField, "admin123");
        clickOnElement(loginButton);

        clickOnElement(userProfileIcon);
        mouseHoverToElementAndClick(logoutOption);

        Assert.assertTrue(verifyThatElementIsDisplayed(loginPanelText));
    }

   @Test(groups = "regression")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"", "test123", "Required"},
                {"test123@gmail.com", "", "Required"},
                {"test123", "test123", "Invalid credentials"},
                {"test123@gmail.com", "test123", "Invalid credentials"}
        };
    }

    @Test(groups = "regression")
    public void verifyErrorMessageWithInvalidCredentials(String username, String password, String expectedMessage) {
        sendTextToElement(usernameField, username);
        sendTextToElement(passwordField, password);
        clickOnElement(loginButton);

        Assert.assertTrue(getTextFromElement(errorMessageField).contains(expectedMessage));
    }
}
