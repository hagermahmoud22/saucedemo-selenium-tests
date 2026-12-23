package com.swagLabs.tests;

import com.swagLabs.drivers.DriverManager;
import com.swagLabs.pages.loginPage;
import com.swagLabs.utils.AllureUtils;
import com.swagLabs.utils.BrowserActions;
import com.swagLabs.utils.FilesUtils;
import com.swagLabs.utils.ScreenshotsUtils;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.*;

import java.io.File;

public class loginTest {

    File allure_results = new File("test-outputs/allure-results");

    //variables
    private WebDriver driver;

    //Tests
    @Test
    public void successfulLogin()
    {
        new loginPage(driver).enterUsername("standard_user")
                .enterPassword("secret_sauce")
                .clickOnLoginButton()
                .assertSuccessLogin();
    }

    @Test
    public void unSuccessfulLogin()
    {
        new loginPage(driver).enterUsername("stan_user")
                .enterPassword("secreuce")
                .clickOnLoginButton()
                .assertUnSuccessLogin();
        ScreenshotsUtils.takeScreenshot("Unsuccessful-Login");
        AllureUtils.attachScreenshotToAllure("Unsuccessful-Login",
                "test-outputs/screenshots/Unsuccessful-Login.png");
    }

    //configuration

    @BeforeSuite
    public void beforeSuite(){
        FilesUtils.deleteFiles(allure_results);
    }

    @BeforeMethod
    public void setUp()
    {

        driver = DriverManager.createInstance("edge");
        new loginPage(driver).navigateToLoginPage();
    }

    @AfterMethod
    public void tearDown()
    {
        BrowserActions.closeBrowser(DriverManager.getDriver());
    }

    @AfterClass
    public void afterClass(){
        AllureUtils.attachLogsToAllureReport();
    }
}
