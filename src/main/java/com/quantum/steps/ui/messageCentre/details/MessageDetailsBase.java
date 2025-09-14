package com.quantum.steps.ui.messageCentre.details;

import com.quantum.interfaces.MessageDetailsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

public abstract class MessageDetailsBase extends PageObject_Base implements MessageDetailsInterface {
    private Modal messageDetails = new Modal(By.xpath("//app-message-details"));
    private Modal deleteMessageOverlay = new Modal(By.id("message-delete-confirm"));

    private static By appMessageDetailsBy = By.xpath("//app-message-details");
    private static By deleteMessageOverlayBy = By.id("message-delete-confirm");
    private static By deleteMessageLinkBy = new ByChained(appMessageDetailsBy,
            By.xpath(".//*[@id='delete-mssage-link']//span[contains(@class, 'capitalize')]"));

    private static By deleteOverlayCancelButtonBy = new ByChained(deleteMessageOverlayBy,
            By.xpath(".//*[@id='overlay-banner-secondary-button']//span[contains(@class, 'content-span')]"));
    private static By deleteOverlayPrimaryButtonBy = new ByChained(deleteMessageOverlayBy,
            By.xpath(".//*[@id='overlay-banner-primary-button']//span[contains(@class, 'content-span')]"));

    private static By backToMessageCentreLinkBy = new ByChained(appMessageDetailsBy,
            By.xpath(".//fdc-breadcrumb//a"));

    @Override
    public void verifyMessageDetailsOpened() throws Exception {
        messageDetails.getElementByInnerText(LocaleWeb.MessageCentre.MessageDetails.header,
                false,
                AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void verifyComponents() throws Exception {
        messageDetails.verifyContainedText(LocaleWeb.MessageCentre.MessageDetails.subject, false);
        messageDetails.verifyContainedText(LocaleWeb.MessageCentre.MessageDetails.date, false);
    }

    @Override
    public void verifyComponentsByReferenceNumber() throws Exception {
        verifyComponents();

        messageDetails.verifyContainedText(
                consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber(),
                false);

        messageDetails.verifyContainedText(consolidateStatementsTransaction.getConsolidateStatementsData().getMainAccountName(), false);

        for (String account : consolidateStatementsTransaction.getConsolidateStatementsData().getSelectedAccountsName()) {
            messageDetails.verifyContainedText(account, false);
        }
    }

    @Override
    public void userClickOnDeleteLink() throws Exception {
        common.scrollAndClickElement(deleteMessageLinkBy);
    }

    @Override
    public void verifyConfirmDeleteMessage() throws Exception {
        deleteMessageOverlay.verifyContainedText(LocaleWeb.MessageCentre.MessageDetails.deleteMessageHeader, false);
        deleteMessageOverlay.verifyContainedText(LocaleWeb.MessageCentre.MessageDetails.deleteMessageContent, false);

        verifyElementText(deleteOverlayCancelButtonBy, LocaleWeb.MessageCentre.deleteMessageCancel, false);
        verifyElementText(deleteOverlayPrimaryButtonBy, LocaleWeb.MessageCentre.deleteMessageConfirm, false);
    }

    @Override
    public void userClickConfirmDeleteLink() throws Exception {
        common.scrollAndClickElement(deleteOverlayPrimaryButtonBy);
    }

    @Override
    public void userClickOnBackToMessageCentreLink() throws Exception {
        common.scrollAndClickElement(backToMessageCentreLinkBy);
    }
}