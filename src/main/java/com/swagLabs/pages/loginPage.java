package com.swagLabs.pages;

import com.swagLabs.utils.BrowserActions;
import com.swagLabs.utils.CustomSoftAssertion;
import com.swagLabs.utils.ElementActions;
import com.swagLabs.utils.Validation;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class loginPage {

    //locators
    private final WebDriver driver;
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage= By.cssSelector("[data-test=\"error\"]");

    //constructor
    public loginPage(WebDriver driver){
        this.driver= driver;
    }


    //actions

    // Navigate to login page
    @Step("Navigate to the login page")
    public void navigateToLoginPage()
    {
        BrowserActions.navigateToURL(driver,"https://www.saucedemo.com/");
    }

    @Step("Enter username: {0}")
    public loginPage enterUsername(String username)
    {
        ElementActions.sendData(driver,this.username,username);
        return this;
    }

    @Step("Enter password: {0}")
    public loginPage enterPassword(String pass)
    {
        ElementActions.sendData(driver,this.password,pass);
        return this;
    }

    @Step("Click on login button")
    public loginPage clickOnLoginButton()
    {
        ElementActions.clickOn(driver,this.loginButton);
        return this;
    }

    @Step("Get error message")
    public String getErrorMessage()
    {
        return ElementActions.getText(driver, errorMessage);
    }

    //validations
    @Step("Assert Login Page URL")
    public loginPage assertLoginPageURL(){
        CustomSoftAssertion.softAssertion.assertEquals(BrowserActions.getCurrentURL(driver),
                "https://www.saucedemo.com/inventory.html");
        return this;
    }

    @Step("Assert Login Page Title")
    public loginPage assertLoginPageTitle(){
        CustomSoftAssertion.softAssertion.assertEquals(BrowserActions.getPageTitle(driver),
                "Swag Labs");
        return this;
    }

    @Step("Assert Success Login")
    public loginPage assertSuccessLogin()
    {
        Validation.validatePageURL(driver,"https://www.saucedemo.com/inventory.html");
        return this;
    }

    @Step("Assert Unsuccess Login")
    public loginPage assertUnSuccessLogin()
    {
        Validation.validateEqual(getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service",
                "error message is not as expected");
        return this;
    }
}
