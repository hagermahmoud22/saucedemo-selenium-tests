package com.swagLabs.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class BrowserActions {

    private BrowserActions(){}

    @Step("Navigating to URL: {url}")
    public static void navigateToURL(WebDriver driver, String url)
    {
        LogsUtil.info("Navigate to URL: ",url);
        driver.get(url);
    }

    //get current url
    @Step("Getting current URL")
    public static String getCurrentURL(WebDriver driver)
    {
        LogsUtil.info("Current Url is: ", driver.getCurrentUrl());
        return driver.getCurrentUrl();
    }

    //get page title
    @Step("Getting Page Title")
    public static String getPageTitle(WebDriver driver)
    {
        LogsUtil.info("Page Title: ", driver.getTitle());
        return driver.getTitle();
    }

    //refresh page
    @Step("Refreshing Page")
    public static void refreshPage(WebDriver driver)
    {
        LogsUtil.info("Refreshing the page");
        driver.navigate().refresh();
    }

    //close browser
    @Step("Closing browser")
    public static void closeBrowser(WebDriver driver){
        LogsUtil.info("Closing Browser");
        driver.quit();
    }
}
