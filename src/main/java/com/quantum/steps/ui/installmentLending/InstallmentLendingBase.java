/**
 * Installment Lending Tab & Active + Past plans tab methods to be defined in here. Created by Samson Thiagarajan - 7 Apr 2022
 */
package com.quantum.steps.ui.installmentLending;

import com.quantum.interfaces.InstallmentLendingTabInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertEquals;

public abstract class InstallmentLendingBase extends PageObject_Base implements InstallmentLendingTabInterface {

    private static String installmentTabXpath = String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.installmentPlansLabel);
    private static String activePlansTabTitleTxt = String.format("//*[contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.activePlansTabTitleTxt);
    private static String activePlansNameColumnTxt = String.format("//*[@id='tab-0-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.activePlansNameColumnTxt);
    private static String activePlansPurchaseAmountColumnTxt = String.format("//*[@id='tab-0-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.activePlansPurchaseAmountColumnTxt);
    private static String activePlansMonthlyPaymentColumnTxt = String.format("//*[@id='tab-0-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.activePlansMonthlyPaymentColumnTxt);
    private static String activePlansPaymentsLeftColumnTxt = String.format("//*[@id='tab-0-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.activePlansPaymentsLeftColumnTxt);
    private static String pastPlansTabTitleTxt = String.format("//*[contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.pastPlansTabTitleTxt);
    private static String pastPlansNameColumnTxt = String.format("//*[@id='tab-1-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.pastPlansNameColumnTxt);
    private static String pastPlansDateEndedColumnTxt = String.format("//*[@id='tab-1-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.pastPlansDateEndedColumnTxt);
    private static String pastPlansTotalPaidColumnTxt = String.format("//*[@id='tab-1-panel']//table[@id='fdc-table']//span[@class='heading' and contains(text(),'%s')]", LocaleWeb.InstallmentLendingTabPage.pastPlansTotalPaidColumnTxt);
    private static By createAPlanCTAID = By.id("add-payee-button");
    private static By tabInstallmentLendingBy = By.id("installment-plans-tab-list-item");
    private static String installmentLendingTabXpath = String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.installmentPlansLabel);
    private static By installmentTabName = By.xpath(String.format("installment-plans-tab-list-item"));

    @Override
    public void clickInstallmentLendingTab() throws Exception {
        Logger.logStep("User Clicks on Instalment Lending Tab");
        waitForElementToLoadBy(tabInstallmentLendingBy, false, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(tabInstallmentLendingBy);
        waitForElementToLoadBy(tabInstallmentLendingBy, false, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void waitForInstallmentLendingTab() throws Exception {
        Logger.logStep("Wait For Instalment Lending Tab to Load");
        waitForElementToPresentAndDisplayed(By.xpath(installmentTabXpath), AutomationData.WAIT_TIME_60S);
    }


    @Override
    public void verifyInstallmentLendingTabTitle() throws Exception {
        validateLabelText(tabInstallmentLendingBy, LocaleWeb.AccountDetails.installmentPlansLabel);
    }

    @Override
    public void waitForActivePlansTab() throws Exception {
        Logger.logStep("Wait For Active Plans Tab to Load");
        waitForElementToPresentAndDisplayed(By.xpath(activePlansTabTitleTxt), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickActivePlansTab() throws Exception {
        Logger.logStep("User Clicks on Active Plans Tab");
        waitForElementToLoadBy(By.xpath(activePlansTabTitleTxt), false, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(By.xpath(activePlansTabTitleTxt));
    }

    @Override
    public void verifyActivePlansTabTitle() throws Exception {
        validateLabelText(By.xpath(activePlansTabTitleTxt ), LocaleWeb.InstallmentLendingTabPage.activePlansTabTitleTxt);
    }

    @Override
    public void verifyActivePlansTabNameColumnText() throws Exception {
        validateLabelText(By.xpath(activePlansNameColumnTxt), LocaleWeb.InstallmentLendingTabPage.activePlansNameColumnTxt);
    }

    @Override
    public void verifyActivePlansTabPurchaseAmountColumnText() throws Exception {
        validateLabelText(By.xpath(activePlansPurchaseAmountColumnTxt), LocaleWeb.InstallmentLendingTabPage.activePlansPurchaseAmountColumnTxt);
    }

    @Override
    public void verifyActivePlansTabMonthlyPaymentColumnText() throws Exception {
        validateLabelText(By.xpath(activePlansMonthlyPaymentColumnTxt), LocaleWeb.InstallmentLendingTabPage.activePlansMonthlyPaymentColumnTxt);
    }

    @Override
    public void verifyActivePlansTabPaymentsLeftColumnText() throws Exception {
        validateLabelText(By.xpath(activePlansPaymentsLeftColumnTxt), LocaleWeb.InstallmentLendingTabPage.activePlansPaymentsLeftColumnTxt);
    }

    @Override
    public void waitForPastPlansTabToLoad() throws Exception {
        Logger.logStep("Wait For Past Plans Tab to Load");
        waitForElementToPresentAndDisplayed(By.xpath(pastPlansTabTitleTxt), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickPastPlansTab() throws Exception {
        Logger.logStep("User Clicks on Past Plans Tab");
        waitForElementToLoadBy(By.xpath(pastPlansTabTitleTxt), false, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(By.xpath(pastPlansTabTitleTxt));
    }

    @Override
    public void verifyPastPlansTabTitle() throws Exception {
        validateLabelText(By.xpath(pastPlansTabTitleTxt), LocaleWeb.InstallmentLendingTabPage.pastPlansTabTitleTxt);
    }

    @Override
    public void verifyPastPlansTabNameColumnText() throws Exception {
        validateLabelText(By.xpath(pastPlansNameColumnTxt), LocaleWeb.InstallmentLendingTabPage.pastPlansNameColumnTxt);
    }

    @Override
    public void verifyPastPlansTabDateEndedColumnText() throws Exception {
        validateLabelText(By.xpath(pastPlansDateEndedColumnTxt), LocaleWeb.InstallmentLendingTabPage.pastPlansDateEndedColumnTxt);
    }

    @Override
    public void verifyPastPlansTabTotalPaidColumnText() throws Exception {
        validateLabelText(By.xpath(pastPlansTotalPaidColumnTxt), LocaleWeb.InstallmentLendingTabPage.pastPlansTotalPaidColumnTxt);
    }

    @Override
    public void verifyCreateAPlanCTAText() throws Exception {
        validateLabelText(createAPlanCTAID, LocaleWeb.InstallmentLendingTabPage.createAPlanCTATxt);
    }


    private void validateLabelText (By labelId, String expectedText) throws Exception {
        WebElement label = findElementBy(labelId);
        scrollToElement(label);
        String actualText = replaceNBSP(label.getText());
        assertEquals(actualText, expectedText.trim(), String.format("Actual Text '%s' does not contain expected Text '%s'", actualText, expectedText));
        }
}
