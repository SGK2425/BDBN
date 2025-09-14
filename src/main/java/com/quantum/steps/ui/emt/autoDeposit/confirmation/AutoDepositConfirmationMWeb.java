package com.quantum.steps.ui.emt.autoDeposit.confirmation;

import com.quantum.interfaces.AutoDepositConfirmationInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.testng.Assert;

public class AutoDepositConfirmationMWeb extends AutoDepositConfirmationBase {

    private static String almostDoneTextLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.AutoDeposit.almostDoneText);
    private static String gotItButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.AutoDeposit.gotItBtnCaps);

    @Override
    public void waitForAutoDepositConfirmationScreen() throws Exception {
        waitForElementToLoadByLocator(almostDoneTextLocator, AutomationData.WAIT_TIME_30_MS);
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.almostDoneText), "Line 1 text does NOT match on confirmation screen");
        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.checkInboxText), "Line 2 text does NOT match on confirmation screen");
        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.youGetEmailText), "Line 3 text does NOT match on confirmation screen");
        Assert.assertTrue(isElementExistsByXpath(gotItButtonLocator, AutomationData.WAIT_TIME_1_MS), "Got it button does NOT match or exist on confirmation screen");
    }

    @Override
    public void selectGotItButton() throws Exception {
        clickElementByXPath(gotItButtonLocator);
        autoDepositList.waitForManageAutoDepositListScreen();
    }

    @Override
    public void registerAndVerifyEmailAndAccountOnConfirmation() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void verifyAutoDepositConfirmationBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }
}
