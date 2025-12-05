package com.orangehrmlive.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;


    // Locators using PageFactory

    @FindBy(css = "img.brand-logo") // Example logo selector
    private WebElement orangeHRMLogo;

    @FindBy(id = "menu_admin_viewAdminModule")
    private WebElement adminTab;

    @FindBy(id = "menu_pim_viewPimModule")
    private WebElement pimTab;

    @FindBy(id = "menu_leave_viewLeaveModule")
    private WebElement leaveTab;

    @FindBy(id = "menu_dashboard_index")
    private WebElement dashboardTab;

    @FindBy(id = "welcome")
    private WebElement welcomeText;

    // Constructor

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    // Page Methods / Actions

    public void clickAdminTab() {
        adminTab.click();
    }

    public void clickPIMTab() {
        pimTab.click();
    }

    public void clickLeaveTab() {
        leaveTab.click();
    }

    public void clickDashboardTab() {
        dashboardTab.click();
    }

    public String getWelcomeText() {
        return welcomeText.getText();
    }

    public boolean isLogoDisplayed() {
        return orangeHRMLogo.isDisplayed();
    }
}

