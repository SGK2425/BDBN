package com.quantum.steps.ui.manageCard;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import org.openqa.selenium.By;

public class ManageCardMobile extends ManageCardBase {

    public static By takeoverExitButtonBy = By.xpath("(//fdc-button//*[contains(@id,'takeover-bottom-link-text')])[2]");
    public static By takeoverPrimaryButtonBy = By.xpath("(//fdc-button//*[contains(@id,'takeover-primary-button-text')])[2]");
    public static By takeOverStepprTitleBy = By.xpath("//*[starts-with(@class,'takeover-stepper-group')]//p");

    @Override
    public void verifyReplaceYourLostOrStolenTakeOverOnStepX(int currentStep) throws Exception {
        //Verify TakeOver Header
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.ManageCard.lstStlnTakeOverHdr));
        takeover.verifyTakeoverHeader(GlobalsWeb.takeoverHeaderBy, LocaleWeb.ManageCard.lstStlnTakeOverHdr);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                takeOverStepprTitleBy,
                new String[]{
                        LocaleWeb.ManageCard.replaceCardStepOneProgressBarTitle,
                        LocaleWeb.ManageCard.replaceCardStepTwoProgressBarTitle,
                        LocaleWeb.ManageCard.replaceCardStepThreeProgressBarTitle
                });
        //Verify Cancel Button is present
        Logger.logComment(String.format("Verifying on %s on Lost/Stolen Takeover", LocaleWeb.TakeoverThreeSteps.cancelButtonText));
        takeover.verifyExitButtonOnStepX(currentStep,takeoverExitButtonBy, LocaleWeb.TakeoverThreeSteps.cancelButtonText);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                takeoverPrimaryButtonBy,
                LocaleWeb.ManageCard.primaryButtonText,
                LocaleWeb.ManageCard.submitButtonText,
                LocaleWeb.TakeoverThreeSteps.closeButtonText);
    }

    @Override
    public void clickOnCheckDetailsButton() throws Exception {
        Logger.logComment("Clicking on 'Primary Button' on Lost/Stolen Takeover");
        clickElementBy(takeoverPrimaryButtonBy, AutomationData.WAIT_TIME_1S);
    }

    @Override
    public void clickOnExitTakeOverButton() throws Exception {
        Logger.logComment("Clicking on 'EXIT' on Lost/Stolen Takeover");
        clickElementBy(takeoverExitButtonBy,AutomationData.WAIT_TIME_1S);

    }

}