package com.orangehrmlive.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

    WebDriver driver;


    // Locators using PageFactory

    @FindBy(id = "menu_admin_UserManagement")
    private WebElement userManagementTab;

    @FindBy(id = "menu_admin_Job")
    private WebElement jobTab;

    @FindBy(id = "menu_admin_Organization")
    private WebElement organizationTab;


    // Constructor

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    // Page Methods / Actions

    public void clickUserManagement() {
        userManagementTab.click();
    }

    public void clickJobTab() {
        jobTab.click();
    }

    public void clickOrganizationTab() {
        organizationTab.click();
    }
}
