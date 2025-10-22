package com.swaglabs.automation.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppiumConfig {
    private static final String APP_PATH = "src/test/resources/app/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk";
    private static final String APPIUM_SERVER_URL = "http://127.0.0.1:4723";

    public static AndroidDriver<WebElement> setupDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setApp(System.getProperty("user.dir") + "/" + APP_PATH)
                .setDeviceName("Pixel_4_API_30")
                .setAutomationName("UiAutomator2")
                .setNewCommandTimeout(Duration.ofSeconds(60));

        return new AndroidDriver<>(new URL(APPIUM_SERVER_URL), options);
    }
}