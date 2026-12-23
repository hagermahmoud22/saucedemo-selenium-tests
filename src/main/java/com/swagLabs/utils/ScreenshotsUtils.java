package com.swagLabs.utils;

import com.swagLabs.drivers.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class ScreenshotsUtils {

    public static final String SCREENSHOT_PATH = "test-outputs/screenshots/";

    private ScreenshotsUtils (){
        super();
    }

    public static void takeScreenshot(String screenshotName){
        try {
            File screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(SCREENSHOT_PATH+ screenshotName + ".png");
            FileUtils.copyFile(screenshot,screenshotFile);
        }
        catch (Exception e) {
            LogsUtil.error("Failed to take screenshot: " + e.getMessage());
        }
    }
}
