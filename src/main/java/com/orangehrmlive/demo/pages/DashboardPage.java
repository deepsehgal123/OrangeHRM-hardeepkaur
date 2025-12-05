package com.orangehrmlive.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    WebDriver driver;


    // Locators using PageFactory

    @FindBy(xpath = "//h1[contains(text(),'Dashboard')]")
    private WebElement dashboardHeaderText;

    // Constructor

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    // Page Methods

    public String getDashboardText() {
        return dashboardHeaderText.getText();
    }
}
