package com.quantum.steps.ui.emt.requestMoney.reviewScreen;

import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class RequestMoneyReviewMWeb extends RequestMoneyReviewBase {

    private static String reviewFormLabelClass = "reviewFormLabel";
    private static String reviewFormValueClass = "reviewFormValue";

    public static String reviewTitleLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.RequestMoney.reviewAndConfirm);
    private static String headingLocator = "//*[contains(@class, 'requestMoneyTitle')]";
    private static String amountLocator = "//*[contains(@class, 'verificationAmount')]/*[2]";
    private static String reviewFormLabelClassLocator = String.format("//*[contains(@class, '%s')]", reviewFormLabelClass);
    private static String reviewFormValueClassLocator = String.format("//*[contains(@class, '%s')]", reviewFormValueClass);
    private static String requestMoneyButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.RequestMoney.sendRequestButton.toUpperCase());

    private static By allDoneButtonXpath = By.xpath(String.format("//round-button[contains(@ng-reflect-analytics,'%s')]", LocaleMobile.Transfer.allDoneButtonCaps));

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(reviewTitleLocator, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void selectSendRequestButton() throws Exception {
        clickElementByXPath(requestMoneyButtonLocator);
    }

    @Override
    public void verifyContentAndSelectSendRequestButton() throws Exception {
        clickElementByXPath(requestMoneyButtonLocator);
        waitForElementToPresentAndDisplayed(allDoneButtonXpath, AutomationData.WAIT_TIME_20S);
        findElementBy(allDoneButtonXpath).click();
    }

    @Override
    public void verifyContent() throws Exception {
        Assert.assertEquals(getElementTextByXPath(headingLocator).trim(), LocaleMobile.RequestMoney.requestMoney, "Review Screen Heading title does NOT match");
        List<WebElement> reviewLabelElements = findElementsBy(By.xpath(reviewFormLabelClassLocator));
        Assert.assertEquals(reviewLabelElements.get(0).getText().trim(), LocaleMobile.RequestMoney.reviewFromLabel, "Contact label does NOT match");
        Assert.assertEquals(reviewLabelElements.get(1).getText().trim(), LocaleMobile.RequestMoney.reviewAccountLabel, "Account label does NOT match");
        Assert.assertEquals(reviewLabelElements.get(2).getText().trim(), LocaleMobile.RequestMoney.messageLabel, "Message label does NOT match");
        Assert.assertEquals(reviewLabelElements.get(3).getText().trim(), LocaleMobile.RequestMoney.yourDetailsLabel, "Name and Email label does NOT match");
    }

    @Override
    public void verifyRequestMoneyDetails() throws Exception {
        Assert.assertEquals(getElementTextByXPath(amountLocator).trim(), moneyRequest.getAmount(), "Amount in Review screen does NOT match with Request money form");
        List<WebElement> reviewValueElements = findElementsBy(By.xpath(reviewFormValueClassLocator));
        Assert.assertEquals(reviewValueElements.get(0).getText().trim(), moneyRequest.getContactName(), "Contact Name in Review screen does NOT match with Request money form");
        Assert.assertEquals(reviewValueElements.get(1).getText().trim(), moneyRequest.getContactEmail(), "Contact Email in Review screen does NOT match with Request money form");
        Assert.assertEquals(reviewValueElements.get(2).getText().trim(), moneyRequest.getAccount(), "Account in Review screen does NOT match with Request money form");
    }

    @Override
    public void verifyContactCard(Takeover takeOver) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }
}
