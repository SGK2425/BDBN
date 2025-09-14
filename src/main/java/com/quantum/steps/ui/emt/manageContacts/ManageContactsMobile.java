package com.quantum.steps.ui.emt.manageContacts;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;

public class ManageContactsMobile extends ManageContactsBase {

    private static final By addContactButtonXpath = By.xpath("//fdc-button[@id='manage-recipients-add-contact']//button");
    private static final By contactHeadingColumnXpath = By.xpath(String.format("//app-emt-manage-recipients//table//th//span[contains(text(),'%s')]", LocaleWeb.ETransfer.contactLabel));
    private static final By manageContactxpath = By.xpath(String.format("//fdc-tab-container//li/span[contains(text(),'%s')]",LocaleWeb.ETransfer.manageContacts));
    @Override
    public void clickOnManageContactsTab() throws Exception {
        waitForElementToPresentAndDisplayed(manageContactxpath, AutomationData.WAIT_TIME_5S);
        clickElement(manageContactxpath);
        waitForElementToPresentAndDisplayed(addContactButtonXpath, AutomationData.WAIT_TIME_5S);
        waitForAnElementPresenceToBeLocatedBy(contactHeadingColumnXpath, AutomationData.WAIT_TIME_5S);
        common.verifyTextByContainText(LocaleWeb.ETransfer.manageContactTxt);
    }

}