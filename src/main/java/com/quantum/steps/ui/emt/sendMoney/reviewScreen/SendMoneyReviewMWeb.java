package com.quantum.steps.ui.emt.sendMoney.reviewScreen;

import com.quantum.interfaces.SendMoneyReviewInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.emt.sendMoney.form.SendMoneyFormSteps;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class SendMoneyReviewMWeb extends PageObject_Base implements SendMoneyReviewInterface {

    private static String reviewFormLabelClass = "reviewFormLabel";
    private static String reviewFormValueClass = "reviewFormValue";

    public static String reviewTitleLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.SendMoney.reviewAndConfirm);
    private static String amountLocator = "//*[contains(@class, 'verificationAmount')]/*[2]";
    private static String headingLocator = "//*[contains(@class, 'sendMoneyTitle')]";
    private static String reviewFormLabelClassLocator = String.format("//*[contains(@class, '%s')]", reviewFormLabelClass);
    private static String reviewFormValueClassLocator = String.format("//*[contains(@class, '%s')]", reviewFormValueClass);
    private static String youShouldKnowLocator = "//*[contains(@class, 'you-should-know')]";
    private static String sendMoneyButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.SendMoney.btnSendMoneyCaps);

    private static By allDoneButtonXpath = By.xpath(String.format("//round-button[contains(@ng-reflect-analytics,'%s')]", LocaleMobile.Transfer.allDoneButtonCaps));

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        waitForElementToLoadByLocator(reviewTitleLocator, AutomationData.WAIT_TIME_5_MS);
    }

    @Override
    public void submitReviewAndConfirmScreen() throws Exception {
        clickElementByXPath(sendMoneyButtonLocator);
        waitForElementToPresentAndDisplayed(allDoneButtonXpath, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyReviewScreen() throws Exception {
        Assert.assertEquals(getElementTextByXPath(headingLocator).trim(), LocaleMobile.SendMoney.sendMoney, "Review Screen Heading title does NOT match");

        List<WebElement> reviewLabelElements = findElementsBy(By.xpath(reviewFormLabelClassLocator));
        Assert.assertEquals(reviewLabelElements.get(0).getText().trim(), LocaleMobile.SendMoney.sendingToLabel, "Contact label does NOT match");
        Assert.assertEquals(reviewLabelElements.get(1).getText().trim(), LocaleMobile.SendMoney.fromYourAccount, "Account label does NOT match");
        if (!moneyTransfer.isAutoDeposit()) {
            Assert.assertEquals(reviewLabelElements.get(2).getText().trim(), LocaleMobile.SendMoney.securityQuestionLabel, "Security Question label does NOT match");
        }
        Assert.assertTrue(findElementByText(LocaleMobile.SendMoney.yourEmail).isEnabled(), "Sender email address label does NOT match");
        ;
        Assert.assertEquals(getElementTextByXPath(youShouldKnowLocator).trim(), LocaleMobile.SendMoney.youShouldKnowText, "Info about Cancel transfer NOT match");
    }

    @Override
    public void verifySendMoneyReviewScreenValues() throws Exception {
        Assert.assertEquals(getElementTextByXPath(amountLocator).trim(), moneyTransfer.getAmount(), "Amount in Review screen does NOT match with Send money form");

        List<WebElement> reviewValueElements = findElementsBy(By.xpath(reviewFormValueClassLocator));
        Assert.assertEquals(reviewValueElements.get(0).getText().trim(), moneyTransfer.getContactName(), "Contact Name in Review screen does NOT match with Send money form");
        Assert.assertEquals(reviewValueElements.get(1).getText().trim(), moneyTransfer.getContactEmail(), "Contact Email in Review screen does NOT match with Send money form");

        String account = reviewValueElements.get(2).findElements(By.xpath(".//*")).get(1).getText().trim();
        Assert.assertEquals(account, moneyTransfer.getAccount(), "Account in Review screen does NOT match with Send money form");

        int index = 3;
        if (moneyTransfer.isAutoDeposit()) {
            index -= 1;
        }
        Assert.assertTrue(reviewValueElements.get(index).getText().contains(SendMoneyFormSteps.getSecurityQuestion()), "Contact Email in Review screen does NOT match with Send money form");
        Assert.assertTrue(reviewValueElements.get(index).getText().contains(SendMoneyFormSteps.getSecurityAnswer()), "Contact Email in Review screen does NOT match with Send money form");
        Assert.assertEquals(reviewValueElements.get(index + 1).getText().trim(), moneyTransfer.getMessage(), "Account in Review screen does NOT match with Send money form");

    }
}
