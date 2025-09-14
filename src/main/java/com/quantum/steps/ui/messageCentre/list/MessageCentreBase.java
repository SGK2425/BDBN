package com.quantum.steps.ui.messageCentre.list;

import com.quantum.interfaces.MessageCentreInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.messageCenter.BOS_GetAllMessages;
import com.quantum.steps.api.bos.messageCenter.BOS_GetCount;
import com.quantum.steps.transactions.MessageCentreTransaction;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class MessageCentreBase extends PageObject_Base implements MessageCentreInterface {
    private static ThreadLocal<String> sentMessageReferenceNumber = new ThreadLocal<>();

    private Modal messageCentre = new Modal(By.xpath("//app-message-center-landing-page"));
    private Modal deleteMessageOverlay = new Modal(By.id("message-delete-confirm"));

    private static By messageCentreBy = By.xpath("//app-message-center-landing-page");
    private static By messageCentreHeaderBy = new ByChained(messageCentreBy,
            By.xpath(String.format(".//*[contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.header)));
    private static By sendMessageButtonBy = new ByChained(messageCentreBy,
            By.xpath(String.format(".//fdc-button//span[contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.sendMessageButton)));
    private static By notificationBannerBy = new ByChained(messageCentreBy,
            By.xpath(String.format(".//fdc-notification-banner",
                    LocaleWeb.MessageCentre.sendMessageButton)));

    private static By inboxTabPanelBy = new ByChained(messageCentreBy, By.xpath("(.//div[@role='tabpanel'])[1]"));
    private static By noticesTabPanelBy = new ByChained(messageCentreBy, By.xpath("(.//div[@role='tabpanel'])[2]"));
    private static By submittedItemsPanelBy = new ByChained(messageCentreBy, By.xpath("(.//div[@role='tabpanel'])[3]"));

    private static By inboxPaginationLabelBy = new ByChained(inboxTabPanelBy,
            By.xpath(".//fdc-pagination//span[contains(@class, 'pagination-range-label')]"));
    private static By noticesPaginationLabelBy = new ByChained(noticesTabPanelBy,
            By.xpath(".//fdc-pagination//span[contains(@class, 'pagination-range-label')]"));
    private static By submittedItemsPaginationLabelBy = new ByChained(submittedItemsPanelBy,
            By.xpath(".//fdc-pagination//span[contains(@class, 'pagination-range-label')]"));

    private static By tableColumnDateBy = By.xpath(
            String.format(".//fdc-table//span[contains(@class, 'heading') and contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.tableColumnDate));
    private static By tableColumnSubjectBy = By.xpath(
            String.format(".//fdc-table//span[contains(@class, 'heading') and contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.tableColumnSubject));
    private static By tableColumnStatusBy = By.xpath(
            String.format(".//fdc-table//span[contains(@class, 'heading') and contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.tableColumnStatus));
    private static By tableColumnManageBy = By.xpath(
            String.format(".//fdc-table//span[contains(@class, 'heading') and contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.tableColumnManage));
    private static By tableColumnExpiresOnBy = By.xpath(
            String.format(".//fdc-table//span[contains(@class, 'heading') and contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.tableColumnExpiresOn));

    private static By inboxTabBy = new ByChained(messageCentreBy, By.xpath("//fdc-table-tab//li[1][contains(@role,'tab')]"));
    private static By noticesTabBy = new ByChained(messageCentreBy, By.xpath("//fdc-table-tab//li[2][contains(@role,'tab')]"));
    private static By submittedItemsTabBy = new ByChained(messageCentreBy, By.xpath("//fdc-table-tab//li[3][contains(@role,'tab')]"));


    private static By headerMessageCountBy = By.xpath("//fdc-header-link[@id='hps-inbox']//fdc-badge//span");
    private static By inboxTabMessageCountBy = new ByChained(messageCentreBy, By.xpath("//app-message-center-landing-page//li[1]//*[contains(@class,'small circle')]"));
    private static By noticesTabMessageCountBy = new ByChained(messageCentreBy, By.xpath("//app-message-center-landing-page//li[2]//*[contains(@class,'small circle')]"));

    // Delete Message Locators
    private static By inboxFirstMessageLinkBy = new ByChained(inboxTabPanelBy, By.xpath("(.//app-message-table//tbody//a)[1]"));
    private static By inboxFirstMessageDeleteLinkBy = new ByChained(inboxTabPanelBy, By.xpath("(.//app-message-table//tbody//fdc-button[@icon='trash'])[1]//span[contains(@class, 'content-span')]"));

    private static By noticesFirstMessageLinkBy = new ByChained(noticesTabPanelBy, By.xpath("(.//app-message-table//tbody//a)[1]"));
    private static By submittedFirstMessageLinkBy = new ByChained(submittedItemsPanelBy, By.xpath("(.//app-message-table//tbody//a)[1]"));

    private static By deleteOverlayCancelButtonBy = By.xpath(".//*[@id='overlay-banner-secondary-button']//span[contains(@class, 'content-span')]");
    private static By deleteOverlayPrimaryButtonBy = By.xpath(".//*[@id='overlay-banner-primary-button']//span[contains(@class, 'content-span')]");

    // By Ref Number Locators
    private static String deleteReferenceLinkByPath =
            "(.//*[contains(text(), '%s')]/ancestor::tr[last()]//fdc-button[@icon='trash'])[1]//span[contains(@class, 'content-span')]";
    private static String subjectReferenceLinkByPath =
            ".//*[contains(text(), '%s')]";

    public String getSentMessageReferenceNumber() {
        return sentMessageReferenceNumber.get();
    }

    public void setSentMessageReferenceNumber(String referenceNum) {
        sentMessageReferenceNumber.set(referenceNum);
    }

    @Override
    public void VerifyMessageCentreOpened() throws Exception {
        waitForElementToLoadBy(messageCentreHeaderBy, false, AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void verifyComponents() throws Exception {
        messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.header, false);
        messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.content_1, false);
        messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.content_2, false);
        messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.content_3, false);
        messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.content_4, false);

        if (messageCentreTransaction.getMessageCentreData().getTotalMessageCount() > 0)
            assertTrue(messageCentreTransaction.getMessageCentreData().getTotalMessageBubbleCount()
                            .equals(getElementText(headerMessageCountBy)),
                    String.format("Header message count %s does not match api total count %s.",
                            getElementText(headerMessageCountBy),
                            messageCentreTransaction.getMessageCentreData().getTotalMessageBubbleCount()));

        if (messageCentreTransaction.getMessageCentreData().getInbox().getUnreadMessageCount() > 0)
            assertTrue(messageCentreTransaction.getMessageCentreData().getInbox().getUnreadMessageBubbleCount()
                            .equals(getElementText(inboxTabMessageCountBy)),
                    String.format("My inbox count %s does not match api inbox count %s.",
                            getElementText(inboxTabMessageCountBy),
                            messageCentreTransaction.getMessageCentreData().getInbox().getUnreadMessageBubbleCount()));

        if (messageCentreTransaction.getMessageCentreData().getNotices().getUnreadMessageCount() > 0)
            assertTrue(messageCentreTransaction.getMessageCentreData().getNotices().getUnreadMessageBubbleCount()
                            .equals(getElementText(noticesTabMessageCountBy)),
                    String.format("Notices count %s does not match api inbox count %s.",
                            getElementText(noticesTabMessageCountBy),
                            messageCentreTransaction.getMessageCentreData().getNotices().getUnreadMessageBubbleCount()));

        if (messageCentreTransaction.getMessageCentreData().getInbox().getTotalMessageCount() > 0) {
            messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.tabInbox, false);
        }

        if (messageCentreTransaction.getMessageCentreData().getNotices().getTotalMessageCount() > 0) {
            messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.tabNotices, false);
        }

        if (messageCentreTransaction.getMessageCentreData().getSubmittedItems().getTotalMessageCount() > 0) {
            messageCentre.getElementByInnerText(LocaleWeb.MessageCentre.tabSubmittedItems, false);
        }
    }

    @Override
    public void verifyInboxTabComponents() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getInbox().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(new ByChained(inboxTabPanelBy, tableColumnDateBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(inboxTabPanelBy, tableColumnSubjectBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(inboxTabPanelBy, tableColumnStatusBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(inboxTabPanelBy, tableColumnManageBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(inboxPaginationLabelBy, AutomationData.WAIT_TIME_90S);

            verifyElementText(inboxPaginationLabelBy,
                    Integer.toString(messageCentreTransaction.getMessageCentreData().getInbox().getTotalMessageCount()),
                    true,
                    true);
        }
    }

    @Override
    public void verifyNoticesTabComponents() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getNotices().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(new ByChained(noticesTabPanelBy, tableColumnDateBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(noticesTabPanelBy, tableColumnSubjectBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(noticesTabPanelBy, tableColumnExpiresOnBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(noticesTabPanelBy, tableColumnStatusBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(noticesTabPanelBy, tableColumnManageBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(noticesPaginationLabelBy, AutomationData.WAIT_TIME_90S);

            verifyElementText(noticesPaginationLabelBy,
                    Integer.toString(messageCentreTransaction.getMessageCentreData().getNotices().getTotalMessageCount()),
                    true,
                    true);
        }
    }

    @Override
    public void verifySubmittedItemsTabComponents() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getSubmittedItems().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(new ByChained(submittedItemsPanelBy, tableColumnDateBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(submittedItemsPanelBy, tableColumnSubjectBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(new ByChained(submittedItemsPanelBy, tableColumnStatusBy), AutomationData.WAIT_TIME_3S);
            waitForElementToLoadBy(submittedItemsPaginationLabelBy, AutomationData.WAIT_TIME_90S);

            verifyElementText(submittedItemsPaginationLabelBy,
                    Integer.toString(messageCentreTransaction.getMessageCentreData().getSubmittedItems().getTotalMessageCount()),
                            true,
                            true);
        }
    }

    @Override
    public void clickSendMessage() throws Exception {
        common.scrollAndClickElement(sendMessageButtonBy);
    }

    @Override
    public void clickInboxTab() throws Exception {
        common.scrollAndClickElement(inboxTabBy);
    }

    @Override
    public void clickNoticesTab() throws Exception {
        common.scrollAndClickElement(noticesTabBy);
    }

    @Override
    public void clickSubmittedItemsTab() throws Exception {
        common.scrollAndClickElement(submittedItemsTabBy);
    }

    @Override
    public void verifySentMessageReferenceNumber() throws Exception {
        waitForElementToLoadBy(notificationBannerBy, AutomationData.WAIT_TIME_5S);

        setSentMessageReferenceNumber(common.getNumbersOrEmptyValueFromString(
                replaceNBSP(findElementBy(notificationBannerBy).getText()), 1000));
        assertTrue(getSentMessageReferenceNumber() != "" && StringUtils.isNumeric(getSentMessageReferenceNumber()),
                "The reference number is not correct.");
    }

    @Override
    public void verifyMessageWithReferenceNumberExists() throws Exception {
        messageCentre.getElementByInnerText(getSentMessageReferenceNumber(), true, AutomationData.WAIT_TIME_90S);
    }

    @Override
    public void userClickMessageWithReferenceNumberOnSubmittedItemsTab() throws Exception {
        common.scrollAndClickElement(messageCentre.getElementByInnerText(getSentMessageReferenceNumber(), true));
    }

    @Override
    public void verifyMessageWithReferenceNumberDoNotExist() throws Exception {
        waitForElementToDisappearBy(new ByChained(inboxTabPanelBy,
                        By.xpath(String.format(
                                deleteReferenceLinkByPath,
                                consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber()))),
                AutomationData.WAIT_TIME_90S);

        assertFalse(isElementExistsOnScreenByText(consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber()),
                String.format("Message with Reference Number %s must not exist.",
                        consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber()));
    }

    @Override
    public void initializeData() throws Exception {
        MessageCentreTransaction.MessageCentreData data = new MessageCentreTransaction.MessageCentreData() {
            {
                setInbox(new MessageCentreTransaction.Messages() {
                    {
                        setUnreadMessageCount(BOS_GetCount.getUnreadInboxMessageCount());
                        setTotalMessageCount(BOS_GetAllMessages.getListOfMyInboxMessages().size());
                    }
                });
                setNotices(new MessageCentreTransaction.Messages() {
                    {
                        setUnreadMessageCount(BOS_GetCount.getUnreadNoticeMessageCount());
                        setTotalMessageCount(BOS_GetAllMessages.getListOfNoticeMessages().size());
                    }
                });
                setSubmittedItems(new MessageCentreTransaction.Messages() {
                    {
                        setUnreadMessageCount(0);
                        setTotalMessageCount(BOS_GetAllMessages.getListOfSentMessages().size());
                    }
                });
                setTotalMessageCount(BOS_GetCount.getUnreadTotalMessageCount());
            }
        };

        messageCentreTransaction.setMessageCentreData(data);
    }

    @Override
    public void userClickDeleteLinkByRefNoUnderInbox() throws Exception {
        By inboxDeleteReferenceLinkBy = new ByChained(inboxTabPanelBy,
                By.xpath(String.format(
                        deleteReferenceLinkByPath,
                        consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber())));

        waitForElementToLoadBy(inboxDeleteReferenceLinkBy, AutomationData.WAIT_TIME_90S);

        common.scrollAndClickElement(inboxDeleteReferenceLinkBy);
    }

    @Override
    public void verifyConfirmDeleteMessageByReferenceNumber() throws Exception {
        deleteMessageOverlay.getElementByInnerText(LocaleWeb.MessageCentre.deleteMessageHeader, false);
        deleteMessageOverlay.getElementByInnerText(LocaleWeb.MessageCentre.deleteMessageContent_1, false);
        deleteMessageOverlay.getElementByInnerText(consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber(), false);
        deleteMessageOverlay.getElementByInnerText(LocaleWeb.MessageCentre.deleteMessageContent_2, false);

        verifyElementText(
                new ByChained(
                        deleteMessageOverlay.getModalWindowLocator(),
                        deleteOverlayCancelButtonBy),
                LocaleWeb.MessageCentre.deleteMessageCancel, false);

        verifyElementText(
                new ByChained(
                        deleteMessageOverlay.getModalWindowLocator(),
                        deleteOverlayPrimaryButtonBy),
                LocaleWeb.MessageCentre.deleteMessageConfirm, false);
    }

    @Override
    public void userClickConfirmDeleteLinkByRefNoUnderInbox() throws Exception {
        common.scrollAndClickElement(new ByChained(
                deleteMessageOverlay.getModalWindowLocator(),
                deleteOverlayPrimaryButtonBy));
    }

    @Override
    public void userClickSubjectLinkByRefNoUnderInbox() throws Exception {
        By inboxSubjectReferenceLinkBy = new ByChained(inboxTabPanelBy,
                By.xpath(String.format(
                        subjectReferenceLinkByPath,
                        consolidateStatementsTransaction.getConsolidateStatementsData().getReferenceNumber())));

        waitForElementToLoadBy(inboxSubjectReferenceLinkBy, AutomationData.WAIT_TIME_90S);

        common.scrollAndClickElement(inboxSubjectReferenceLinkBy);
    }

    @Override
    public void verifyUserDeleteFirstMessage() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getInbox().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(inboxFirstMessageLinkBy, AutomationData.WAIT_TIME_90S);

            String linkHRef = getElementAttributeValueByAndTime(inboxFirstMessageLinkBy, "href", AutomationData.WAIT_TIME_5S);

            common.scrollAndClickElement(inboxFirstMessageDeleteLinkBy);

            waitForElementToLoadBy(new ByChained(
                    deleteMessageOverlay.getModalWindowLocator(),
                    deleteOverlayPrimaryButtonBy), AutomationData.WAIT_TIME_3S);

            common.scrollAndClickElement(new ByChained(
                    deleteMessageOverlay.getModalWindowLocator(),
                    deleteOverlayPrimaryButtonBy));

            waitForElementToDisappearBy(new ByChained(inboxTabPanelBy,
                            By.xpath(String.format(".//%s", linkHRef))),
                    AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void verifyUserDeleteFirstMessageByNavigatingToMessageDetails() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getInbox().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(inboxFirstMessageLinkBy, AutomationData.WAIT_TIME_90S);
            String linkHRef = getElementAttributeValueByAndTime(inboxFirstMessageLinkBy, "href", AutomationData.WAIT_TIME_5S);
            common.scrollAndClickElement(inboxFirstMessageLinkBy);

            messageDetails.verifyMessageDetailsOpened();
            messageDetails.userClickOnDeleteLink();
            messageDetails.verifyConfirmDeleteMessage();
            messageDetails.userClickConfirmDeleteLink();

            waitForElementToDisappearBy(new ByChained(inboxTabPanelBy,
                            By.xpath(String.format(".//%s", linkHRef))),
                    AutomationData.WAIT_TIME_20S);
        }
    }

    @Override
    public void verifyFirstMessageDetailsUnderInboxTab() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getInbox().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(inboxFirstMessageLinkBy, AutomationData.WAIT_TIME_90S);
            String linkHRef = getElementAttributeValueByAndTime(inboxFirstMessageLinkBy, "href", AutomationData.WAIT_TIME_5S);
            common.scrollAndClickElement(inboxFirstMessageLinkBy);

            messageDetails.verifyMessageDetailsOpened();
            messageDetails.verifyComponents();
            messageDetails.userClickOnBackToMessageCentreLink();

            VerifyMessageCentreOpened();
        }
    }

    @Override
    public void verifyFirstMessageDetailsUnderNoticesTab() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getNotices().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(noticesFirstMessageLinkBy, AutomationData.WAIT_TIME_90S);
            String linkHRef = getElementAttributeValueByAndTime(noticesFirstMessageLinkBy, "href", AutomationData.WAIT_TIME_5S);
            common.scrollAndClickElement(noticesFirstMessageLinkBy);

            messageDetails.verifyMessageDetailsOpened();
            messageDetails.verifyComponents();
            messageDetails.userClickOnBackToMessageCentreLink();

            VerifyMessageCentreOpened();
        }
    }

    @Override
    public void verifyFirstMessageDetailsUnderSubmittedItemsTab() throws Exception {
        if (messageCentreTransaction.getMessageCentreData().getSubmittedItems().getTotalMessageCount() > 0) {
            waitForElementToLoadBy(submittedFirstMessageLinkBy, AutomationData.WAIT_TIME_90S);
            String linkHRef = getElementAttributeValueByAndTime(submittedFirstMessageLinkBy, "href", AutomationData.WAIT_TIME_5S);
            common.scrollAndClickElement(submittedFirstMessageLinkBy);

            messageDetails.verifyMessageDetailsOpened();
            messageDetails.verifyComponents();
            messageDetails.userClickOnBackToMessageCentreLink();

            VerifyMessageCentreOpened();
        }
    }
}