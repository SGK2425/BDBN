package com.quantum.steps.ui.emt.receive.review;

import com.quantum.interfaces.ReceiveMoneyReviewInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.chs.emt.moneyTransfer.CHS_MoneyTransfer;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class ReceiveMoneyReviewMWeb extends PageObject_Base implements ReceiveMoneyReviewInterface {

    private static String reviewTitleLocator = String.format("//*[contains(@class,'%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.ReceiveMoney.reviewTitle);
    private static String titleLocator = "//*[contains(@class,receiveMoneyTitle)]";
    private static String amountLocator = "//*[contains(@class,verificationAmount)]";
    private static String reviewFormLabelClass = "reviewFormLabel";
    private static String reviewFormValueClass = "reviewFormValue";
    private static String depositMoneyBtnLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.ReceiveMoney.btnDepositMoney);


    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(reviewTitleLocator, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void verifyReviewScreen() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenByXpath(titleLocator), "Deposit your money title locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(amountLocator), "Amount locator does NOT exist");
        Assert.assertTrue(isElementExistsOnScreenByXpath(CommonFunctionsMWeb.backButtonLocator), "Back button does NOT exist");

        // Verify labels and values in Review screen
        List<WebElement> elementLabel = findElementsBy(By.className(reviewFormLabelClass));
        List<WebElement> elementValue = findElementsBy(By.className(reviewFormValueClass));

        Assert.assertEquals(elementLabel.get(0).getText().trim(), LocaleMobile.ReceiveMoney.fromLabel, "From Sender Label does NOT exist");
        Assert.assertFalse(elementValue.get(0).getText().trim().isEmpty(), "Sender Name does NOT exist");

        Assert.assertEquals(elementLabel.get(1).getText().trim(), LocaleMobile.ReceiveMoney.formAccountLabel, "From Account Label does NOT exist");
        Assert.assertFalse(elementValue.get(1).getText().trim().isEmpty(), "Deposit Account does NOT exist");

        Assert.assertEquals(elementLabel.get(2).getText().trim(), LocaleMobile.ReceiveMoney.securityQuestionLabel, "Security Question Label does NOT exist");
        Assert.assertTrue(elementValue.get(2).getText().trim().contains(CHS_MoneyTransfer.defaultQuestion), "Security Question does NOT match");

        Assert.assertEquals(elementLabel.get(3).getText().trim(), LocaleMobile.ReceiveMoney.formMessageLabel, "Sender Message Label does NOT exist");
        Assert.assertTrue(elementValue.get(3).getText().trim().contains(CHS_MoneyTransfer.defaultMoneyTransferMessage), "Sender Message does NOT match");

        Assert.assertTrue(isElementExistsOnScreenByXpath(depositMoneyBtnLocator), "Deposit Money Button does NOT exist");
    }

    @Override
    public void depositMoney() throws Exception {
        clickElementByXPath(depositMoneyBtnLocator);
    }
}
