package com.quantum.steps.ui.mortgageAccount.propertyTaxAccount;

import com.quantum.interfaces.PropertyTaxAccountPageInterface;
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

public abstract class PropertyTaxAccountPageBase extends PageObject_Base implements PropertyTaxAccountPageInterface {

    private static By propertyTaxAccountValuesBy = By.xpath(String.format("//app-property-tax//div[contains(@class,'no-row-gutter')]/span[2]"));
    private static By headsUpLoc = By.xpath("//*[contains(@class,'info-bar')]//div[contains(@class,'fdc-subtitle1')]");
    private static By taxesPaidLastYearLoc = By.xpath(String.format("//app-property-tax//*[contains(text(),\"%s\")]",LocaleWeb.propertyTaxAccountTab.taxesPaidLastYearLabel));
    private static By propertyTaxAnnualSummaryLoc = By.xpath(String.format("//app-property-tax//*[contains(text(),\"%s\")]",LocaleWeb.propertyTaxAccountTab.propertyTaxAnnualSummaryTitle));
    private static By printButtonLoc = By.xpath("//fdc-print-button");

    @Override
    public void verifyPropertyTaxAccountPage() throws Exception {
        Logger.logAction("Verifying the property tax account details");

        if(isElementExistsOnScreenBy(taxesPaidLastYearLoc, AutomationData.WAIT_TIME_60S)) {
            Logger.logComment("Verifying the Property Tax Details including Annual Tax Details");
            List<WebElement> ls = new ArrayList<>();
            ls.addAll(findDisplayedElementsFromElementsByAndTime(propertyTaxAccountValuesBy, AutomationData.WAIT_TIME_10S));

            String currencyPattern = null;
            if (isFrench()) {
                currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})|-(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
            } else {
                currencyPattern = "^-\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}|\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
            }

            //Verify Print Button is present
            accountSummary.verifyTextByLocatorAndExpectedText(printButtonLoc, LocaleWeb.propertyTaxAccountTab.printButtonText);

            // Verify Money set aside to pay taxes value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(0).getAttribute("innerText")), currencyPattern), "amount pattern for Money set aside to pay taxes feild doesn't match on property tax account page of Mortgage Account");

            // Verify What you've paid this year value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(1).getAttribute("innerText")), currencyPattern), "amount pattern for What you've paid this year field doesn't match on property tax account page of Mortgage Account");

            // Verify What you paid last year value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(2).getAttribute("innerText")), currencyPattern), "amount pattern for What you paid last year field doesn't match on property tax account page of Mortgage Account");

            // Verify Owing at the start of this period value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(3).getAttribute("innerText")), currencyPattern), "amount pattern for Owing at the start of this period field doesn't match on property tax account page of Mortgage Account");

            // Verify Taxes paid during this period value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(4).getAttribute("innerText")), currencyPattern), "amount pattern for Taxes paid during this period field doesn't match on property tax account page of Mortgage Account");

            // Verify Refunds you received value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(5).getAttribute("innerText")), currencyPattern), "amount pattern for Refunds you received field doesn't match on property tax account page of Mortgage Account");

            // Verify Tax deposits value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(6).getAttribute("innerText")), currencyPattern), "amount pattern for Tax deposits field doesn't match on property tax account page of Mortgage Account");

            // Verify Interest earned value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(7).getAttribute("innerText")), currencyPattern), "amount pattern for Interest earned field doesn't match on property tax account page of Mortgage Account");

            // Verify Interest charged value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(8).getAttribute("innerText")), currencyPattern), "amount pattern for Interest charged field doesn't match on property tax account page of Mortgage Account");

            // Verify Owing at the end of this period value
            assertTrue(isPatternMatches(replaceNBSP(ls.get(9).getAttribute("innerText")), currencyPattern), "amount pattern for Owing at the end of this period field doesn't match on property tax account page of Mortgage Account");

            // Verify property tax account title
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.propertyTaxAccountDetailsTitle);

            // Verify Money set aside to pay taxes label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.currentBalanceLabel);

            // Verify What you've paid this year label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.taxesPaidThisYearLabel);

            // Verify What you paid last year label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.taxesPaidLastYearLabel);

            // Verify your annual summary label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.propertyTaxAnnualSummaryTitle);

            // Verify Owing at the start of this period label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.openingBalanceLabel);

            // Verify Taxes paid during this period label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.taxesPaidLabel);

            // Verify Refunds you received label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.withdrawalsLabel);

            // Verify Tax deposits label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.taxDepositsLabel);

            // Verify Interest earned label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.interestEarnedLabel);

            // Verify Interest charged label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.interestChargedLabel);

            // Verify Owing at the end of this period label
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.closingBalanceLabel);

            // Verify heads-up description text
            annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.headsUpDescriptionText);

            // Verify heads-up label
            accountSummary.verifyTextByLocatorAndExpectedText(headsUpLoc, LocaleWeb.propertyTaxAccountTab.headsUpText);
        }
        else{
            Logger.logComment("Verifying the alternative flow when Annual Tax Details are not available");
            verifyPropertyTaxAccountPageNoAnnualTaxDetails();
        }
    }

    @Override
    public void verifyPropertyTaxAccountPageNoAnnualTaxDetails() throws Exception {

        List<WebElement> ls = new ArrayList<>();
        ls.addAll(findDisplayedElementsFromElementsByAndTime(propertyTaxAccountValuesBy, AutomationData.WAIT_TIME_60S));

        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})|-(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^-\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}|\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        // Verify Money set aside to pay taxes value
        assertTrue(isPatternMatches(replaceNBSP(ls.get(0).getAttribute("innerText")), currencyPattern), "amount pattern for Money set aside to pay taxes feild doesn't match on property tax account page of Mortgage Account");

        // Verify What you've paid this year value
        assertTrue(isPatternMatches(replaceNBSP(ls.get(1).getAttribute("innerText")), currencyPattern), "amount pattern for What you've paid this year field doesn't match on property tax account page of Mortgage Account");

        // Verify property tax account title
        annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.propertyTaxAccountDetailsTitle);

        // Verify Money set aside to pay taxes label
        annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.currentBalanceLabel);

        // Verify What you've paid this year label
        annualSummaryPage.verifyTextByExpectedText(LocaleWeb.propertyTaxAccountTab.taxesPaidThisYearLabel);

        // Verify What you paid last year label should not appear
        if(isElementExistsOnScreenBy(taxesPaidLastYearLoc, AutomationData.WAIT_TIME_5S)){
            Assert.fail("Test Data has changed or this could be a true failure");
        };

        // Verify your annual summary label should not appear
        if(isElementExistsOnScreenBy(propertyTaxAnnualSummaryLoc, AutomationData.WAIT_TIME_5S)){
            Assert.fail("Test Data has changed or this could be a true failure");
        };
    }
}