/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.bankServices;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;
import org.testng.Assert;

public class BankServicesWeb extends BankServicesBase {
    private static By bankServicesLoc = By.xpath(String.format("//fdc-subheader-link//*[contains(text(),'%s')]", LocaleWeb.BankingServices.bankServicesText));
    private static By bankingServicesHeader = By.xpath(String.format("//app-banking-services//h1"));

    @Override
    public void clickBankServicesSubHeader() throws Exception{
        //Click on Bank Services Sub-header
        clickElement(bankServicesLoc);
    }

    @Override
    public void verifyBankingServicesPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bankingServicesHeader, AutomationData.WAIT_TIME_20S);
        Assert.assertTrue(getElementText(bankingServicesHeader).equals(LocaleWeb.BankingServices.bankServicesText),
                String.format("Expected '%s' but received '%s' for Bank services Header",LocaleWeb.BankingServices.bankServicesText, getElementText(bankingServicesHeader)));
    }

}
