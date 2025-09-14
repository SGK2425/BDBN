package com.quantum.steps.ui.bankAccount;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static com.quantum.steps.ui.accountDetails.AccountDetailsMobile.dropDownTabsXpath;
import static com.quantum.steps.ui.accountDetails.AccountDetailsMobile.statementsTabLocator;

public class BankAccountDetailsMobile extends BankAccountDetailsBase {
    private static By overviewTabBy = By.xpath("//li[contains(@id,'ba-overview-tab')]");
    private static final By manageBtnXpath = By.xpath("//app-manage-card-quick-link//*[@class='ng-star-inserted']");
    @Override
    public void waitForBankAccountDetailsScreenToLoad() throws Exception {
        waitForElementToLoadBy(overviewTabBy, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void clickOnStatementsTab() throws Exception {

        waitForElementToPresentAndDisplayed(dropDownTabsXpath, AutomationData.WAIT_TIME_60S);
        WebElement ele = getDriver().findElement(statementsTabLocator);
        javaScriptClick(ele);
    }

    @Override
    public void clickOnManage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageBtnXpath,AutomationData.WAIT_TIME_90S);
        clickElement(manageBtnXpath);
    }
}
