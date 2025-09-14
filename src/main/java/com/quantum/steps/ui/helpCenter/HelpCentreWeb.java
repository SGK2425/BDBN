package com.quantum.steps.ui.helpCenter;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;
import org.testng.Assert;

public class HelpCentreWeb extends HelpCentreBase {
    private By helpCentreLink = By.id("hps-help");
    private By helpCentreTitle = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.HelpCentre.helpCentreHeader));


    @Override
    public void clickHelpCentreLink() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(helpCentreLink, AutomationData.WAIT_TIME_20S);
        findElementBy(helpCentreLink).click();
    }
    @Override
    public void verifyHelpCentreTitle() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(helpCentreTitle, AutomationData.WAIT_TIME_30S);
        Boolean isTitleAvailable = findElementBy(helpCentreTitle).isDisplayed();
        Assert.assertTrue(isTitleAvailable, "Help centre title match failed");
        //verify help centre page title
        common.verifyPageTitle(LocaleWeb.HelpCentre.helpCentrePageTitle);
    }
    @Override
    public void verifyAppVersionHelpCentre() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }
}
