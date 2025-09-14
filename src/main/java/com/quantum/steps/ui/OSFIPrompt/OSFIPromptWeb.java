package com.quantum.steps.ui.OSFIPrompt;

import com.github.javafaker.Bool;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.api.bos.profileReview.BOS_ConfirmProfileInfo;
import com.quantum.steps.api.bos.profileReview.BOS_GetProfileInfo;
import com.quantum.steps.api.bos.signIn.BOS_Authentication;
import com.quantum.steps.ui.login.LoginWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class OSFIPromptWeb extends OSFIPromptBase {

    private static final By osfiProfilePromptXpath = By.xpath("//fdc-card//div[starts-with(@class,'fdc-row flow-wrap')]");
    private static final By osfiConfirmBtn =By.xpath("//app-profile-review//fdc-button[@id='osfi-profile-confirmationprimary-button']//button");
    private static final By osfiAddressPromptXpath = By.xpath("//fdc-modal[@id='osfiAddressConfirmationLanding.id']");
    private static final By nonMatchingStatements = By.xpath("//app-non-matching-statement-verification//div[contains(@class,'inline-takeover')]");
    private static final By osfiProfilePromptAPIFailXpath = By.xpath("//app-internal-error");
    private static final By osfiAddressPromptAPIFailXpath = By.xpath("//fdc-in-page-error");
    private static ThreadLocal<Boolean> OSFIPromptVisible = ThreadLocal.withInitial(() -> false);

    /**
     *Dismiss OSFI 1.4 or 5.2 prompt
     * @throws Exception
     */
    @Override
    public void dismissOSFIPromptData() throws Exception {
        try {
            //Checking if OSFI 1.4 prompt needs to be cleared
            if (isOSFIProfileModalDisplayed() && !loginScreen.isIgnorePromptConfirm()) {
                Logger.logComment("Clearing OSFI 1.4 Prompt");
                if (isElementExistsOnScreenBy(osfiConfirmBtn)) {
                    Logger.logStep("Clicking on Confirm button");
                    osfiPrompt.clickOnConfirmOfOSFIPrompt();
                } else {
                    // If OSFI prompt is present with only Edit button, clearing the prompt using the Confirm API
                    Logger.logComment("Clearing promt via Confirm API");
                    try{
                        if(AutomationData.RE_TRY_1 == 1) {
                            loginScreen.signOut();
                            BOS_Authentication.bosVerifyCredentialsAndAuthenticate();
                            BOS_ConfirmProfileInfo.bosGetConfirmProfileInfo();
                            loginScreen.loginCustomerWithCardFromDataSheet();
                        }else{
                            Assert.fail("Login failed as we are unable to confirm the OSFI prompt via API");
                        }
                    }
                    catch (Exception ex)
                    {
                        throw ex;
                    }
                }
            }
            // checking if 1.4 Full Error Page
            else if (isOSFIProfileErrorPageDisplayed() && !loginScreen.isIgnorePromptConfirm()) {
                Logger.logComment("GetProfile API failed and 1.4 full page error is displayed");
                osfiPrompt.clickOnGoToAccountsPageOnProfilePromptFullError();
            }
            // checking if 5.2 prompt needs to be cleared
            else if (isOSFIAddressModalDisplayed() && !loginScreen.isIgnorePromptConfirm()) {
                Logger.logComment("Clearing OSFI 5.2 Prompt");
                osfiPrompt.clickOnNoItsNotBtnOnAddressPrompt();
                osfiPrompt.clickOnRemindMeLaterIncorrectAddressOnAddressPrompt();
            }
            // checking if 5.2 Full Error Page
            else if (isOSFIAddressErrorPageDisplayed() && !loginScreen.isIgnorePromptConfirm()) {
                Logger.logComment("GetProfile API failed and 5.2 error page is displayed");
                osfiPrompt.clickOnGoToAccountsPageOnAddressPromptError();
            }
            else{
                Logger.logComment("We probably did not get OSFI prompt. No action performed on OSFI prompt.");
            }
        }
        catch(Exception e){
            Logger.logComment("Prompt not cleared");
        }
    }

    /**
     * Check if OSFI prompts displayed upon login
     * @return
     * @throws Exception
     */
    @Override
    public boolean isOSFIPromptExist() throws Exception {
        if(isElementExistsOnScreenBy(osfiProfilePromptXpath) || isElementExistsOnScreenBy(osfiAddressPromptXpath) || isElementExistsOnScreenBy(osfiProfilePromptAPIFailXpath) || isElementExistsOnScreenBy(osfiAddressPromptAPIFailXpath)){
            Logger.logComment("Card has OSFI prompt");
            setOSFIPromptVisible(true);
        }
        return getOSFIPromptVisible();
    }

    public boolean isOSFIProfileModalDisplayed() throws Exception {
        Logger.logComment("Verifying OSFI 1.4 prompt is displayed");
        return isElementExistsOnScreenBy(osfiProfilePromptXpath) ;
    }

    public boolean isOSFIAddressModalDisplayed() throws Exception {
        Logger.logComment("Verifying OSFI 5.2 prompt is displayed");
        return  isElementExistsOnScreenBy(osfiAddressPromptXpath) ;
    }

    public boolean isOSFIProfileErrorPageDisplayed() throws Exception{
        Logger.logComment("Verifying OSFI 1.4 prompt error screen is displayed");
        return isElementExistsOnScreenBy(osfiProfilePromptAPIFailXpath) ;
    }

    public boolean isOSFIAddressErrorPageDisplayed() throws Exception{
        Logger.logComment("Verifying OSFI 5.2 prompt error screen is displayed");
        return isElementExistsOnScreenBy(osfiAddressPromptAPIFailXpath) ;
    }

    protected static void setOSFIPromptVisible(boolean Value) throws Exception{
        Logger.logComment(String.format("Prompt Outcome set to: %s", Value));
        OSFIPromptVisible.set(Value);
    }

    public static boolean getOSFIPromptVisible() throws Exception {
        return OSFIPromptVisible.get();
    }
}
