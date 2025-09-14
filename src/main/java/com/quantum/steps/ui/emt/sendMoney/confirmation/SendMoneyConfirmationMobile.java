/**
 * Send Money Confirmation mobile methods to be defined in here. Created by Roland Castelino - 16th March 2020
 */
package com.quantum.steps.ui.emt.sendMoney.confirmation;

import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;

public class SendMoneyConfirmationMobile extends SendMoneyConfirmationBase {
    private static final By takeOverXpath = By.xpath("//app-send-money-step3//app-inline-takeover");
    private static final Takeover takeover = new Takeover(takeOverXpath, 3);
    private static final By primaryButtonXpath = By.xpath("(//*[contains(@id,'send-emt-step3-takeover-primary-button')]//button)[2]");
    @Override
    public void selectAllDone() throws Exception {
        takeover.clickOnPrimaryButton(primaryButtonXpath);
    }

}
