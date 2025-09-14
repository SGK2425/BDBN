package com.quantum.steps.ui.emt.receive.confirmation;

import com.quantum.interfaces.ReceiveMoneyConfirmationInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.testng.Assert;

public class ReceiveMoneyConfirmationMWeb extends PageObject_Base implements ReceiveMoneyConfirmationInterface {

    private static String confirmationMessageLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.Commons.successText);
    private static String depositConfirmedLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.ReceiveMoney.depositConfirmText);
    private static String setupNowButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.ReceiveMoney.btnSetupNow);
    private static String maybeLaterButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.ReceiveMoney.btnMaybeLater);
    private static String noThanksButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.ReceiveMoney.btnNoThanks);

    private static String autoDepositTextLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.ReceiveMoney.autoDepositText);

    @Override
    public void waitForConfirmationScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(confirmationMessageLocator, AutomationData.WAIT_TIME_30_MS);
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        Assert.assertTrue(getElementTextByXPath(depositConfirmedLocator).contains(CHS_MoneyTransfer.defaultAmount), "Amount Deposited Text either does NOT exist or does NOT match");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.closeButtonLocator), "Close button does NOT exist");

        // Verify Button options on Confirmation screen
        Assert.assertTrue(isElementExistsOnScreenByXpath(setupNowButtonLocator), "'Setup Now' button does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(maybeLaterButtonLocator), "'Maybe Later' button does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(noThanksButtonLocator), "'No Thanks' button does NOT exist");
        Assert.assertTrue(getElementTextByXPath(autoDepositTextLocator).contains(LocaleMobile.ReceiveMoney.autoDepositInfoText), "Prompt Info text to Register for AutoDeposit does NOT match");
    }

    @Override
    public void dismissConfirmationScreen() throws Exception {
        clickElementByXPath(maybeLaterButtonLocator, AutomationData.WAIT_TIME_1S);
        accountSummary.waitForAccountsSummaryScreenToLoad();
    }

    @Override
    public void navigateToAutoDepositForm() throws Exception {
        clickElementByXPath(setupNowButtonLocator, AutomationData.WAIT_TIME_1S);
        common.waitForLoadingIndicatorToDisappear();
    }
}
