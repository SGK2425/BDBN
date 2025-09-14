package com.quantum.steps.ui.overviewPage.craDirectDeposit;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;
public class CRADirectDepositMobile extends CRADirectDepositBase {
    private By infoSourceLink = By.xpath(String.format("//span[contains(text(),'%s')]", LocaleWeb.CRADirectDeposit.infoSourceLink));
    private By termsConditionsClose = By.xpath("//fdc-icon-button//button[contains(@id,'cra-terms-and-conditions-modal-close-button')]");

    @Override
    public void clickInfoSourceLink() throws Exception {
        Logger.logComment("Verifying the Info Source link is opened and page title is confirmed");
        clickElement(infoSourceLink);
        common.verifyPageTitle(LocaleWeb.CRADirectDeposit.infoSourcePageTitle);
    }

    @Override
    public void verifyInfoSourceExternalLinkClosed() throws Exception {
        switchToNativeContext();
        common.clickExitWebPage();
        common.clickYesLeave();
        switchToWebViewContext();
    }
    @Override
    public void closeTermsConditions() throws Exception {
        Logger.logComment("Terms & Conditions overlay to be closed");
        waitForAnElementPresenceToBeLocatedBy(termsConditionsClose, AutomationData.WAIT_TIME_10S);
        clickElement(termsConditionsClose);
    }
    @Override
    public void verifyConfirmationBodyAndImageIcons() throws Exception {
        Logger.logComment("The CRA Confirmation page Image icons not implemented in mobile version ");
    }
}
