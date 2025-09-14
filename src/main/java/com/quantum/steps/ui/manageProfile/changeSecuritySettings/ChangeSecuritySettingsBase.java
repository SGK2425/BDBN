package com.quantum.steps.ui.manageProfile.changeSecuritySettings;

import com.quantum.interfaces.ChangeSecuritySettingsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Random;

public abstract class ChangeSecuritySettingsBase extends PageObject_Base implements ChangeSecuritySettingsInterface {
    private static By changeSecurityQuestionsPageHeader = By.xpath(String.format("//h2[text()=\"%s\"]", LocaleWeb.ChangeSecuritySettings.changeSecurityQuestionsPageHeader));
    private static By changeSecurityQuestionsBtn = By.xpath("//fdc-link[@id='rcq-open-modal']/a");
    private static By continueButton = By.xpath(String.format("//div[@class = 'hide-browser-button-layout']//span[text() = '%s']", LocaleWeb.ChangeSecuritySettings.continueBtn));
    private static By changeSecurity = By.xpath(String.format("//div[@class = 'hide-browser-button-layout']//span[text() = '%s']", LocaleWeb.ChangeSecuritySettings.changeSecurity));
    private static String quesDrpDwn1ID = "rcq-dd1";
    private static String quesDrpDwn2ID = "rcq-dd2";
    private static String quesDrpDwn3ID = "rcq-dd3";
    private static By answer1 = By.cssSelector("[formControlName='answer1'] input");
    private static By answer2 = By.cssSelector("[formControlName='answer2'] input");
    private static By answer3 = By.cssSelector("[formControlName='answer3'] input");
    private static By securitySettingsConfirmationPage = By.xpath("//p[contains(@class,'step3-success')]");
    private static By maskedSecurityAnswers = By.xpath("//p[contains(text(),'• • • • • ') and @class='body-2']");
    private static By reviewSettingsPageTitle = By.id("step-name");
    private static By continueBtn = By.cssSelector("#takeover-primary-button button");

    @Override
    public void clickChangeSecurityQuestions() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changeSecurityQuestionsBtn, AutomationData.WAIT_TIME_20S);
        findElementBy(changeSecurityQuestionsBtn).click();
    }

    @Override
    public void selectDuplicateQuestions() throws Exception {
        String quesId = String.valueOf(new Random().nextInt(50 - 40) + 40);
        waitForAnElementPresenceToBeLocatedBy(By.id(quesDrpDwn1ID), AutomationData.WAIT_TIME_10S);
        findElementAndClickByID(quesDrpDwn1ID);
        findElementAndClickByXpath("//fdc-dropdown[@id='" + quesDrpDwn1ID + "']//option[@value='Q1." + quesId + "']");
        waitForAnElementPresenceToBeLocatedBy(By.id(quesDrpDwn2ID), AutomationData.WAIT_TIME_10S);
        findElementAndClickByID(quesDrpDwn2ID);
        findElementAndClickByXpath("//fdc-dropdown[@id='" + quesDrpDwn2ID + "']//option[@value='Q1." + quesId + "']");
    }

    @Override
    public void answerAllSecurityQuestions() throws Exception {
        Logger.logAction("Set MFA Questions");
        answerSecurityQuestion(1);
        answerSecurityQuestion(2);
        answerSecurityQuestion(3);
    }

    @Override
    public void answerSecurityQuestion(int quesNum) throws Exception {
        Logger.logAction("Answering MFA Questions " + quesNum);
        String quesId = String.valueOf(new Random().nextInt(10) + 2);
        if (quesNum < 4 && quesNum > 0) {
            findElementAndClickByID("rcq-dd" + String.valueOf(quesNum));
            findElementAndClickByXpath("//fdc-dropdown[@id='rcq-dd" + String.valueOf(quesNum) + "']//option[" + quesId + "]");
            findElementBy(By.cssSelector("[formControlName='answer" + String.valueOf(quesNum) + "'] input")).clear();
            findElementBy(By.cssSelector("[formControlName='answer" + String.valueOf(quesNum) + "'] input")).sendKeys(AutomationData.SECURITY_ANSWER);
        } else {
            throw new Exception("Please select 1-3 to answer question");
        }
    }

    @Override
    public void clickExitButton() throws Exception {
        scrollToElement(findElementBy(By.xpath("//div[@class='takeover-buttons-end']//button[contains(@class,'tertiary')]")));
        findElementBy(By.xpath("//div[@class='takeover-buttons-end']//button[contains(@class,'tertiary')]")).click();
    }

    @Override
    public void clickEditButton() throws Exception {
        scrollToElement(findElementBy(By.xpath("//div[@class='takeover-buttons-start']//button[contains(@class,'tertiary')]")));
        findElementBy(By.xpath("//div[@class='takeover-buttons-start']//button[contains(@class,'tertiary')]")).click();
    }

    @Override
    public void clickPrimaryButton() throws Exception {
        scrollToElement(findElementBy(By.xpath("//fdc-button[@id='takeover-primary-button']//button[contains(@class,'primary')]")));
        findElementBy(By.xpath("//fdc-button[@id='takeover-primary-button']//button[contains(@class,'primary')]")).click();
    }

    @Override
    public void verifyChangeSecurityQuestionsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(changeSecurityQuestionsPageHeader, AutomationData.WAIT_TIME_20S);
        String headerTxt = findElementBy(changeSecurityQuestionsPageHeader).getText();
//        common.verifyPageTitle(LocaleWeb.ChangeSecuritySettings.changeSecurityQuestionsPageTitle);
        Assert.assertEquals(headerTxt, LocaleWeb.ChangeSecuritySettings.changeSecurityQuestionsPageHeader);
    }

    @Override
    public void verifyUnChangedSecurityQuestions(int quesCount) throws Exception {
        Assert.assertEquals(findElementsBy(By.xpath("//p[contains(text(),'• • • • • ') and @class='fdc-subtitle1 bold']")).size(), quesCount);
    }

    @Override
    public void verifySecurityQuestionsConfirmationPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(securitySettingsConfirmationPage, AutomationData.WAIT_TIME_20S);
        String confTxt = findElementBy(securitySettingsConfirmationPage).getText();
//        common.verifyPageTitle(LocaleWeb.ChangeSecuritySettings.securitySettingsConfirmationPageTitle);
        Assert.assertEquals(confTxt, LocaleWeb.ChangeSecuritySettings.securitySettingsConfirmationTxt);
    }

    @Override
    public void verifyReviewSecurityQuestionsTitle() throws Exception {
        String titleTxt = findElementBy(reviewSettingsPageTitle).getText();
        Logger.logComment("Review Security Questions Title -> " + titleTxt);
//        common.verifyPageTitle(LocaleWeb.ChangeSecuritySettings.reviewSecurityPageTitle);
        Assert.assertEquals(titleTxt, LocaleWeb.ChangeSecuritySettings.reviewSecurityTitle);
    }

    @Override
    public void clickContinueButton() throws Exception {
        WebElement continueB = findElementBy(continueBtn);
        scrollToElement(continueB);
        continueB.click();
    }

    @Override
    public void clickOnContinueButton() throws Exception {
        findElementBy(continueButton).click();
    }
    @Override
    public void clickOnChangeSecurityQuestion() throws Exception {
        findElementBy(changeSecurity).click();
    }
}
