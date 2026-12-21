package com.swagLabs.drivers;

import com.swagLabs.utils.LogsUtil;
import io.qameta.allure.Step;
import net.bytebuddy.implementation.bind.annotation.Super;
import org.openqa.selenium.WebDriver;

import static org.testng.Assert.fail;

public class DriverManager {
    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private DriverManager()
    {
        super();
    }

    @Step("Create driver instance on: {browserName}")
    public static WebDriver createInstance(String browserName){
        WebDriver driver= BrowserFactory.getBrowser(browserName);
        LogsUtil.info("Driver created on :", browserName);
        setDriver(driver);
        return getDriver();
    }

    public static WebDriver getDriver(){
        if (driverThreadLocal.get()==null){
            LogsUtil.error("Driver is null");
            LogsUtil.error("Driver is null");
            fail("Driver is null");
        }
        return driverThreadLocal.get();
    }

    public static void setDriver(WebDriver driver){
        driverThreadLocal.set(driver);
    }
}
