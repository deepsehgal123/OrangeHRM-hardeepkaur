package com.orangehrmlive.demo.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddUserPage {

    WebDriver driver;


    // Locators

    @FindBy(id = "systemUser_userType")
    private WebElement userRoleDropdown;

    @FindBy(id = "systemUser_employeeName_empName")
    private WebElement employeeNameField;

    @FindBy(id = "systemUser_userName")
    private WebElement usernameField;

    @FindBy(id = "systemUser_status")
    private WebElement statusDropdown;

    @FindBy(id = "systemUser_password")
    private WebElement passwordField;

    @FindBy(id = "systemUser_confirmPassword")
    private WebElement confirmPasswordField;

    @FindBy(id = "btnSave")
    private WebElement saveButton;

    @FindBy(id = "btnCancel")
    private WebElement cancelButton;


    // Constructor

    public AddUserPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Page Methods

    public void selectUserRole(String roleVisibleText) {
        Select select = new Select(userRoleDropdown);
        select.selectByVisibleText(roleVisibleText);
    }

    public void enterEmployeeName(String empName) {
        employeeNameField.clear();
        employeeNameField.sendKeys(empName);
        employeeNameField.sendKeys(Keys.ENTER); // handle autocomplete
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void selectStatus(String statusVisibleText) {
        Select select = new Select(statusDropdown);
        select.selectByVisibleText(statusVisibleText);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordField.clear();
        confirmPasswordField.sendKeys(confirmPassword);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void clickCancel() {
        cancelButton.click();
    }
}
