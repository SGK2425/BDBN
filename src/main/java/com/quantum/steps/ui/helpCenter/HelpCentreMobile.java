package com.quantum.steps.ui.helpCenter;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;
import org.testng.Assert;


public class HelpCentreMobile extends HelpCentreBase {

    private static By helpCentreLink = By.xpath("//*[@id='hps-help']//*[contains(@class,'header-link-icon ng-star-inserted')]");
    private static By appversionXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.HelpCentre.appVersion));
    private By helpCentreTitle = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.HelpCentre.helpCentreHeader));


    @Override
    public void clickHelpCentreLink() throws Exception {
        clickElementBy(helpCentreLink, AutomationData.WAIT_TIME_30S);
    }
    @Override
    public void verifyHelpCentreTitle() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(helpCentreTitle, AutomationData.WAIT_TIME_30S);
        Assert.assertTrue(isElementExistsOnScreenBy(helpCentreTitle, AutomationData.WAIT_TIME_20S), "Help centre title match failed");
    }
    @Override
    public void verifyAppVersionHelpCentre() throws Exception {
        scrollToElement(appversionXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(appversionXpath, AutomationData.WAIT_TIME_10S), "App Version not found");
    }
}
