package com.saurabh.optimizer.desiredCapabilities;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.IOSElement;
import io.appium.java_client.remote.AutomationName;
import io.appium.java_client.remote.MobileCapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class Practice_DesiredCapabilities {

    public static void main(String[] args) throws MalformedURLException, InterruptedException {

        DesiredCapabilities d = new DesiredCapabilities();
        d.setCapability(MobileCapabilityType.DEVICE_NAME, "iPhone 12");
        d.setCapability(MobileCapabilityType.PLATFORM_NAME, "iOS");
        d.setCapability(MobileCapabilityType.PLATFORM_VERSION, "18.0");
        d.setCapability(MobileCapabilityType.AUTOMATION_NAME, AutomationName.IOS_XCUI_TEST);
        d.setCapability(MobileCapabilityType.APP, "/Users/saurabhkumarsingh/Downloads/AirACE.app");

        URL url = new URL("http://127.0.0.1:4723");

        //Initializing iOS driver
        IOSDriver<IOSElement> driver = new IOSDriver<>(url, d);

        // Wait just to keep the app open
        Thread.sleep(5000);

        //Quit driver
        driver.quit();
    }
}