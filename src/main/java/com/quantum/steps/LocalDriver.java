package com.quantum.steps;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public  class LocalDriver extends RemoteWebDriver {

    public static RemoteWebDriver localdriver = null;

    protected void launch(String url) throws Exception{
        try {
            if (BaseTest.getBrowserName().equalsIgnoreCase("chrome")) {
                Logger.logAction("Opening Chrome Browser");
                String browserPath = System.getProperty("browserPath");
                //TODO: Reminder that the Chrome Driver Browser should be saved locally
                System.setProperty("webdriver.chrome.driver", browserPath);
                ChromeOptions handlingSSL = new ChromeOptions();
                handlingSSL.setAcceptInsecureCerts(true);
                localdriver = new ChromeDriver(handlingSSL);
                localdriver.navigate().to(url);
                localdriver.manage().window().maximize();
            } else {
                throw new Exception(String.format("local browser type not supported %s",System.getProperty("browserName")));
            }
        } catch (Exception ex){
            Logger.logWarning("something went wrong with launching URL");
            throw new Exception("something went wrong with launching URL");
        }
    }

    public RemoteWebDriver getDriver() {
        return localdriver;
    }
}