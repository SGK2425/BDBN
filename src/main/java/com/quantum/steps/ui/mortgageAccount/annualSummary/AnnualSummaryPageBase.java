package com.quantum.steps.ui.mortgageAccount.annualSummary;

import com.quantum.interfaces.AnnualSummaryPageInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.assertTrue;

public abstract class AnnualSummaryPageBase extends PageObject_Base implements AnnualSummaryPageInterface {

    private static By annualSummaryValuesBy = By.xpath(String.format("//*[starts-with(@class,'fdc-col-4')]"));
    private static By annualSummaryFirstYearBy = By.xpath(String.format("//app-annual-mortgage//*[contains(text(),\"%s\")]",LocaleWeb.annualSummaryTab.firstYearMortgageSummaryText));
    private static By prePaymentLinkNavLoc = By.xpath(String.format("//*[contains(text(),\"%s\")]/ancestor::a",LocaleWeb.annualSummaryTab.prePaymentLinkText));
    private static By printButtonLoc = By.xpath("//fdc-link[contains(@class,'print-button')]");

    @Override
    public void verifyTextByExpectedText(String expectedText) throws Exception {
        Logger.logAction(String.format("Verify Text by contain text '%s' link", expectedText));
        By locator = By.xpath(String.format("//*[contains(text(),\"%s\")]",expectedText));
        WebElement actualText = findDisplayedElementFromElementsByAndTime(locator, AutomationData.WAIT_TIME_10S);
        scrollToElement(actualText);
        Assert.assertTrue(replaceNBSP(actualText.getText().toLowerCase().replaceAll("\n","")).contains(expectedText.toLowerCase()), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", actualText.getText(), expectedText));
    }

    @Override
    public void verifyAnnualSummaryPage() throws Exception {
        if (isElementExistsOnScreenBy(annualSummaryFirstYearBy,AutomationData.WAIT_TIME_10S)) {
            Logger.logComment("Verify Annual summary during first year of your mortgage");
            String firstYearMrt = findElementBy(annualSummaryFirstYearBy).getText();
            verifyContentContainsExpectedTextWithSpacesRemoved(firstYearMrt,LocaleWeb.annualSummaryTab.firstYearMortgageSummaryText);
        }
        else{
            List<WebElement> ls = new ArrayList<>();
            ls.addAll(findDisplayedElementsFromElementsByAndTime(annualSummaryValuesBy, AutomationData.WAIT_TIME_10S));

            String currencyPattern = null;
            if (isFrench()) {
                currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})|-(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
            } else {
                currencyPattern = "^-\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}|\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
            }

            //Verify Print Button is present
            accountSummary.verifyTextByLocatorAndExpectedText(printButtonLoc, LocaleWeb.propertyTaxAccountTab.printButtonText);

            // Verify owning at Start value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(0).getAttribute("innerText")), currencyPattern), "amount pattern for owning at Start field doesn't match on Annual Summary page of Mortgage Account");

            // Verify money added  value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(1).getAttribute("innerText")), currencyPattern), "amount pattern for money added field doesn't match on Annual Summary page of Mortgage Account");

            // Verify total interest paid value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(2).getAttribute("innerText")), currencyPattern), "amount pattern for total interest paid field doesn't match on Annual Summary page of Mortgage Account");

            // Verify principal prepayments value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(3).getAttribute("innerText")), currencyPattern), "amount pattern for principal prepayments field doesn't match on Annual Summary page of Mortgage Account");

            // Verify total principal and interest paid value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(4).getAttribute("innerText")), currencyPattern), "amount pattern for principal and interest paid field doesn't match on Annual Summary page of Mortgage Account");

            // Verify other charges value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(5).getAttribute("innerText")), currencyPattern), "amount pattern for other charges field doesn't match on Annual Summary page of Mortgage Account");

            // Verify owning at End value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(6).getAttribute("innerText")), currencyPattern), "amount pattern for owning at End field doesn't match on Annual Summary page of Mortgage Account");

            // Verify annual summary title
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.annualSummaryTitle);
            // Verify owning at Start label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.owningAtTheStartLabel);
            // Verify money added label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.moneyAddedLabel);
            // Verify total interest paid label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.totalInterestPaidLabel);
            // Verify principal prepayments label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.principalPaymentsLabel);
            // Verify total principal and interest paid label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.totalPrincipalAndInterestLabel);
            // Verify other charges label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.otherChargesLabel);
            // Verify owning at End label
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.owningAtTheEndLabel);
            // Verify reference info text
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.referenceInfoText);
            // Verify learn more about text
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.learnMoreAboutText);
            // Verify prePayment link text
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.prePaymentLinkText);
            // Verify mortgage free faster text
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.mortgageFreeFasterText);
            // Verify mortgage free faster phone number
            verifyTextByExpectedText(LocaleWeb.annualSummaryTab.mortgageFreeFasterPhoneNum);

            //Verifying the link navigation on browser's new tab
            WebElement elmPrepayment = findElementBy(prePaymentLinkNavLoc);
            elmPrepayment.click();
            verifyLinkOnNewWindow(LocaleWeb.annualSummaryTab.prePaymentNavigationLink);
        }
    }
}
