package com.quantum.steps.ui.login.enrollment;

import com.quantum.interfaces.MFAEnrollmentInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.junit.Assert;
import org.openqa.selenium.By;

public abstract class MFAEnrollmentBase extends PageObject_Base implements MFAEnrollmentInterface {
    private Takeover takeover = new Takeover(By.xpath("//app-mfa-enrollment-steps"), 3);
    private static String mfaIntroPage = String.format("//h1[text()=\"%s\"]", LocaleWeb.MFAEnrollment.introPageHeader);
    private static String getStartedButtonID = "me-get-started";
    private static String mfaQuestionsPageID = "stepper-title";
    private static String steptitleID = "step-name";
    private static String continueButtonID = "mes-step1-submit";
    private static String questionNotSetError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.MFAEnrollment.questionNotSetErrorMsg);
    private static String answerNotSetError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.MFAEnrollment.blankAnswerErrorMsg);
    private static String duplicateQuestionsError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.MFAEnrollment.duplicateQuestionsErrorMsg);
    private static String specialCharError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.MFAEnrollment.specialCharErrorMsg);
    private static String charLengthError = String.format("//span[contains(text(),\"%s\")]", LocaleWeb.MFAEnrollment.charLengthErrorMsg);
    private static String quesDrpDwn1 = "//fdc-dropdown[@id='mes-dd1']/descendant::select";
    private static String quesDrpDwn2 = "//fdc-dropdown[@id='mes-dd2']/descendant::select";
    private static String quesDrpDwn3 = "//fdc-dropdown[@id='mes-dd3']/descendant::select";
    private static String answer1 = "[formControlName='answer1'] input";
    private static String answer2 = "[formControlName='answer2'] input";
    private static String answer3 = "[formControlName='answer3'] input";
    private static String trustCheckbox = "//input[@id='mes-trust-device']";
    private static String trustThisDevice_Yes = String.format("//p[contains(@class,'body1') and text()='%s']", LocaleWeb.MFAEnrollment.yes);
    private static String trustThisDevice_No = String.format("//p[contains(@class,'body1') and text()='%s']", LocaleWeb.MFAEnrollment.no);
    private static String editButtonID = "mes-step2-return";
    private static String confirmButtonID = "mes-step2-submit";
    private static String continueToOnlineBankingButtonID = "mes-step3-submit";
    private static String mfaConfirmationPage = "//p[contains(@class,'fdc-title1')]";
    private static String mfaIntroContent = "//div[contains(@class,'card-content')]//p[contains(@class,'body-2')]";
    private static String bindContinueBtn = "//button[contains(@class,'primary center')]";

    @Override
    public void verifyMFAIntroPage() throws Exception {
        Logger.logAction(String.format("Verify MFA Intro Page Header %s", LocaleWeb.MFAEnrollment.introPageHeader));
        waitForAnElementPresenceToBeLocatedBy(By.xpath(mfaIntroPage), AutomationData.WAIT_TIME_60S);
        Assert.assertTrue("MFA Intro Header verification failed",
                findElementBy(By.xpath(mfaIntroPage)).getText().equals(LocaleWeb.MFAEnrollment.introPageHeader));
    }

    @Override
    public void clickGetStarted() throws Exception {
        findElementAndClickByID(getStartedButtonID);
    }

    @Override
    public void verifyMFAQuestionsPage() throws Exception {
        Logger.logAction(String.format("Verify MFA Question Page Header %s", LocaleWeb.MFAEnrollment.questionsPageHeader));
        waitForAnElementPresenceToBeLocatedBy(By.id(mfaQuestionsPageID), AutomationData.WAIT_TIME_60S);
        Assert.assertTrue("MFA Questions Header is not displayed "+LocaleWeb.MFAEnrollment.questionsPageHeader,
                findElementBy(By.id(mfaQuestionsPageID)).getText().equals(LocaleWeb.MFAEnrollment.questionsPageHeader));
        Assert.assertTrue("MFA Questions Header is not displayed "+LocaleWeb.MFAEnrollment.questionsPageHeader,
                findElementBy(By.id(steptitleID)).getText().equals(LocaleWeb.MFAEnrollment.step2title));
//        common.verifyPageTitle(LocaleWeb.MFAEnrollment.step2PageTitle);
    }

    @Override
    public void clickContinue() throws Exception {
        findElementByID(continueButtonID).click();
    }

    @Override
    public void verifyErrorMsgQuestionNotSet() throws Exception {
        Logger.logAction(String.format("Verify Error Message When Question Not Set %s", LocaleWeb.MFAEnrollment.questionNotSetErrorMsg));
        int messagesSize = findElementsBy(By.xpath(questionNotSetError)).size();
        Assert.assertTrue("Error messages size " + messagesSize, messagesSize == 3);
    }

    @Override
    public void verifyErrorMsgAnswerNotSet() throws Exception {
        Logger.logAction(String.format("Verify Error Message When Answer Not Set %s", LocaleWeb.MFAEnrollment.blankAnswerErrorMsg));
        int messagesSize = findElementsBy(By.xpath(answerNotSetError)).size();
        Assert.assertTrue("Error messages size " + messagesSize, messagesSize == 3);
    }

    @Override
    public void selectDuplicateQuestions() throws Exception {
        findElementBy(By.xpath(quesDrpDwn1)).click();
        waitForAnElementPresenceToBeLocatedBy(By.xpath(quesDrpDwn1+"//option[@value='Q1.25']"), AutomationData.WAIT_TIME_60S);
        findElementAndClickByXpath(quesDrpDwn1+"//option[@value='Q1.25']");
        waitForAnElementPresenceToBeLocatedBy(By.xpath(quesDrpDwn2+"//option[@value='Q1.25']"), AutomationData.WAIT_TIME_60S);
        findElementAndClickByXpath(quesDrpDwn2+"//option[@value='Q1.25']");
    }

    @Override
    public void verifyErrorMsgDuplicateQuestion() throws Exception {
        Logger.logAction(String.format("Verify Error Message When Duplicate Question Are Set %s", LocaleWeb.MFAEnrollment.duplicateQuestionsErrorMsg));
        waitForAnElementPresenceToBeLocatedBy(By.xpath(duplicateQuestionsError), 10);
        int messagesSize = findElementsBy(By.xpath(duplicateQuestionsError)).size();
        Assert.assertTrue("Error messages size " + messagesSize, messagesSize == 2);
    }

    @Override
    public void enterSpecialCharInAnswerFieldX(char ch, int field) throws Exception {
        findElementBy(By.cssSelector("[formControlName='answer"+String.valueOf(field)+"'] input")).sendKeys(String.valueOf(ch));
    }

    @Override
    public void verifyErrorMsgSpecialChar() throws Exception {
        Logger.logAction(String.format("Verify Error Message When Special char is entered %s", LocaleWeb.MFAEnrollment.specialCharErrorMsg));
        Assert.assertTrue(String.format("%s Error message is not displayed", LocaleWeb.MFAEnrollment.specialCharErrorMsg),
                findElementBy(By.xpath(specialCharError)).isDisplayed());
    }

    @Override
    public void enterOneCharInAnswerFieldX(char ch, int field) throws Exception {
        findElementBy(By.cssSelector("[formControlName='answer"+String.valueOf(field)+"'] input")).sendKeys(String.valueOf(ch));
    }

    @Override
    public void verifyErrorMsgOneChar() throws Exception {
        Logger.logAction(String.format("Verify Error Message When one char is entered %s", LocaleWeb.MFAEnrollment.charLengthErrorMsg));
        Assert.assertTrue(String.format("%s Error message is not displayed", LocaleWeb.MFAEnrollment.charLengthErrorMsg),
                findElementBy(By.xpath(charLengthError)).isDisplayed());
    }

    @Override
    public void selectQuestionsAnswers() throws Exception {
        Logger.logAction("Set MFA Questions");
        findElementBy(By.xpath(quesDrpDwn1)).click();
        waitForAnElementPresenceToBeLocatedBy(By.xpath(quesDrpDwn1+"//option[@value='Q1.25']"), AutomationData.WAIT_TIME_60S);
        findElementAndClickByXpath(quesDrpDwn1+"//option[@value='Q1.25']");
        findElementBy(By.cssSelector(answer1)).sendKeys(AutomationData.SECURITY_ANSWER);
        findElementBy(By.xpath(quesDrpDwn2)).click();
        waitForAnElementPresenceToBeLocatedBy(By.xpath(quesDrpDwn2+"//option[@value='Q1.48']"), AutomationData.WAIT_TIME_60S);
        findElementAndClickByXpath(quesDrpDwn2+"//option[@value='Q1.48']");
        findElementBy(By.cssSelector(answer2)).sendKeys(AutomationData.SECURITY_ANSWER);
        findElementBy(By.xpath(quesDrpDwn3)).click();
        waitForAnElementPresenceToBeLocatedBy(By.xpath(quesDrpDwn3+"//option[@value='Q1.30']"), AutomationData.WAIT_TIME_60S);
        findElementAndClickByXpath(quesDrpDwn3+"//option[@value='Q1.30']");
        findElementBy(By.cssSelector(answer3)).sendKeys(AutomationData.SECURITY_ANSWER);
    }

    @Override
    public void trustTheDevice(Boolean trust) throws Exception {
        String checkbox_status = findElementBy(By.xpath(trustCheckbox)).getAttribute("aria-checked");
        Logger.logComment(String.format("Checkbox status -> %s", checkbox_status));
        if (!trust && checkbox_status.equals("true")) {
            findElementBy(By.xpath(trustCheckbox)).click();
        } else if (trust && checkbox_status.equals("false")) {
            findElementBy(By.xpath(trustCheckbox)).click();
        } else {
            Logger.logAction(String.format("Trust the device selected : %s", String.valueOf(trust)));
        }
    }

    @Override
    public void verifyMFAReviewPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(By.id(steptitleID), AutomationData.WAIT_TIME_60S);
//        common.verifyPageTitle(LocaleWeb.MFAEnrollment.step3PageTitle);
        takeover.getElementByInnerText(LocaleWeb.MFAEnrollment.step3title, false);
    }

    @Override
    public void verifyTrustTheDevice(Boolean trust) throws Exception {
        if (trust)
            Assert.assertTrue("Device is not trusted", findElementByXpath(trustThisDevice_Yes).getText().equals(LocaleWeb.MFAEnrollment.yes));
        else
            Assert.assertTrue("Device is trusted", findElementByXpath(trustThisDevice_No).getText().equals(LocaleWeb.MFAEnrollment.no));
    }

    @Override
    public void clickEdit() throws Exception {
        findElementByID(editButtonID).click();
    }

    @Override
    public void clickConfirm() throws Exception {
        findElementByID(confirmButtonID).click();
    }

    @Override
    public void verifyMFAConfirmationPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(By.xpath(mfaConfirmationPage), AutomationData.WAIT_TIME_60S);
//        common.verifyPageTitle(LocaleWeb.MFAEnrollment.confirmationPageTitle);
        takeover.getElementByInnerText(LocaleWeb.MFAEnrollment.confirmationPage, false);
    }

    @Override
    public void clickContinueToOnlineBanking() throws Exception {
        findElementByID(continueToOnlineBankingButtonID).click();
    }

    @Override
    public void enterTextInAnswerFieldX(String answer, int field) throws Exception {
        findElementBy(By.cssSelector("[formControlName='answer"+String.valueOf(field)+"'] input")).sendKeys(answer);
    }

    @Override
    public void verifyThirtyCharsAreAllowed(int field) throws Exception {
        int size = findElementBy(By.cssSelector("[formControlName='answer"+String.valueOf(field)+"'] input")).getAttribute("value").length();
        Assert.assertEquals(size, 30);
    }

    @Override
    public void clickContinueButtonOnBinding() throws Exception {
        if(isElementExistsByXpath(bindContinueBtn, AutomationData.WAIT_TIME_30S))
            findElementAndClickByXpath(bindContinueBtn);
        else
            Logger.logComment("Device is not bound");
    }
}
