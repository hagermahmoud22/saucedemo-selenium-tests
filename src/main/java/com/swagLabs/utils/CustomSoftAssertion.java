package com.swagLabs.utils;

import io.qameta.allure.Step;
import org.testng.asserts.SoftAssert;

public class CustomSoftAssertion extends SoftAssert {

    // private CustomSoftAssertion (){}

    public static CustomSoftAssertion softAssertion = new CustomSoftAssertion();

    public static void customSoftAssert()
    {
        try {
            softAssertion.assertAll("Soft Assert");
        }
        catch(AssertionError error) {
        System.out.println("Soft Assert Failed");
         }

    }
}
