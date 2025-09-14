package com.quantum.steps.ui.emt.requestMoney.reviewScreen;

import com.quantum.interfaces.RequestMoneyReviewInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public abstract class RequestMoneyReviewBase extends PageObject_Base implements RequestMoneyReviewInterface {

    private static final By takeOverXpath = By.xpath("//app-request-money-step2//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By headingLocatorXpath = By.xpath(".//*[@id='request-money-step1-takeover-title']");
    private static final By takeOverContentXpath = By.xpath(".//*[@class='modal-content']");
    private static final By recipientCardXpath = By.xpath(".//app-contact-card//div[contains(@class,'content')]");
    private static final By recipientCardLogoXpath = By.xpath(".//app-contact-card-logo//img");
    public static final String digitImageSrc = "-1.svg";
    private static final By primaryButtonXpath = By.xpath(".//*[contains(@id,'takeover-primary-button')]//button");
    private static final By editButtonXpath = By.xpath(".//*[contains(@id,'takeover-secondary-button')]//button");
    private static final By exitButtonXpath = By.xpath(".//*[contains(@id,'takeover-bottom-link')]//button");

    @Override
    public void waitForReviewScreenToLoad() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void selectSendRequestButton() throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);
        Calendar calendar = Calendar.getInstance();
        Date today = calendar.getTime();
        String expectedDate = common.getShortDateFormat(today);
        moneyRequest.setRequestEMTDate(expectedDate);
        takeover.clickOnPrimaryButton();
    }

    @Override
    public void verifyContentAndSelectSendRequestButton() throws Exception {
        throw new Exception("Not yet implemented for Web");
    }

    @Override
    public void verifyContent() throws Exception {
        String title = takeover.getElementFromModal(headingLocatorXpath).getAttribute("innerText");
        Assert.assertEquals(title.trim(), LocaleWeb.RequestMoney.requestMoney, "Review Screen Heading title does NOT match");
        String takeOverContent = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_60S);
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.RequestMoney.reviewFromLabel), String.format("'%s' Contact label does NOT match '%s'", LocaleWeb.RequestMoney.reviewFromLabel, takeOverContent));
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.RequestMoney.reviewAccountLabel), "Account label does NOT match");
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.RequestMoney.messageLabel), "Message label does NOT match");
        Assert.assertTrue(takeOverContent.contains(LocaleWeb.RequestMoney.confirmationScreenYourRequestText),
                String.format("'%s' Confirmation Screen Txt does NOT match '%s'", LocaleWeb.RequestMoney.confirmationScreenYourRequestText, takeOverContent));
        takeover.verifyPrimaryButtonOnStepX(2, primaryButtonXpath, LocaleWeb.RequestMoney.continueButton, LocaleWeb.RequestMoney.sendRequestButton, LocaleWeb.RequestMoney.allDoneLabel);
        takeover.verifyExitButtonOnStepX(2, exitButtonXpath, LocaleWeb.RequestMoney.cancelRequest);
        takeover.verifyEditButtonOnStepX(2, editButtonXpath, LocaleWeb.RequestMoney.editButton);
        common.verifyPageTitle(LocaleWeb.RequestMoney.requestMoneyStep2PageTitle);
    }

    @Override
    public void verifyRequestMoneyDetails() throws Exception {
        String takeOverContent = takeover.getModalTileOrBodyText(takeOverContentXpath, AutomationData.WAIT_TIME_60S);
        String expectedAmount = moneyRequest.getAmount().replace("$", "");
        expectedAmount = common.getCurrencyFormat(new BigDecimal(expectedAmount));
        Assert.assertTrue(takeOverContent.contains(expectedAmount),
                String.format("'%s' Amount in Review screen does NOT match with Request money form '%s'", expectedAmount, takeOverContent));
        Assert.assertTrue(takeOverContent.contains(moneyRequest.getAccount()),
                String.format("'%s'Account in Review screen does NOT match with Request money form '%s'", moneyRequest.getAccount(), takeOverContent));
        if (moneyRequest.getMessage().length() > 0) {
            Assert.assertTrue(takeOverContent.contains(moneyRequest.getMessage()),
                    String.format("'%s'Message in Review screen does NOT match with Request money form '%s'", moneyRequest.getMessage(), takeOverContent));
        }
        verifyContactCard(takeover);
    }


    @Override
    public void verifyContactCard(Takeover takeOver) throws Exception {
        WebElement recipientCard = takeOver.getElementFromModal(recipientCardXpath);
        scrollToElement(recipientCard);
        Boolean isDigitFlag;
        String imageSrcName;
        String recipientCardContent = recipientCard.getAttribute("innerText").trim();
        Logger.logComment(String.format("Verifying contact card content: '%s'", recipientCardContent));
        WebElement logo = recipientCard.findElement(recipientCardLogoXpath);
        Assert.assertTrue(logo.isDisplayed(), String.format("Recipient Logo '%s' is expected " +
                "but not displayed", recipientCardLogoXpath));
        String logoSrc = logo.getAttribute("src");
        Logger.logComment(String.format("Verifying for '%s' recipient Name", moneyRequest.getContactName()));
        Assert.assertTrue(recipientCardContent.contains(moneyRequest.getContactName()),
                String.format("'%s'Contact Name in Review screen does NOT match with Request money form '%s'", moneyRequest.getContactName(), recipientCardContent));
        Assert.assertTrue(recipientCardContent.contains(moneyRequest.getContactEmail()),
                String.format("'%s'Contact Email in Review screen does NOT match with Request money form '%s'", moneyRequest.getContactEmail(), recipientCardContent));
        isDigitFlag = Character.isDigit(moneyRequest.getContactName().charAt(0));
        if (isDigitFlag) imageSrcName = digitImageSrc;
        else imageSrcName = StringUtils.capitalize(moneyRequest.getContactName()).charAt(0) + ".svg";
        Logger.logComment(String.format("Validating Img Src: '%s'", imageSrcName));
        Assert.assertTrue(logoSrc.contains(imageSrcName), String.format("'%s' image src not as expected '%s'", logoSrc, imageSrcName));
    }

}
