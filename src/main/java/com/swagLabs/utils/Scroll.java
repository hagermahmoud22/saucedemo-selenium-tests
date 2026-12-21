package com.swagLabs.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Scroll {
    private Scroll(){}

    // scroll to element
    @Step("Scrolling to element: {0}")
    public static void scrollToElement (WebDriver driver, By locator)
    {
        LogsUtil.info("Scrolling to Element: ", locator.toString());
        ((JavascriptExecutor)driver).
                executeScript("arguments[0].scrollIntoView;",ElementActions.findElement(driver, locator));
    }
}
