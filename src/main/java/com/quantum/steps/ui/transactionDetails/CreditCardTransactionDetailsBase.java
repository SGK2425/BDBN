/**
 * Credit Card Transaction Details methods to be defined in here. Created by Ramandeep Singh Bhamra - 15th July 2021
 */
package com.quantum.steps.ui.transactionDetails;

import com.quantum.interfaces.CreditCardTransactionDetailsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import static org.testng.Assert.assertTrue;

public abstract class CreditCardTransactionDetailsBase extends PageObject_Base implements CreditCardTransactionDetailsInterface {
    private Modal modal = new Modal(By.xpath("//app-dispute-transaction-modal"));
    private static By creditCardTransactionDetailsHolderBy = By.xpath("//app-credit-card-transaction-details");
    private static By transactionDetailsHeaderBy = By.xpath("//h1[contains(@class,'fdc-heading1')]");
    private static By disputeUnavailableMessageContainerBy = By.xpath("(//app-credit-card-transaction-details//fdc-notification-banner//div)[1]");

    @Override
    public void userOnDetailsPage() throws Exception {
        By headerBy = new ByChained(creditCardTransactionDetailsHolderBy, transactionDetailsHeaderBy);
        //Wait for tab content
        waitForElementToLoadBy(headerBy, false, AutomationData.WAIT_TIME_20S);
        verifyElementText(headerBy, LocaleWeb.Table.transactionDetailsModal);
    }

    @Override
    public void verifyDisputeTransactionModalOpened() throws Exception {
        modal.isModalOpen(AutomationData.WAIT_TIME_3S);
        modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.header, false);
    }

    @Override
    public void verifyDisputeTransactionModalComponents() throws Exception {
        modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.header, false);
        modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.body1, false);
        modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.body2, false);
        modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.continueButton, false);
        modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.cancelButton, false);
    }

    @Override
    public void userClickPrimaryButtonOnTransactionModal() throws Exception {
        common.scrollAndClickElement(
                modal.getElementByInnerText(LocaleWeb.CreditCardTransactionDetailsModal.continueButton, true));
    }

    @Override
    public void verifyNonDisputableTransactionMessage() throws Exception {
        waitForElementToLoadBy(disputeUnavailableMessageContainerBy, false, AutomationData.WAIT_TIME_5S);
        WebElement element = findElementBy(disputeUnavailableMessageContainerBy);
        String text = element.getText();

        assertTrue(text.contains(LocaleWeb.DisputeCharge.DisputeUnavailable.header),
                String.format("Actual Text '%s' does not contain expected Text '%s'",
                        text, LocaleWeb.DisputeCharge.DisputeUnavailable.header));

        assertTrue(text.contains(LocaleWeb.DisputeCharge.DisputeUnavailable.reason1),
                String.format("Actual Text '%s' does not contain expected Text '%s'",
                        text, LocaleWeb.DisputeCharge.DisputeUnavailable.reason1));

        assertTrue(text.contains(LocaleWeb.DisputeCharge.DisputeUnavailable.reason2),
                String.format("Actual Text '%s' does not contain expected Text '%s'",
                        text, LocaleWeb.DisputeCharge.DisputeUnavailable.reason2));

        assertTrue(text.contains(LocaleWeb.DisputeCharge.DisputeUnavailable.reason3),
                String.format("Actual Text '%s' does not contain expected Text '%s'",
                        text, LocaleWeb.DisputeCharge.DisputeUnavailable.reason3));

        assertTrue(text.contains(LocaleWeb.DisputeCharge.DisputeUnavailable.reason4),
                String.format("Actual Text '%s' does not contain expected Text '%s'",
                        text, LocaleWeb.DisputeCharge.DisputeUnavailable.reason4));
    }
}
