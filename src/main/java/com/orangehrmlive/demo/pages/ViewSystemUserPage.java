package com.orangehrmlive.demo.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ViewSystemUserPage {

    WebDriver driver;


    // Locators

    @FindBy(xpath = "//h1[contains(text(),'System Users')]")
    private WebElement systemUsersHeader;

    @FindBy(id = "searchSystemUser_userName")
    private WebElement usernameField;

    @FindBy(id = "searchSystemUser_userType")
    private WebElement userRoleDropdown;

    @FindBy(id = "searchSystemUser_employeeName_empName")
    private WebElement employeeNameField;

    @FindBy(id = "searchSystemUser_status")
    private WebElement statusDropdown;

    @FindBy(id = "searchBtn")
    private WebElement searchButton;

    @FindBy(id = "resetBtn")
    private WebElement resetButton;

    @FindBy(id = "btnAdd")
    private WebElement addButton;

    @FindBy(id = "btnDelete")
    private WebElement deleteButton;

    @FindBy(css = "table#resultTable tbody tr")
    private List<WebElement> searchResultRows;


    // Constructor

    public ViewSystemUserPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    // Page Methods

    public String getSystemUsersHeader() {
        return systemUsersHeader.getText();
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void selectUserRole(String roleVisibleText) {
        Select select = new Select(userRoleDropdown);
        select.selectByVisibleText(roleVisibleText);
    }

    public void enterEmployeeName(String empName) {
        employeeNameField.clear();
        employeeNameField.sendKeys(empName);
        employeeNameField.sendKeys(Keys.ENTER); // handle autocomplete
    }

    public void selectStatus(String statusVisibleText) {
        Select select = new Select(statusDropdown);
        select.selectByVisibleText(statusVisibleText);
    }

    public void clickSearchButton() {
        searchButton.click();
    }

    public void clickResetButton() {
        resetButton.click();
    }

    public void clickAddButton() {
        addButton.click();
    }

    public void clickDeleteButton() {
        deleteButton.click();
    }


    public boolean verifyUserInSearchResult(String username) {
        for (WebElement row : searchResultRows) {
            if (row.getText().contains(username)) {
                return true;
            }
        }
        return false;
    }
}
