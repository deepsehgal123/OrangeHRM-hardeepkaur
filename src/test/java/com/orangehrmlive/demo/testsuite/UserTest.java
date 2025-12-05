package com.orangehrmlive.demo.testsuite;

import com.orangehrmlive.demo.utilities.Utility;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.*;

public class UserTest extends Utility {

    String createdUsername;

    By adminTab = By.xpath("//span[text()='Admin']");
    By systemUsersHeader = By.xpath("//h5[text()='System Users']");
    By addButton = By.xpath("//button[normalize-space()='Add']");
    By addUserHeader = By.xpath("//h6[text()='Add User']");
    By userRoleDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[1]");
    By employeeNameField = By.xpath("//input[@placeholder='Type for hints...']");
    By usernameField = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    By statusDropdown = By.xpath("(//div[@class='oxd-select-text-input'])[2]");
    By passwordField = By.xpath("(//input[@type='password'])[1]");
    By confirmPasswordField = By.xpath("(//input[@type='password'])[2]");
    By saveButton = By.xpath("//button[normalize-space()='Save']");
    By successMessage = By.xpath("//div[contains(text(),'Successfully Saved')]");

    // Search locators
    By searchUsername = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    By searchUserRole = By.xpath("(//div[@class='oxd-select-text-input'])[1]");
    By searchStatus = By.xpath("(//div[@class='oxd-select-text-input'])[2]");
    By searchButton = By.xpath("//button[normalize-space()='Search']");
    By resetButton = By.xpath("//button[normalize-space()='Reset']");
    By recordFound = By.xpath("//span[contains(text(),'Record Found')]");
    By userCheckbox = By.xpath("(//i[@class='oxd-icon bi-check oxd-checkbox-input-icon'])[1]");
    By deleteButton = By.xpath("//button[normalize-space()='Delete']");
    By confirmDelete = By.xpath("//button[normalize-space()='Yes, Delete']");
    By deletedMessage = By.xpath("//div[contains(text(),'Successfully Deleted')]");

    @BeforeMethod
    public void openBrowserAndLogin() {
        // Implement login here using Utility class
    }

    @Test (groups = {"sanity,regression"})
    public void adminShouldAddUserSuccessfully() {
        clickOnElement(adminTab);
        Assert.assertTrue(verifyThatElementIsDisplayed(systemUsersHeader));

        clickOnElement(addButton);
        Assert.assertTrue(verifyThatElementIsDisplayed(addUserHeader));

        clickOnElement(userRoleDropdown);
        clickOnElement(By.xpath("//span[text()='Admin']"));

        sendTextToElement(employeeNameField, "Ananya Dash");
        sendTabAndEnterKey(employeeNameField);

        createdUsername = "User" + getRandomString(5);
        sendTextToElement(usernameField, createdUsername);

        clickOnElement(statusDropdown);
        clickOnElement(By.xpath("//span[text()='Disabled']"));

        sendTextToElement(passwordField, "Admin@1234");
        sendTextToElement(confirmPasswordField, "Admin@1234");

        clickOnElement(saveButton);
        Assert.assertTrue(verifyThatElementIsDisplayed(successMessage));
    }

    @Test(groups = {"smoke","regression"})
    public void searchTheUserCreatedAndVerifyIt() {
        clickOnElement(adminTab);
        Assert.assertTrue(verifyThatElementIsDisplayed(systemUsersHeader));

        sendTextToElement(searchUsername, createdUsername);

        clickOnElement(searchUserRole);
        clickOnElement(By.xpath("//span[text()='Admin']"));

        clickOnElement(searchStatus);
        clickOnElement(By.xpath("//span[text()='Disabled']"));

        clickOnElement(searchButton);

        By userEntry = By.xpath("//div[text()='" + createdUsername + "']");
        Assert.assertTrue(verifyThatElementIsDisplayed(userEntry));
    }

    @Test(groups = "regression")
    public void verifyThatAdminShouldDeleteTheUserSuccessfully() {
        clickOnElement(adminTab);
        Assert.assertTrue(verifyThatElementIsDisplayed(systemUsersHeader));

        sendTextToElement(searchUsername, createdUsername);

        clickOnElement(searchUserRole);
        clickOnElement(By.xpath("//span[text()='Admin']"));

        clickOnElement(searchStatus);
        clickOnElement(By.xpath("//span[text()='Disabled']"));

        clickOnElement(searchButton);

        By userEntry = By.xpath("//div[text()='" + createdUsername + "']");
        Assert.assertTrue(verifyThatElementIsDisplayed(userEntry));

        clickOnElement(userCheckbox);
        clickOnElement(deleteButton);
        clickOnElement(confirmDelete);

        Assert.assertTrue(verifyThatElementIsDisplayed(deletedMessage));
    }

    @DataProvider(name = "userSearchData")
    public Object[][] userSearchData() {
        return new Object[][]{
                {"Admin", "Admin", "Paul Collings", "Enable"},
                {"Cassidy.Hope", "ESS", "Cassidy Hope", "Enable"},
                {"Nina.Patel", "ESS", "Nina Patel", "Enable"},
                {"Odis.Adalwin", "Admin", "Odis Adalwin", "Enable"}
        };
    }

    @Test(groups = "regression")
    public void searchTheUserAndVerifyTheMessageRecordFound(String userName, String userRole, String employeeName, String status) {

        clickOnElement(adminTab);

        sendTextToElement(searchUsername, userName);

        clickOnElement(searchUserRole);
        clickOnElement(By.xpath("//span[text()='" + userRole + "']"));

        sendTextToElement(employeeNameField, employeeName);
        sendTabAndEnterKey(employeeNameField);

        clickOnElement(searchStatus);
        clickOnElement(By.xpath("//span[text()='" + status + "']"));

        clickOnElement(searchButton);

        Assert.assertTrue(verifyThatElementIsDisplayed(recordFound));

        By userEntry = By.xpath("//div[text()='" + userName + "']");
        Assert.assertTrue(verifyThatElementIsDisplayed(userEntry));

        clickOnElement(resetButton);
    }

    @AfterMethod
    public void tearDown() {
        // driver.quit();
    }
}
