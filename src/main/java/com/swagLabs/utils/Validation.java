package com.swagLabs.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Validation {

    //1. constructor

    private Validation(){}

    @Step("Validate True")
    public static void validateTrue(Boolean condition, String message){
        Assert.assertTrue(condition,message);
    }

    @Step("Validate False")
    public static void validateFalse(Boolean condition, String message){
        Assert.assertFalse(condition,message);
    }

    @Step("Validate equals")
    public static void validateEqual(String actual, String expected, String message){
        LogsUtil.info("Assert For first Validation");
        Assert.assertEquals(actual, expected, message);
    }

    @Step("Validate not equals")
    public static void validateNotEqual(String actual, String expected, String message){
        LogsUtil.info("Assert For second Validation");
        Assert.assertNotEquals(actual, expected, message);
    }
    @Step("Validate Page URL: {expected}")
    public static void validatePageURL(WebDriver driver, String expected){
        LogsUtil.info("Assert For Validation Page URL");
        Assert.assertEquals(BrowserActions.getCurrentURL(driver), expected);
    }

    @Step("Validate Page Title: {expected}")
    public static void validatePageTitle(WebDriver driver, String expected){
        LogsUtil.info("Assert For Validation Page Title");
        Assert.assertEquals(BrowserActions.getPageTitle(driver), expected);
    }
}
