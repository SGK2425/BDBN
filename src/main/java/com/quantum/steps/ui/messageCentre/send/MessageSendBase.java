package com.quantum.steps.ui.messageCentre.send;

import com.quantum.interfaces.MessageSendInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.InputLocatorProvider;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;

public abstract class MessageSendBase extends PageObject_Base implements MessageSendInterface {
    private static int maxMessageLength = 3800;

    private Modal sendMessageModal = new Modal(By.xpath("//app-submit-message//div[contains(@class,'inline-takeover')]"));
    private Modal sendMessageErrorModal = new Modal(By.xpath("//app-inline-takeover-error//div[contains(@class,'inline-takeover')]"));

    private By backToMessageCentreBy = new ByChained(sendMessageErrorModal.getModalWindowLocator(),
            By.xpath(String.format(".//*[contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.backToMessageCentre)));
    private By headerBy = new ByChained(sendMessageModal.getModalWindowLocator(),
            By.xpath(String.format(".//*[contains(text(), '%s')]",
                    LocaleWeb.MessageCentre.SubmitMessage.header)));
    private By primaryButton = new ByChained(sendMessageModal.getModalWindowLocator(),
            By.xpath(".//*[@id='mc-submit-message-takeover-primary-button']//span[contains(@class, 'content-span')]"));
    private By exitButton = new ByChained(sendMessageModal.getModalWindowLocator(),
            By.xpath(".//*[@id='mc-submit-message-takeover-bottom-link']//span[contains(@class, 'content-span')]"));

    private By confirmCancellationLeaveButtonBy = By.xpath("//*[@id='overlay-banner-primary-button']//span[contains(@class, 'content-span')]");
    private By confirmCancellationStayButtonBy = By.xpath("//*[@id='overlay-banner-secondary-button']//span[contains(@class, 'content-span')]");
    private By confirmCancellationHeaderBy = By.xpath("//*[@id='submit-message-leave-confirm']//*[contains(@class, 'dismiss-message')]//h2");
    private By confirmCancellationInstructionsBy = By.xpath("//*[@id='submit-message-leave-confirm']//*[contains(@class, 'dismiss-body')]");

    private InputLocatorProvider message = new InputLocatorProvider("submit-message-details-text-area",
            InputLocatorProvider.ControlType.TextArea,
            this.sendMessageModal.getModalWindowLocator());

    @Override
    public void verifySendMessageFormOpened() throws Exception {
        waitForElementToLoadBy(headerBy, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyComponents() throws Exception {
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.header, false);
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.content_1, false);
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.content_2, false);
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.content_3, false);
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.message, false);
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.cancelButton, false);
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.primaryButton, false);
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        String msg = AutomationData.getFakeData().lorem().fixedString(getRandomNumber(1, 1000));
        wipeOutTextBox(message.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(message.getFormFieldLocator(), msg, 0, true);
    }

    @Override
    public void userEntersMaliciousDataToForm() throws Exception {
        wipeOutTextBox(message.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(message.getFormFieldLocator(), "<script", 0, true);
    }

    @Override
    public void clickOnPrimaryButton() throws Exception {
        common.scrollAndClickElement(primaryButton);
    }

    @Override
    public void clickOnExitButton() throws Exception {
        common.scrollAndClickElement(exitButton);
    }

    @Override
    public void clickOnLeaveButton() throws Exception {
        common.scrollAndClickElement(confirmCancellationLeaveButtonBy);
    }

    @Override
    public void clickOnStayButton() throws Exception {
        common.scrollAndClickElement(confirmCancellationStayButtonBy);
    }

    @Override
    public void verifyConfirmCancellationComponents() throws Exception {
        verifyElementText(confirmCancellationHeaderBy, LocaleWeb.MessageCentre.SubmitMessage.leaveStayHeader, true);
        verifyElementText(confirmCancellationInstructionsBy, LocaleWeb.MessageCentre.SubmitMessage.leaveStayContent, true);
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.messageRequiredFieldError, false);
    }

    @Override
    public void verifyFormatFieldValidation() throws Exception {
        String msg = AutomationData.getFakeData().lorem().fixedString(getRandomNumber(maxMessageLength + 1, maxMessageLength + 500));
        wipeOutTextBox(message.getFormFieldLocator(), true);
        clearAndSendKeysToTextBox(message.getFormFieldLocator(), msg, 0, true);
        //TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-12765
        //sendMessageModal.getElementByInnerText(LocaleWeb.MessageCentre.SubmitMessage.messageFormatFieldError, false);
    }

    @Override
    public void verifySendMessageErrorScreen() throws Exception {
        waitForElementToLoadBy(backToMessageCentreBy, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnBackToMessageCentre() throws Exception {
        common.scrollAndClickElement(backToMessageCentreBy);
    }
}