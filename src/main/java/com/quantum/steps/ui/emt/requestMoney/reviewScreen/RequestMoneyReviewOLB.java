package com.quantum.steps.ui.emt.requestMoney.reviewScreen;

import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.testng.Assert;

public class RequestMoneyReviewOLB extends RequestMoneyReviewBase {
    protected String reviewAndConfirmLocator = "//*[@id='homepage_right_column_body']/h2";
    protected static final String ReviewScreenText = LocaleOLB.RequestMoney.verifyRequestText;
    protected static final String sendRequestID = "btnConfirmSendMoneyRequest";
    protected static final String requestMoneyAmountLocator = "//*[@id='infoBox']/dl[3]/dd[1]";
    protected static final String requestMoneyAccountLocator = "//*[@id='infoBox']/dl[3]/dd[2]";
    protected static final String requestMoneyMessageLocator = "//*[@id='infoBox']/dl[3]/dd[3]";

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToLoadByID(sendRequestID);
    }

    @Override
    public void selectSendRequestButton() throws Exception {
        findElementAndClickByID(sendRequestID);
    }

    @Override
    public void verifyContentAndSelectSendRequestButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyContent() throws Exception {
        waitForReviewScreenToLoad();
        String reviewAndConfirmText = findElementByXpath(reviewAndConfirmLocator).getText();
        Assert.assertTrue(reviewAndConfirmText.contains(ReviewScreenText), String.format("Contact label is  (`%s`), Matches with Static text ,(`%s`)", reviewAndConfirmText, ReviewScreenText));
    }

    @Override
    public void verifyRequestMoneyDetails() throws Exception {
        Logger.logAction("Verify Request Money Verification Page Content");
        String onScreenAmount = getElementTextByXPath(requestMoneyAmountLocator).replaceAll(" ", "");
        Assert.assertEquals(onScreenAmount, moneyRequest.getAmount(), String.format("Request money amount (`%s`), does match with the expected amount: (`%s`)", onScreenAmount, moneyRequest.getAmount()));
        verifyElementXpathHasText(requestMoneyAccountLocator, moneyRequest.getAccount());
        verifyElementXpathHasText(requestMoneyMessageLocator, moneyRequest.getMessage());
    }

    @Override
    public void verifyContactCard(Takeover takeOver) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    /**
     * Verify the contents for Verification Screen copy
     *
     * @throws Exception
     */
    public void verifyVerificationScreenStaticText() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }
}
