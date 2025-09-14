package com.quantum.steps.ui.openAccount;

import com.quantum.interfaces.OpenAccountInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class OpenAccountMWeb extends PageObject_Base implements OpenAccountInterface {
    private static By selectButton = By.xpath("//div[@id='selectItem']");
    private static By selectDropdownOptions = By.xpath("//div[@role='alertdialog']//div[contains(@id,'accountSelectorOption')]");
    private static By nextButton = By.xpath(String.format("//button[@title='%s']", LocaleMobile.OpenAccount.nextButton));
    private static By usageAloneYes = By.xpath("//button[@id='isUsageAloneYes']");
    private static By primaryPersonalInfoSection = By.xpath("//div[@id='primaryPersonalInfoSection']//p");

    @Override
    public void completeStep1(int accountTypeIndex) throws Exception {
        waitForElementToPresentAndDisplayed(selectButton, AutomationData.WAIT_TIME_30S);
        clickElement(selectButton);
        waitForAnElementPresenceToBeLocatedBy(selectDropdownOptions, AutomationData.WAIT_TIME_30S);
        List<WebElement> accountTypesList = findElementsBy(selectDropdownOptions);
        accountTypesList.get(accountTypeIndex).click();

        waitForElementToPresentAndDisplayed(nextButton, AutomationData.WAIT_TIME_30S);
        clickElement(nextButton);
    }

    @Override
    public void completeStep2() throws Exception {
        waitForElementToPresentAndDisplayed(usageAloneYes, AutomationData.WAIT_TIME_30S);
        clickElement(usageAloneYes);

        waitForElementToPresentAndDisplayed(nextButton, AutomationData.WAIT_TIME_30S);
        clickElement(nextButton);
    }

    @Override
    public void verifyPersonalInformation() throws Exception {
        waitForElementToPresentAndDisplayed(primaryPersonalInfoSection, AutomationData.WAIT_TIME_30S);
        List<WebElement> personalInformationLines = findElementsBy(primaryPersonalInfoSection);
        Logger.logAction("Client Personal Information available:");
        for (WebElement i : personalInformationLines) {
            Logger.logAction(i.getAttribute("innerText"));
        }
    }
}
