package com.swagLabs.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions {
    private ElementActions(){}

    // send data
    @Step("Sending data: {data} to the element: {locator} ")
    public static void sendData(WebDriver driver, By locator, String data){
        //wait - scroll - find - sendData
        Waits.waitForElementVisible(driver, locator);
        Scroll.scrollToElement(driver, locator);
        findElement(driver, locator).sendKeys(data);
        LogsUtil.info(" entered data is: ", data,"in the field: ", locator.toString());
    }

    // click
    @Step("Clicking on the element: {locator} ")
    public static void clickOn(WebDriver driver, By locator){

        //wait - scroll - find - click

        Waits.waitForElementClickable(driver, locator);
        Scroll.scrollToElement(driver, locator);
        findElement(driver, locator).click();
        LogsUtil.info("Clicked on element",locator.toString());
    }

    // get text
    @Step("Sending data to the element: {locator} ")
    public static String getText(WebDriver driver, By locator){

        //wait - scroll - find - get

        Waits.waitForElementVisible(driver, locator);
        Scroll.scrollToElement(driver, locator);
        LogsUtil.info("Getting text from:",locator.toString(),"Text:",findElement(driver,locator).getText());
        return findElement(driver,locator).getText();
    }

    //find element
    public static WebElement findElement(WebDriver driver,By locator){
        LogsUtil.info("WebElement: ",locator.toString());
        return driver.findElement(locator);
    }
}
