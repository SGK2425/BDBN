/**
 * Account Details WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.accountDetails;

import com.quantum.interfaces.AccountDetailsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public abstract class AccountDetailsBase extends PageObject_Base implements AccountDetailsInterface {

    private static By filterIcon = By.cssSelector("[icon='filter']");

    private static By firstTransaction = By.xpath("(//fdc-link[@class='ng-star-inserted'])[3]");
    private static final String accountOptionsXpath = String.format("//h1[contains(text(),'%s')]", LocaleWeb.AccountDetails.accountOptionsLabel);
    private static final String statementsXpath = String.format("//h1[contains(text(),'%s')]", LocaleWeb.AccountDetails.statementsLabel);
    private static final String rewardsTabXpath = String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.rewardsLable);
    private static final By overviewTabXpath = By.xpath("//*[starts-with(@id,'overview-tab')]");
    private static final String statementsTabID = "account-details-tab-1";
    private static final By manageCardTabXpath = By.xpath("//*[starts-with(@id,'manage-cards-tab')]");
    private static final String accountOptionsTabID = "account-details-tab-3";
    private static final By rewardsTabID = By.xpath("//*[starts-with(@id,'rewards-tab')]");
    private static final By verticalCardAccountName = By.xpath("//*[@class='bank-card ultramarine vertical']//*[starts-with(@id,'account-details-selected-account-name')]");
    private static final By verticalCardAccountNumber = By.xpath("//*[@class='bank-card ultramarine vertical']//*[starts-with(@id,'account-details-selected-account-number')]");
    private static final By horizontalCardAccountName = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//*[@class='bank-card ultramarine']//*[starts-with(@id,'account-details-selected-account-name')]");
    private static final By horizontalCardAccountNumber = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//*[@class='bank-card ultramarine']//*[starts-with(@id,'account-details-selected-account-number')]");
    public static final String regexAccountNumber = ".... [0-9]{4}";
    //Error page
    private static final By mainErrorPage = By.xpath("//*[contains(@class,'content-container')]");
    private static final By mainErrorPageTitle = By.xpath(".//*[contains(@class,'fdc-heading1 bold')]");
    private static final By mainErrorPageBody = By.xpath(".//*[contains(@class,'fdc-body1 regular')]");
    private static final By mainErrorPageLnkContactUs = By.xpath(".//*[@class='p-link']");
    private static final By mainErrorPageErrorCode = By.xpath(".//*[@class='fdc-caption1 regular mt-8p granite error-code ng-star-inserted']");
    private static final By mainErrorPageLinkBack = By.xpath(".//*[@class='mercury link primary large ng-star-inserted']");
    private static final By transferLinkXpath = By.xpath("//app-transfer-quick-link//a");
    private static final By payNowXpath = By.xpath("//fdc-card[@class='product-details-credit-card']//fdc-button[@icon='transfer']//button");
    private static final By manageBtnXpath = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.AccountDetails.manageBtn));
    protected static final By addCreditorInsuranceLink = By.xpath(String.format("//fdc-link//span[contains(text(), '%s')]", LocaleWeb.AccountDetails.gciLink));
    protected static final By mortgageAddCreditorInsuranceLink = By.xpath(String.format("//fdc-accordion-panel//span[contains(text(), '%s')]", LocaleWeb.AccountDetails.gciLink));
    private static final By addOptionalBalanceProtectionLink = By.xpath(String.format("//fdc-accordion-panel//span[contains(text(), '%s')]", LocaleWeb.AccountDetails.ccbpLink));
    private static final By backButton = By.xpath(String.format("//fdc-modal//fdc-button//span[contains(text(), '%s')]", LocaleWeb.AccountDetails.ccbpBackButton));
    @Override
    public void selectAccountOptionsTab() throws Exception {
        findElementAndClickByID(accountOptionsTabID);
        waitForElementToLoadBy(By.xpath(accountOptionsXpath), AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void getAndVerifyCardNameByExpectedLocatorAndExpectedText(By expectedLocator, String expectedCardName) throws Exception {
        WebElement elmCardName = findElementByAndTime(expectedLocator, AutomationData.WAIT_TIME_60S);
        scrollToElement(elmCardName);
        String sCardName = elmCardName.getText();
        if (sCardName.contains(expectedCardName)) {
            Logger.logComment(String.format("Expected card name '%s' matched with Actual card name '%s'", expectedCardName, sCardName));
        } else {
            Assert.fail(String.format("Expected card name '%s' did not match with Actual card name '%s'", expectedCardName, sCardName));
        }
    }

    @Override
    public void getAndVerifyAccountNumberByExpectedLocatorAndRegex(By expectedLocator, String expectedRegex) throws Exception {
        WebElement elmAccountNumber = findElementByAndTime(expectedLocator, AutomationData.WAIT_TIME_60S);
        scrollToElement(elmAccountNumber);
        String sCardNumber = elmAccountNumber.getText().trim();
        Boolean bAccountNumber = isPatternMatches(sCardNumber, expectedRegex);
        if (bAccountNumber) {
            Logger.logComment(String.format("Account number '%s' matched with Regex pattern on Account Details page", sCardNumber));
        } else {
            Logger.logComment(String.format("Account number '%s' is not as per specifications on Account Details page", sCardNumber));
            Assert.fail(String.format("Account number '%s' is not as per specifications", sCardNumber));
        }
    }

    @Override
    public void getAndVerifyCardNameForVisaCard() throws Exception {
        getAndVerifyCardNameByExpectedLocatorAndExpectedText(verticalCardAccountName, LocaleWeb.AccountSummary.creditCardVisaCard);
    }

    @Override
    public void getAndVerifyCardNameForMasterCard() throws Exception {
        getAndVerifyCardNameByExpectedLocatorAndExpectedText(horizontalCardAccountName, LocaleWeb.AccountSummary.creditCardMasterCard);
    }

    @Override
    public void getAndVerifyCardNameForDinnersClubCard() throws Exception {
        getAndVerifyCardNameByExpectedLocatorAndExpectedText(horizontalCardAccountName, LocaleWeb.AccountSummary.creditCardDinnersClubCard);
    }

    @Override
    public void getAndVerifyCardAccountNumberForVisaCard() throws Exception {
        getAndVerifyAccountNumberByExpectedLocatorAndRegex(verticalCardAccountNumber, regexAccountNumber);
    }

    @Override
    public void getAndVerifyCardAccountNumberForMasterCard() throws Exception {
        getAndVerifyAccountNumberByExpectedLocatorAndRegex(horizontalCardAccountNumber, regexAccountNumber);
    }

    @Override
    public void getAndVerifyCardAccountNumberForDinnersClubCard() throws Exception {
        getAndVerifyAccountNumberByExpectedLocatorAndRegex(horizontalCardAccountNumber, regexAccountNumber);
    }

    @Override
    public void validateAccountDetailsErrorPage(String whichPage) throws Exception {
        //check title
        WebElement errorTitle = getElementChainedByAndTime(mainErrorPage, mainErrorPageTitle, AutomationData.WAIT_TIME_5S);
        verifyInnerText(errorTitle, LocaleWeb.AccountDetails.errorPageTitleTXT);

        //check body message
        WebElement errorBody = getElementChainedByAndTime(mainErrorPage, mainErrorPageBody, AutomationData.WAIT_TIME_5S);
        verifyInnerText(errorBody, LocaleWeb.AccountDetails.errorPageBodyTXT);

        //check error code message
        // INQ is for Account with NO INQUIRY and STMNT is for account with no statements.
        // this parameter is passed to be able to identify which error code to be checked
        WebElement errorCode = getElementChainedByAndTime(mainErrorPage, mainErrorPageErrorCode, AutomationData.WAIT_TIME_5S);
        if (whichPage.equals("INQ"))
            verifyInnerText(errorCode, LocaleWeb.AccountDetails.errorCodeNOINQTXT);
        if (whichPage.equals("STMT"))
            verifyInnerText(errorCode, LocaleWeb.AccountDetails.errorCodeNOSTMNTTXT);

        //check body message
        WebElement errorBackLink = getElementChainedByAndTime(mainErrorPage, mainErrorPageLinkBack, AutomationData.WAIT_TIME_5S);
        verifyInnerText(errorBackLink, LocaleWeb.AccountDetails.errorPageBodyBackTXT);
    }

    @Override
    public void clickOnContactUsAndValidatePage() throws Exception {
        WebElement helpLink = getElementChainedByAndTime(mainErrorPage, mainErrorPageLnkContactUs, AutomationData.WAIT_TIME_5S);
        helpLink.click();
        verifyLinkNavigation(LocaleWeb.AccountDetails.contactUsURLTXT);
    }

    @Override
    public void clickOnBackToAccountsLinkOnErrorPageStatements() throws Exception {
        WebElement errorBackLink = getElementChainedByAndTime(mainErrorPage, mainErrorPageLinkBack, AutomationData.WAIT_TIME_5S);
        errorBackLink.click();
    }

    @Override
    public void scrollDownToFilterIcon() throws Exception {
        scrollToElement(filterIcon);
    }

    @Override
    public void clickOnFirstTransaction() throws Exception {
        clickElement(firstTransaction);
    }

    @Override
    public void navigateToManageYourMasterCard() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(manageBtnXpath, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(manageBtnXpath);
    }

    @Override
    public void clickAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(addCreditorInsuranceLink, AutomationData.WAIT_TIME_10S);
        common.scrollAndClickElement(addCreditorInsuranceLink);
    }

    @Override
    public void clickMortgageAddCreditorInsuranceLinkOnAccountDetailsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(mortgageAddCreditorInsuranceLink, AutomationData.WAIT_TIME_10S);
        common.scrollAndClickElement(mortgageAddCreditorInsuranceLink);
    }

    @Override
    public void clickAddOptionalBalanceProtectionLinkOnAccountDetailsPage() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(addOptionalBalanceProtectionLink, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(addOptionalBalanceProtectionLink);
    }

    @Override
    public void validateCcbpPopup() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(backButton, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.AccountDetails.ccbpPopupHeaderText);
        common.verifyTextByContainText(LocaleWeb.AccountDetails.ccbpPopupContent);
        getDriver().findElement(backButton).click();
    }
}
