/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.overviewPage;

import com.quantum.interfaces.OverviewPageInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.*;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.quantum.locale.LocaleBase.isFrench;
import static org.testng.Assert.*;

public abstract class OverviewPageBase extends PageObject_Base implements OverviewPageInterface {
    private static final By statementsLendingAccountXpath = By.xpath(String.format("//ul[contains(@class, 'tab-list')]//span[contains(text(),'%s')]", LocaleWeb.AccountDetails.statementsLabel));
    private static final By statementsLendingAccountTabID = By.xpath("//*[contains(@class, 'manage-statements')]");
    public static By creditOverviewScreenXpath = By.xpath(String.format("//fdc-tab-container"));
    private static By lckCardXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.ManageCard.lckYourCard));
    public By filterBtn = By.cssSelector("fdc-button[icon='filter'] button");
    public static ThreadLocal<String> transactionYear = new ThreadLocal<>();
    private static By creditCardImageXpath = By.xpath("//*[starts-with(@id,'account-details-show-account-bank-card')]");
    private static By creditCardImageTextXpath = By.xpath("//*[starts-with(@id,'account-details-selected-account-number')]");
    private static By verticalLockedCardImageXpath = By.xpath(String.format("//*[contains(@class,'%s')]", "bank-card lock vertical"));
    private static By horizontalLockedCardImageXpath = By.xpath(String.format("//*[contains(@class,'%s')]", "bank-card lock"));
    private static By cardStatusXpath = By.xpath("//app-credit-card-account-overview//fdc-switch[starts-with(@id,'account-details-credit-card-lock-switch')]");
    private static By overviewLckUnlckToggleXpath = By.xpath("//*[contains(@class,'bmo-switch-rail')]");
    private static By replaceLostStolenQuickLinkXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.replaceLostStolenQuickLink));
    private static By pageHeaderCardName = By.xpath(String.format("//*[@class='ng-star-inserted ion-page can-go-back']//*[@id='account-details-page-title']"));
    private static By pageHeaderCardNumber = By.xpath(String.format("//*[@class='ng-star-inserted ion-page can-go-back']//*[@id='account-details-page-subtitle']"));
    public static String regexPageHeaderAccountNumber = "[0-9]{4}-[0-9]{4}-[0-9]{4}-[0-9]{4}";
    public static By quickLinkHeadingLoc = By.xpath(String.format("//*[starts-with(@id,'account-details-overview-quick-links')]"));
    public static By minimumPaymentDate = By.xpath(String.format("//*[contains(@class,'due-date-text')]"));
    public static By currentBalanceUnderBalanceBlock = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCurrentBalance));
    public static By availableCreditUnderBalanceBlock = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingAvailableCredit));
    public static By creditLimitUnderBalanceBlock = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCreditLimit));
    public static By minimumPaymentUnderBalanceBlock = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.headingMinimumPayment));
    public static By payCreditCardButtonUnderBalanceBlock = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.buttonPayCreditCard));
    public static By balanceBlockAmt = By.xpath("//div[contains(@class,\"flex\")]/..//*[contains(@class,\"available-credit-container\")]//span[contains(text(),\"$\")]");
    public static By balanceBlockMinPayAmt = By.xpath(String.format("//span[contains(@class,'min-payment-text')]"));
    public static By accountNameHeaderLoc = By.xpath("//*[contains(@class,'fdc-heading1 bold line-height1')]");
    public static By accountNumberHeaderLoc = By.xpath("//span[contains(@class,'fdc-heading2 light')]");
    public static String regexToVerifyAccountNameAndNumber = "^(.*)(\\d{4}\\s)(\\d{4}-\\d{3})$";
    public static By tableHeaderXpath = By.xpath("//fdc-table//th");


    /* Locators for Last Statement Panel on Overview page */
    public static By lastStatementAccLoc = By.xpath(String.format("//*[text()=\"%s\"]", LocaleWeb.OverviewPage.lastStatementTitle));
    public static By lastStatementAccordionExpandedLoc = By.xpath(String.format("//*[contains(text(),'%s')]/parent::button", LocaleWeb.OverviewPage.lastStatementTitle));
    public static By lastStatementAccordionPanelDateLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.lastStatementAccordionPanelDate));
    public static By lastStatementAccordionPanelBalanceLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelBalance));
    public static By lastStatementAccordionPanelLastPayAmountLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.lastStatementAccordionPanelLastPayAmount));
    public static By lastStatementAccordionPanelLastPayDateLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.lastStatementAccordionPanelLastPayDate));

    public static By lastStatementAccordionPanelCreditLimitLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.lastStatementAccordionPanelCreditLimit));

    public static By lastStatementAccordionDateValueLoc = By.xpath(String.format("//*[contains(@class,'fdc-row')]/div[2 and contains(@class,'no-column-spacing') and contains(@class,'fdc-body2')]"));
    public static By lastStatementAccordionAmountValueLoc = By.xpath(String.format("//*[contains(@class,'fdc-row')]/div[2 and contains(@class,'no-column-spacing') and not(contains(@class,'fdc-body2'))]/span[not(contains(@class,'granite'))]"));
    public static By lastStatementAccordionTotalBalnaceAmountValueLoc = By.xpath(String.format("(//*[contains(text(),'%s')]/ancestor::fdc-accordion-panel//*[contains(@class,'light ta-end')])[3]", LocaleWeb.OverviewPage.lastStatementTitle));
    public static By lastStatementAccordionLastPaymentAmountValueLoc = By.xpath(String.format("(//*[contains(text(),'%s')]/ancestor::fdc-accordion-panel//*[contains(@class,'light ta-end')])[2]", LocaleWeb.OverviewPage.lastStatementTitle));
    public static By lastStatementAccordionCreditLimitValueLoc = By.xpath(String.format("(//*[contains(text(),'%s')]/ancestor::fdc-accordion-panel//*[contains(@class,'light ta-end')])[5]", LocaleWeb.OverviewPage.lastStatementTitle));

    /* Locators for Interest Rates Accordion Panel on Overview page */
    public static By interestRateAccLoc = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.interestRateAccordionTitle));
    public static By interestRateAccExpandedViewLoc = By.xpath(String.format("//*[contains(@class,'expanded trigger-compact')]//*[contains(text(),\"%s\")]", LocaleWeb.OverviewPage.interestRateAccordionTitle));
    public static By interestRateAccCollapsedViewLoc = By.xpath(String.format("//*[contains(@class,'accordion-trigger')]//*[contains(text(),\"%s\")]", LocaleWeb.OverviewPage.interestRateAccordionTitle));
    public static By interestRateAccPanelPurchasesLabelLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()=\"%s\"]", LocaleWeb.OverviewPage.interestRateAccordionPanelPurchasesLabel));
    public static By interestRateAccPanelCashAdvancesLabelLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.interestRateAccordionPanelCashAdvancesLabel));
    public static By interestRateAccPanelBalanceTransfersLabelLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.interestRateAccordionPanelBalanceTransfersLabel));
    public static By interestRateAccPanelInterestRateValueLoc = By.xpath(String.format("//*[@class='accordion-value']"));
    public static String regexInterestRate = "[0-9]{1}.[0-9]{2}%|[0-9]{2}.[0-9]{2}%";
    public static String regexInterestRateNegative = "[-0-9]{1}.[0-9]{2}%";

    /* Locators for Current Balance Tool tip on Overview page */
    public static By popoverCurrentBalanceToolTipLoc = By.xpath(String.format("//fdc-popover[starts-with(@id,'credit-card-balance-due-popover')]"));
    public static By popoverCurrentBalanceBodyContentToolTipLoc = By.xpath(String.format("//div[contains(@id,'credit-card-balance-due-popover')]"));
    public static By popoverCurrentBalanceCloseBtnId = By.xpath(String.format("//fdc-popover[contains(@id,'credit-card-balance-due-popover')]"));

    /* Locators for Available Credit Tool tip on Overview page */
    public static By popoverAvailableCreditToolTipLoc = By.xpath(String.format("//fdc-popover[starts-with(@id,'credit-card-available-credit-popover')]"));
    public static By popoverAvailableCreditBodyContentToolTipLoc = By.xpath(String.format("//div[contains(@id,'credit-card-available-credit-popover')]"));
    public static By popoverAvailableCreditCloseBtnId = By.xpath(String.format("//fdc-popover[contains(@id,'credit-card-available-credit-popover')]"));

    /* Download Transaction Screen */
    public static By downloadYourStatementBtn = By.xpath("//fdc-link[@icon='download']/a");
    public static By downloadYourStatementFromTransactions = By.xpath("//*[starts-with(@id,'download-link')]");
    public static By downloadYourStatementBtnOnModalPage = By.id("tx-download-submit");
    private static By downloadYourStatementLastDownloadLoc = By.id("last-download-date");
    private static By period = By.xpath("//*[@id='period']//select");
    private static By format = By.xpath("//*[@id='format']//select");
    private static By downloadYourStatementPage = By.xpath("//*[contains(@class, 'modal active')]");
    private static By downloadYourStatementPageCardDesc = By.id("card-desc");
    private static String regexCardDesc = "^([A-Za-zÀ-ÿ].+)([0-9]{4})$";
    private static By downloadStatementModalTitle = By.id("transaction-details-modal-title");
    private static By downloadStatementModalBodyDes = By.id("download-desc");
    private static By downloadStatementCloseBtn = By.id("tx-download-cancel");
    private static By downloadStatementSelectTransaction = By.xpath(String.format("(//*[contains(@class,'error-message error has-error')])[1]"));
    private static By downloadStatementSelectSoftware = By.xpath(String.format("(//*[contains(@class,'error-message error has-error')])[2]"));

    private static By periodLendingAccount = By.xpath("//*[@id='ln-period']//select");
    private static By formatLendingAccount = By.xpath("//*[@id='ln-format']//select");
    private static By downloadStatementCloseBtnOnModalOfLendingAccount = By.id("ln-tx-download-cancel");
    public static By downloadYourStatementBtnOnModalPageOfLendingAccount = By.id("ln-tx-download-submit");
    public static By downloadYourStatementBtnOfLendingAccount = By.xpath("//fdc-link[contains(@id,'download-link')]");
    public static By downloadYourStatementFromTransactionsOfLendingAccount = By.xpath(String.format("//*[starts-with(@id,'download-link')]/a"));
    public static By downloadYourStatementAccountNameAndText = By.xpath(String.format(".//*[contains(@class,'fdc-title2')]"));

    /* Locators for USD CreditCard balance and limit */
    public static By balancesBy = By.xpath("//fdc-card//*[@class='flex balance']");
    public static By creditLimitBy = By.xpath("//fdc-card//*[contains(@class,'flex fdc-body1 mb-12px')]");
    public static By minimumPaymentBy = By.xpath("//fdc-card//*[@class='flex fdc-body1 cred-limit-min-pay ai-baseline']//*[@class='medium']");

    public static By accordionLocator = By.xpath(String.format("//fdc-accordion-panel//*[contains(text(),'%s')]/parent::node()/parent::node()", LocaleWeb.Accordion.thisMonthStatement));
    public static By accordionBody = By.xpath(".//*[@class='panel-content']");
    public static By accordionButton = By.xpath(".//button[@role='tab']");
    public static By accordionBalanceStatementAmt = By.xpath(".//span[contains(@class,'fdc-body2 slate')]");

    public static By allTransactionsInUS = By.xpath("//div[@class='fdc-body1 mb-24p']");
    public static By creditCardType = By.xpath("//*[@id='account-details-page-title']");
    public static By creditCardNumber = By.xpath("//*[@id='account-details-page-subtitle']");
    public static By overviewTab = By.xpath("//li[starts-with(@id,'overview-tab')]/span");
    public String creditCardTypeNumberModal = "";
    public String selectedAccount = "";

    // locators for filters
    public static By filterButtonBy = By.xpath("//fdc-filter//button//span[contains(@class, 'content-span')]");
    public static By transactionFilterLoc = By.xpath(String.format("//*[text() = '%s']", LocaleWeb.OverviewPage.transactionFilterLoc));
    public static InputLocatorProvider filterModalTextBoxBy = new InputLocatorProvider("cc-txn-filter", By.xpath("//fdc-filter-options-modal"));
    public static By filterModalApplyBy = By.xpath("(//fdc-filter-options-modal//fdc-button)[2]//span[contains(@class, 'content-span')]");
    public By applyFilterBtn = By.xpath(String.format("//*[contains(@class, 'side-sheet-modal-contents')]//fdc-button//button//*[contains(text(), '%s')]", LocaleWeb.ViewStatements.filterButton));
    public By resetFilterBtn = By.xpath("//h2[@id='sidesheet-header']/following::button[contains(@class,'tertiary')]");
    public By statementYear = By.xpath("(//label[contains(@class,'fdc-body1 radio')])");
    public By closeFilterBtn = By.id("side-sheet-modal-close-icon");
    public static final By overviewErrorMsgLine1Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.overviewPageErrorBanner1));
    private static final By overviewErrorMsgLine2Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.overviewPageErrorBanner2));
    private static final By overviewErrorMsgLine3Xpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountDetails.overviewPageErrorBanner3));
    public static By transactionPendingLinkDescription = By.xpath("//table[@class='table sortable']/tbody[1]//a");
    public static By transactionPendingDateDescription = By.xpath("(//table[@class='table sortable']/tbody[1]//a)[1]/ancestor::tr/td[1]");
    public static By transactionPendingLinkNameDescription = By.xpath("(//table[@class='table sortable']/tbody[1]//a)[1]/ancestor::tr/td[2]");
    public static By transactionPendingAmountDescription = By.xpath("(//table[@class='table sortable']/tbody[1]//a)[1]/ancestor::tr/td[3]");
    public static By transactionDetailsDateDescription = By.xpath(String.format("//div[text()='%s']/parent::div/div[2]", LocaleWeb.OverviewPage.transactionDate));
    public static By transactionDetailsLinkNameDescription = By.xpath("//div[@class='slate fdc-title1 medium']");
    public static By transactionDetailsAmountDescription = By.xpath("//div[contains(@class,'light slate fdc-heading1')]/span");

    // locators for fields in transaction row
    public static By transactionPostLinkDescription = By.xpath("//table[@class='table sortable']/tbody[2]//a");
    public static By transactionPostDateDescription = By.xpath("(//table[@class='table sortable']/tbody[2]//a)[1]/ancestor::tr/td[1]");
    public static By transactionPostLinkNameDescription = By.xpath("(//table[@class='table sortable']/tbody[2]//a)[1]/ancestor::tr/td[2]");
    public static By transactionPostAmountDescription = By.xpath("(//table[@class='table sortable']/tbody[2]//a)[1]/ancestor::tr/td[3]");
    public static By transactionData = By.xpath(".//td");
    public static By pendingBadge = By.xpath(".//fdc-badge");
    public static By transactionSectionHeaderLoc = By.xpath(String.format("//app-credit-card-transactions//*[contains(text(),\"%s\")]", LocaleWeb.OverviewPage.transactionSectionHeaderTxt));
    public static By creditCardTransactionDetailsParentLoc = By.xpath(String.format("//app-credit-card-transaction-details"));
    public static By creditCardTransactionDetailsBreadCrumbLoc = By.xpath(String.format(".//fdc-link[@slot='breadcrumb']//a"));
    public static By creditCardTransactionDetailsTitleLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionDetailsModal));
    public static By creditCardTransactionDetailsTrxDateLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.dateHeaderLabel));
    public static By creditCardTransactionDetailsCreditCardChargedLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.transactionCardInfo));
    public static By creditCardTransactionDetailsPostedDateLoc = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.Table.creditCardTransactionDetailsPostedDate));
    public static By creditCardTransactionDetailsContentLoc = By.xpath(String.format(".//fdc-details-page//*[contains(@class,'slate')]"));
    public static By creditCardTransactionDetailsPostedDateValueLoc = By.xpath(String.format(".//fdc-details-page//*[contains(@class,'light-grey')]"));

    //Pay Now Button
    public static By payCreditCardButtonXpath = By.xpath("//fdc-button[starts-with(@id,'account-details-pay-now-button')]//button");
    public static By payCreditCardButtonTxtXpath = By.xpath(String.format("//fdc-button[starts-with(@id,'account-details-pay-now-button')]//*[contains(text(),'%s')]", LocaleWeb.OverviewPage.buttonPayCreditCard));

    //Lending Account Details
    public static By creditLimitLabelLoc = By.xpath(String.format("//*[contains(@class,'fdc-primary')][contains(text(),'%s')]", LocaleWeb.OverviewPage.headingCreditLimit));
    public static By minimumPaymentLabelLoc = By.xpath(String.format("//*[contains(@class,'fdc-primary')][contains(text(),'%s')]", LocaleWeb.OverviewPage.headingMinimumPayment));
    public static By lastStatementAccordionPanelBalanceValueLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div/parent::div/div[contains(@class,'end')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelBalance));
    public static By lastStatementAccordionPanelLastPayAmountValueLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div/parent::div/div[contains(@class,'end')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelLastPayAmount));
    public static By lastStatementAccordionPanelLastPayDateValueLoc = By.xpath(String.format("//span[contains(text(),'%s')]/parent::div//parent::div//child::div[contains(@class,'light')][2]", LocaleWeb.OverviewPage.lastStatementAccordionPanelLastPayDate));
    public static By lastStatementAccordionPanelDownloadStatementLoc = By.xpath(String.format("//*[contains(@class,'accordion-panel expanded')]//*[text()='%s']", LocaleWeb.OverviewPage.lastStatementAccordionPanelDownloadStatement));
    public static By minimumPaymentAmountLoc = By.xpath(String.format("//div[contains(text(),'%s')]/parent::div//child::span", LocaleWeb.OverviewPage.headingMinimumPayment));
    public static By minimumPaymentDateLoc = By.xpath(String.format("//*[contains(text(),'%s')]/parent::div/parent::div/div[contains(@class,'end')]", LocaleWeb.OverviewPage.lastStatementAccordionPanelLastPayDate));
    public static By lastStatementAccordionPanelDateValueLoc = By.xpath(String.format("//fdc-accordion-panel[contains(@id,'statements')]//div[@class='fdc-row']//div[2]"));
    public static By balanceBlockOverpaidLoc = By.xpath(String.format("//*[starts-with(@id,'ln-overview-tab')]//*[contains(text(), '%s')]", LocaleWeb.OverviewPage.minimumPaymentDueDate));
    public static By balanceBlockNoDetailsLoc = By.xpath(String.format("//*[starts-with(@id,'ln-overview-tab')]//*[contains(text(),\"%s\")]", LocaleWeb.OverviewPage.balanceBlockNoDetailsText));
    public static By balanceBlockNoDetailsGetInTouchLoc = By.xpath(String.format("//*[starts-with(@id,'ln-overview-tab')]//*[contains(text(),\"%s\")]", LocaleWeb.OverviewPage.balanceBlockNoDetailsGetInTouchText));
    private static String transactionFile = "statement.csv";
    private static By minimumDueCheck = By.xpath("//span[contains(@class,'min-payment-text')]");

    //Mortgage Account Details
    public static By overviewPageNoDetailsLoc = By.xpath(String.format("//app-mortgage-account-details[@class='ng-star-inserted ion-page can-go-back']//fdc-in-page-error"));
    public static String regexAddress = "(.*, .*, \\D\\d\\D \\d\\D\\d)|(.*, .*, .*, \\D\\d\\D \\d\\D\\d)";
    public static By overviewAddressLoc = By.xpath(String.format("//div[contains(@class,'address-container')]//p"));
    public static By overviewTabParentLoc = By.xpath("//*[starts-with(@id,'mt-overview-tab')]");
    public static By overviewMortgageImgLoc = By.xpath(String.format(".//img[contains(@src,'management.svg')]"));
    public static String regexInterestRateMortgageAcc = "[0-9]{1}.[0-9]{2}% (.*)|[0-9]{2}.[0-9]{2}% (.*)";
    public String interestRate = "";
    public String nextPaymentAmount = "";
    public String pAndIAmount = "";
    public static By childOverviewFooterTextLoc = By.xpath(String.format(".//*[contains(text(),\"%s\")]", LocaleWeb.OverviewPage.allInfoCopyText));
    public static By scrollLocatorForOverview = By.xpath(String.format("//li[starts-with(@id,'mt-overview-tab')]//span"));
    public static By popoverCurrentBalanceMortgageAccCloseBtnId = By.xpath(String.format("//*[@class='close-order']//*[starts-with(@id,'acc-overview-balance-popover-mortgage')]"));

    //Your total mortgage payment accordion
    public static By yourTotalMortgagePaymentAccordionLabels = By.xpath(".//span[contains(@class,'body-3 granite')]");
    public static By yourTotalMortgagePaymentAccordionLocator = By.xpath(String.format("//*[contains(text(), '%s')]", LocaleWeb.Accordion.yourTotalMortgagePayment));
    public static By yourTotalMortgagePaymentAccordionLocatorByID = By.xpath("(//app-mortgage-account-overview//fdc-card)[2]");
    public static By yourTotalMortgagePaymentAccordionBody = By.xpath(".//app-mortgage-total-payment");
    public static By yourTotalMortgagePaymentAccordionButton = By.xpath(".//*[contains(@class,'fdc-primary slate bold')]");
    public static By yourTotalMortgagePaymentAccordionValues = By.xpath(".//span[contains(@class, 'fdc-primary slate light')]");

    //Your interest rate accordion
    public static By yourInterestRateAccordionLocator = By.xpath(String.format("//fdc-accordion-panel//*[contains(text(),\"%s\")]/parent::node()", LocaleWeb.Accordion.yourInterestRate));
    public static By yourInterestRateAccordionLocatorByID = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//*[starts-with(@id,'fdcap-mt-interest-rate')]");
    public static By yourBFRAccordionLocatorByID = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//*[starts-with(@id,'fdcap-mt-interest-rate')]//div//span[@class = 'fdc-primary slate']");
    public static By yourDOTRccordionLocatorByID = By.xpath("(//*[@class='ng-star-inserted ion-page can-go-back']//*[starts-with(@id,'fdcap-mt-interest-rate')]//div//span[starts-with(@class, 'fdc-primary slate')])[3]");
    public static By yourInterestRateAccordionBody = By.xpath(".//section");
    public static By yourInterestRateAccordionLabels = By.xpath(".//span[contains(@class,'body-3 granite')]");
    public static By yourInterestRateAccordionButton = By.xpath(".//button[@aria-expanded='true']");
    public static By yourInterestRateAccordionValues = By.xpath(".//span[contains(@class,'fdc-primary slate light')]");
    public static By popoverRateBuyDownToolTipMortgageAccLoc = By.id("mt-buydown-popover");
    public static By popoverRateBuyDownBodyContentToolTipMortgageAccLoc = By.id("mt-buydown-popover-c-popover-content");
    public static By popoverRateBuyDownMortgageAccCloseBtnId = By.id("mt-buydown-popover-c-popover-close-btn");

    //Mortgage Insurance accordion
    public static By mortgageInsuranceAccordionLocator = By.xpath(String.format("//fdc-accordion-panel//*[contains(text(),\"%s\")]/parent::node()", LocaleWeb.Accordion.mortgageInsurance));
    public static By mortgageInsuranceAccordionLocatorByID = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//*[starts-with(@id,'fdcap-mt-mortgage-insurance')]");
    public static By mortgageInsuranceAccordionBody = By.xpath("");
    public static By mortgageInsuranceAccordionButton = By.xpath(".//button[@type='button']");
    public static By mortgageInsuranceAccordionLabels = By.xpath(".//span[contains(@class,'body-3 granite')]");
    public static By mortgageInsuranceAccordionValues = By.xpath(".//span[contains(@class,'fdc-primary slate light')]");
    public static By mortgageInsuranceAccordionLinkLocator = By.xpath(String.format("//span[normalize-space(text())='%s']",LocaleWeb.AccountDetails.gciLink));

    //Additional Info accordion
    public static By additionalInfoAccordionLocator = By.xpath(String.format("//fdc-accordion-panel//*[contains(text(),\"%s\")]/parent::node()", LocaleWeb.Accordion.additionalInfo));
    public static By additionalInfoAccordionLocatorByID = By.xpath("//*[@class='ng-star-inserted ion-page can-go-back']//*[starts-with(@id,'fdcap-mt-additional-details')]");
    public static By additionalInfoAccordionBody = By.xpath(".//*[@class='panel-content']");
    public static By additionalInfoAccordionButton = By.xpath(".//button[@type='button']");
    public static By additionalInfoAccordionLabels = By.xpath(".//span[contains(@class,'body-3 granite')]");
    public static By additionalInfoAccordionValues = By.xpath(".//span[contains(@class,'fdc-primary slate light')]");
    public static By popoverUpdatedAmortizationDateToolTipMortgageAccLoc = By.xpath(String.format("//*[starts-with(@id,'acc-overview-projected-amortization-popover-mortgage')]/ancestor::fdc-popover"));
    public static By popoverUpdatedAmortizationDateBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[@class='popover-content'][starts-with(@id,'acc-overview-projected-amortization-popover-mortgage')]"));    public static By popoverUpdatedAmortizationDateMortgageAccCloseBtnId = By.xpath(String.format("//*[@class='close-order']//*[starts-with(@id,'acc-overview-projected-amortization-popover-mortgage')]"));
    public static By popoverMortgageCashAccountBalanceToolTipMortgageAccLoc = By.xpath(String.format("//*[starts-with(@id,'acc-overview-mortgage-cash-account')]/ancestor::fdc-popover"));
    public static By popoverMortgageCashAccountBalanceBodyContentToolTipMortgageAccLoc = By.xpath(String.format("//*[@class='popover-content'][starts-with(@id,'acc-overview-mortgage-cash-account')]"));
    public static By popoverMortgageCashAccountBalanceMortgageAccCloseBtnId = By.xpath(String.format("//*[@class='close-order']//*[starts-with(@id,'acc-overview-mortgage-cash-account')]"));
    private static By billPaymentLinkOnOverviewPageXpath = By.xpath(String.format("//app-bill-pay-quick-link//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.BillPayments.labelPayBill));
    private static By eTransferLinkOnOverviewPageXpath = By.xpath(String.format("//app-etransfer-quick-link//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.SubHeader.labelInteracETransfer));
    private static By accountTransfersLinkOnOverviewPageXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.AccountTransfers.transfersLink));

    // Mortgage Payments tab
    private static By tabPaymentsBy = By.xpath(String.format("//li[starts-with(@id,'mt-payments-tab')]"));
    private static By paymentsTitleBy = By.xpath("//li[starts-with(@id,'mt-payments-tab')]/span");
    private static By mortgagePaymentsParent = By.xpath("//*[contains(@id,'mortgage-payments-prepayments-card-container')]");
    private static By mortgagePaymentsTitle = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.paymentsTab.mortgagePrePaymentsLabel));
    private static By amountPrepaidThisYearLabel = By.xpath("//*[contains(@id,'mortgage-payments-prepayments-amount-prepaid-label')]");
    private static By lastLumpSumPaymentLabel = By.xpath("//*[contains(@id,'mortgage-payments-prepayments-lump-sum-label')]");
    private static By lastPaymentIncreaseLabel = By.xpath("//*[contains(@id,'mortgage-payments-prepayments-payment-increase-label')]");

    private static By amountPrepaidThisYearValue = By.xpath(".//*[contains(@id,'mortgage-payments-prepayments-amount-prepaid-value')]");
    private static By lastLumpSumPaymentValue = By.xpath(".//*[contains(@id,'mortgage-payments-prepayments-lump-sum-value')]");
    private static By lastPaymentIncreaseValue = By.xpath(".//*[contains(@id,'mortgage-payments-prepayments-payment-increase-value')]");
    private static By paymentSkippedPaymentsParent = By.xpath("//*[contains(@id,'mortgage-payments-skipped-payments-card-container')]");
    private static By paymentSkippedPaymentsTitle = By.xpath(String.format(".//*[contains(text(),'%s')]", LocaleWeb.paymentsTab.skippedPaymentLabel));
    private static By amountSkippedThisYearLabel = By.xpath(".//*[contains(@id,'mortgage-payments-skipped-payments-amount-skipped-label')]");
    private static By lastSkippedPaymentLabel = By.xpath(".//*[contains(@id,'mortgage-payments-skipped-payments-last-skipped-label')]");
    private static By amountSkippedThisYearValue = By.xpath(".//*[contains(@id,'mortgage-payments-skipped-payments-amount-skipped-value')]");
    private static By lastSkippedPaymentValue = By.xpath(".//*[contains(@id,'mortgage-payments-skipped-payments-last-skipped-value')]");

    //Annual Summary tab
    private static By tabAnnualSummaryBy = By.xpath("//li[starts-with(@id,'mt-annual-mortgage-tab')]");
    private static By annualSummaryTitleBy = By.xpath("//app-annual-mortgage");

    //Property Tax Account tab
    private static By tabPropertyTaxAccountBy = By.xpath("//li[starts-with(@id,'mt-property-tax-tab')]");
    private static By propertyTaxAccountTitleBy = By.xpath("//app-property-tax");

    @Override
    public void verifyLockYourCardTxtOnOverviewTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cardStatusXpath, AutomationData.WAIT_TIME_30S);
        WebElement cardSt = findElementBy(cardStatusXpath);
        Assert.assertTrue(cardSt.getText().contains(LocaleWeb.ManageCard.lckYourCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", cardSt.getText(), LocaleWeb.ManageCard.lckYourCard));
    }

    @Override
    public void verifyUnLockYourCardTxtOnOverviewTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cardStatusXpath, AutomationData.WAIT_TIME_30S);
        WebElement cardSt = findElementBy(cardStatusXpath);
        Assert.assertTrue(cardSt.getText().contains(LocaleWeb.ManageCard.unLckYourCard), String.format(
                "Actual Text '%s' does not contain expected Text '%s'", cardSt.getText(), LocaleWeb.ManageCard.unLckYourCard));
    }

    @Override
    public void waitForCreditCardOverviewTabToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(creditOverviewScreenXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.ManageCard.manageCardHubOverviewPageTitle);
    }

    @Override
    public void verifyCreditCardImageToLoad() throws Exception {
        waitForElementToPresentAndDisplayed(creditCardImageXpath, AutomationData.WAIT_TIME_60S);
    }

    @Override
    public void verifyCreditCardImageText() throws Exception {
        waitForElementToPresentAndDisplayed(creditCardImageTextXpath, AutomationData.WAIT_TIME_60S);
        WebElement crdtCardImg = findElementBy(creditCardImageTextXpath);
        String actualCreditText = crdtCardImg.getText();
        String expectedTxt = "···· " + getLast4Characters(testData.getLinkedCardNumberToClick());
        Assert.assertEquals(actualCreditText, expectedTxt, String.format(
                "Actual Text '%s' does not contain expected Text '%s'", actualCreditText, expectedTxt));
    }

    @Override
    public void verifyLockedCardImage() throws Exception {
        if (AutomationData.isCreditCardVI(AutomationData.getLinkedCardNumberToClick())) {
            waitForElementToPresentAndDisplayed(verticalLockedCardImageXpath, AutomationData.WAIT_TIME_60S);
            Assert.assertTrue(isElementExists(verticalLockedCardImageXpath), "Vertical Locked Card Image Expected for VISA on the Overview Page but not seen");
        } else {
            waitForElementToPresentAndDisplayed(horizontalLockedCardImageXpath, AutomationData.WAIT_TIME_60S);
            Assert.assertTrue(isElementExists(horizontalLockedCardImageXpath), "Horizontal Locked Card Image Expected for MasterCard on the Overview Page but not seen");
        }
    }

    @Override
    public void unLockYourCardIfInLockedStatusFromOverviewTab() throws Exception {
        if (lockedCardStatusFromOverviewTab()) {
            Logger.logComment(String.format("Unlocking your Card on Overview Tab as it was Locked"));
            overviewPage.clickOnUnLockYourCard();
            manageCard.unLockYourCardFromManageCard();
            manageCard.verifyUnLockedCardBanner();
        }
    }

    @Override
    public void clickOnLockYourCard() throws Exception {
        waitForElementToPresentAndDisplayed(lckCardXpath, AutomationData.WAIT_TIME_30S);
        common.verifyTextByContainText(LocaleWeb.ManageCard.lckYourCard);
        findElementBy(cardStatusXpath).click();
    }

    @Override
    public void clickOnUnLockYourCard() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cardStatusXpath, AutomationData.WAIT_TIME_60S);
        common.verifyTextByContainText(LocaleWeb.ManageCard.unLckYourCard);
        findElementBy(cardStatusXpath).click();
    }

    @Override
    public void verifyOverviewUnLockedToggle() throws Exception {
        WebElement toggleStatus = findElementBy(overviewLckUnlckToggleXpath);
        String checkStatus = toggleStatus.getAttribute("class").toLowerCase();
        Logger.logComment(String.format("Verifying Toggle Checked attribute status '%s' is NULL", checkStatus));
        Assert.assertFalse(checkStatus.contains("active"), String.format(
                "Lock/UnLock Toggle checked Attribute is expected to be not active. Actual status: '%s'", checkStatus));
    }

    @Override
    public void verifyOverviewLockedToggle() throws Exception {
        WebElement toggleStatus = findElementBy(overviewLckUnlckToggleXpath);
        String checkStatus = toggleStatus.getAttribute("class").toLowerCase();
        Logger.logComment("Verifying Toggle Checked attribute status not NULL");
        Assert.assertTrue(checkStatus.contains("active"), String.format(
                "Lock/UnLock Toggle status '%s' does not match not Active Status", checkStatus));
    }

    @Override
    public boolean lockedCardStatusFromOverviewTab() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(cardStatusXpath, AutomationData.WAIT_TIME_60S);
        WebElement cardStatusMsg = findElementBy(cardStatusXpath);
        Logger.logStep(String.format("Card Status on Overview Tab: '%s'", cardStatusMsg.getText()));
        if (cardStatusMsg.getText().equals(LocaleWeb.ManageCard.unLckYourCard)) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void verifyAndClickOnReplaceCardQuickLinkFromOverviewTab() throws Exception {
        Logger.logComment("Verifying and Clicking on the Replace Card Quick Link");
        waitForElementToPresentAndDisplayed(replaceLostStolenQuickLinkXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(replaceLostStolenQuickLinkXpath).click();
    }

    @Override
    public void getAndVerifyCardNameFromPageHeaderForVisaCard() throws Exception {
        accountDetails.getAndVerifyCardNameByExpectedLocatorAndExpectedText(accountNameHeaderLoc, LocaleWeb.AccountSummary.creditCardVisaCard);
    }

    @Override
    public void getAndVerifyCardNameFromPageHeaderForMasterCard() throws Exception {
        accountDetails.getAndVerifyCardNameByExpectedLocatorAndExpectedText(accountNameHeaderLoc, LocaleWeb.AccountSummary.creditCardMasterCard);
    }

    @Override
    public void getAndVerifyCardNameFromPageHeaderForDinnersClubCard() throws Exception {
        accountDetails.getAndVerifyCardNameByExpectedLocatorAndExpectedText(accountNameHeaderLoc, LocaleWeb.AccountSummary.creditCardDinnersClubCard);
    }

    @Override
    public void getAndVerifyCardAccountNumberFromPageHeaderForVisaCard() throws Exception {
        accountDetails.getAndVerifyAccountNumberByExpectedLocatorAndRegex(accountNumberHeaderLoc, regexPageHeaderAccountNumber);
    }

    @Override
    public void getAndVerifyCardAccountNumberFromPageHeaderForMasterCard() throws Exception {
        accountDetails.getAndVerifyAccountNumberByExpectedLocatorAndRegex(accountNumberHeaderLoc, regexPageHeaderAccountNumber);
    }

    @Override
    public void getAndVerifyCardAccountNumberFromPageHeaderForDinnersClubCard() throws Exception {
        accountDetails.getAndVerifyAccountNumberByExpectedLocatorAndRegex(accountNumberHeaderLoc, regexPageHeaderAccountNumber);
    }

    @Override
    public void isQuickLinksHeadingExists() throws Exception {
        WebElement elm = findElementBy(quickLinkHeadingLoc);
        scrollToElement(elm);
        if (elm.getText().trim().equals(LocaleWeb.OverviewPage.quicklinks)) {
            Logger.logComment("Quick Link Heading is available on Account Details page");
        } else {
            Logger.logComment(String.format("Quick Links Heading '%s' is not available or locator has been changed", elm.getText().trim()));
            Assert.fail("Quick Links Heading is not available or locator has been changed");
        }
    }


    @Override
    public void verifyAmountFormatOnBalanceBlock() throws Exception {
        Logger.logAction("Verifying Amount field value on Balance Block under Overview Tab");
        List<WebElement> ls = new ArrayList<>();
        ls.addAll(findElementsBy(balanceBlockAmt));
        verifyAmountFormat(ls);
    }

    @Override
    public void verifyAmountFormatOnLastStatementAccordion() throws Exception {
        Logger.logAction("Verifying Amount field value on Last Statement Accordion under Overview Tab");
        List<WebElement> ls = new ArrayList<>();
        ls.add(findElementByAndTime(lastStatementAccordionLastPaymentAmountValueLoc, AutomationData.WAIT_TIME_20S));
        ls.add(findElementByAndTime(lastStatementAccordionTotalBalnaceAmountValueLoc, AutomationData.WAIT_TIME_20S));
        ls.add(findElementByAndTime(lastStatementAccordionCreditLimitValueLoc, AutomationData.WAIT_TIME_20S));
        verifyAmountFormat(ls);
    }

    @Override
    public void verifyAmountFormatOfMinPayAmt() throws Exception {
        Logger.logAction("Verifying Amount field value Minimum Payment Amount under Overview Tab");
        WebElement elm = findElementBy(balanceBlockMinPayAmt);
        String amount = elm.getText();
        boolean isAmountFormat = common.isAmountFormatValid(amount);
        if (isAmountFormat) {
            Logger.logComment(String.format("Amount Format '%s' is as per Data Dictionary on Overview page", amount));
        } else {
            Logger.logComment(String.format("Amount Format '%s' is not as per Data Dictionary on Overview page", amount));
            Assert.fail();
        }
    }

    @Override
    public void verifyBalanceBlockOnOverviewTab() throws Exception {
        Logger.logAction("Verifying the Balance Block under Overview Tab on Account Details page");
        verifyFullDateFormat();
        verifyAllHeadingsOfBalanceBlock();
        verifyCurrentBalancePopOverToolTip();
        verifyAvailableCreditPopOverToolTip();
    }

    @Override
    public void verifyFullDateFormat() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Balance Block of Overview Tab on Account Details page");
        WebElement elm = findElementBy(minimumPaymentDate);
        String strDate = elm.getText();
        if (isPatternMatchesForDate(strDate)) {
            Logger.logComment(String.format("Date format is valid: '%s'", strDate));
        } else {
            Assert.fail(String.format("Date format is not valid as specified pattern '%s'", strDate));
        }
    }

    @Override
    public void verifyAllHeadingsOfBalanceBlock() throws Exception {
        Logger.logAction("Verifying each Heading under Balance Block of Overview Tab on Account Details page");
        waitForElementToLoadBy(currentBalanceUnderBalanceBlock, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(availableCreditUnderBalanceBlock, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(creditLimitUnderBalanceBlock, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(minimumPaymentUnderBalanceBlock, AutomationData.WAIT_TIME_10S);
        Logger.logComment("Verify, if Minimum due is not $0.00 then check for pay credit card button");
        String balance = findElementBy(minimumDueCheck).getText().replaceAll("\\D", "");
        String cardNumber = (String) AutomationData.getLoginCardDetails().get(AutomationData.Key.card);
        String cardType = testData.verifyCardNumberAndGetType(cardNumber);
        if (!balance.equals("000")) {
            if (!cardType.equals("CreditCard"))
                waitForElementToLoadBy(payCreditCardButtonUnderBalanceBlock, AutomationData.WAIT_TIME_10S);
        }
    }

    @Override
    public void verifyCurrentBalancePopOverToolTip() throws Exception {
        Logger.logAction("Validating Current Balance Popover tooltip with all tooltip scenarios");
        Tooltip myTooltip = new Tooltip(popoverCurrentBalanceToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverCurrentBalanceBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        Logger.logComment(String.format("PopOver body text '%s'", bodyText));
        assertTrue(bodyText.contains(LocaleWeb.OverviewPage.popoverBodyCurrentBalance), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverCurrentBalanceBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverCurrentBalanceCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverCurrentBalanceBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }

    @Override
    public void verifyAvailableCreditPopOverToolTip() throws Exception {
        Logger.logAction("Validating Available Credit Popover tooltip with all tooltip scenarios");
        Tooltip myTooltip = new Tooltip(popoverAvailableCreditToolTipLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverAvailableCreditBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.popoverBodyAvailableCredit), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverAvailableCreditBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverAvailableCreditCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverAvailableCreditBodyContentToolTipLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");
    }

    @Override
    public void isLastStatementAccordionExpanded() throws Exception {
        try {
            WebElement elm = findElementBy(lastStatementAccordionExpandedLoc);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Last Statement Accordion is Expanded");
            }
        } catch (Exception e) {
            Logger.logComment("Last Statement Accordion is not Expanded by default or Locator has changed");
        }
    }

    @Override
    public void verifyLastStatementAccordionTitle() throws Exception {
        WebElement elm = findElementBy(lastStatementAccordionExpandedLoc);
        scrollToElement(elm);
        String sActualText = elm.getText();
        if (sActualText.contains(LocaleWeb.OverviewPage.lastStatementTitle)) {
            Logger.logComment(String.format("Actualtext '%s' matched with Expectedtext '%s'", sActualText, LocaleWeb.OverviewPage.lastStatementTitle));
        } else {
            Assert.fail(String.format("Actualtext '%s' did not match with Expectedtext '%s'", sActualText, LocaleWeb.OverviewPage.lastStatementTitle));
        }
    }

    @Override
    public void verifyAllLabelsOfLastStatementAccordionPanel() throws Exception {
        Logger.logAction("Verifying each Label under Last Statement Accordion Panel of Overview Tab on Account Details page");
        waitForElementToLoadBy(lastStatementAccordionPanelDateLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelBalanceLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelLastPayAmountLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelLastPayDateLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelCreditLimitLoc, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyDateFormatUnderLastStatementPanel() throws Exception {
        Logger.logAction("Validating the Date format based on provided pattern under Last Statement");
        List<WebElement> ls = findElementsBy(lastStatementAccordionDateValueLoc);
        if (ls.size() > 0) {
            Logger.logComment(String.format("One or more Dates available"));
            for (int i = 0; i < ls.size(); i++) {
                String strDate = ls.get(i).getText();
                if (strDate.contains(LocaleWeb.OverviewPage.valueUnavailable) || isPatternMatchesForDate(strDate)) {
                    Logger.logComment(String.format("Date format is valid: '%s'", strDate));
                } else {
                    Assert.fail(String.format("Date format is not valid as specified pattern '%s'", strDate));
                }
            }
        }
    }

    @Override
    public void isInterestRateAccordionExpanded() throws Exception {
        try {
            WebElement elm = findElementByAndTime(interestRateAccExpandedViewLoc, AutomationData.WAIT_TIME_20S);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Interest Rate Accordion is Expanded");
            }
        } catch (Exception e) {
            Logger.logComment("Interest Rate Accordion is not Expanded or Locator has changed");
            Assert.fail("Interest Rate Accordion is not Expanded or Locator has changed");
        }
    }

    @Override
    public void clickOnInterestRateAccordion() throws Exception {
        Logger.logAction("Clicking on Interest Rate tile on Overview page");
        WebElement elm = findElementByAndTime(interestRateAccLoc, AutomationData.WAIT_TIME_20S);
        //scrollToElement(elm);
        elm.click();
    }

    @Override
    public void isInterestRateAccordionCollapsed() throws Exception {
        try {
            WebElement elm = findElementBy(interestRateAccCollapsedViewLoc);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Interest Rate Accordion is Collapsed");
            }
        } catch (Exception e) {
            Logger.logComment("Interest Rate Accordion is not Collapsed by default or Locator has changed");
            Assert.fail("Interest Rate Accordion is not Collapsed by default or Locator has changed");
        }
    }

    @Override
    public void verifyAllLabelsOfInterestRateAccordionPanel() throws Exception {
        Logger.logAction("Verifying each Label under Interest Rate Accordion Panel of Overview Tab on Account Details page");
        waitForElementToLoadBy(interestRateAccPanelBalanceTransfersLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(interestRateAccPanelCashAdvancesLabelLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(interestRateAccPanelPurchasesLabelLoc, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyInterestRateFormat() throws Exception {
        Logger.logAction("Validating the Interest Rate format based on provided pattern");
        List<WebElement> ls = findElementsBy(interestRateAccPanelInterestRateValueLoc);
        if (ls.size() > 0) {
            Logger.logComment(String.format("One or more Interest rates available"));
            for (int i = 0; i < ls.size(); i++) {
                String strInterestRate = ls.get(i).getText();
                Boolean isInterestRate = isPatternMatches(strInterestRate, regexInterestRate);
                if (strInterestRate.contains(LocaleWeb.OverviewPage.valueUnavailable) || isInterestRate) {
                    Logger.logComment(String.format("Interest Rate '%s' is as per Data Dictionary on Overview page", strInterestRate));
                } else {
                    Logger.logComment(String.format("Interest Rate '%s' is not as per Data Dictionary on Overview page", strInterestRate));
                    Assert.fail();
                }
            }
        }
    }


    @Override
    public void isInterestRateAccordionAvailable() throws Exception {
        try {
            WebElement elm = findElementBy(interestRateAccLoc);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logComment("Interest Rate Accordion is available for pre-paid Master Credit Card");
                Assert.fail("Interest Rate Accordion should not available for Pre-Paid Master Credit Card");
            }
        } catch (Exception e) {
            Logger.logComment("Interest Rate Accordion is not available for Pre-paid hence meeting the requirements");
        }
    }

    @Override
    public void goToDownloadStatementScreen() throws Exception {
        scrollToElement(downloadYourStatementBtn);
        common.scrollAndClickElement(downloadYourStatementBtn);
    }

    @Override
    public void goToDownloadStatementScreenFromTransactions() throws Exception {
        Logger.logAction("Click on Download Link under Transactions Section");
        scrollToElement(downloadYourStatementFromTransactions);
        WebElement downloadLastStatementBtn = findElementByAndTime(downloadYourStatementFromTransactions, AutomationData.WAIT_TIME_20S);
        scrollToElement(downloadLastStatementBtn);
        Thread.sleep(1000);
        downloadLastStatementBtn.click();
    }


    @Override
    public void verifyUserIsInDownloadStatementScreen() throws Exception {
        Logger.logAction("Verifying user is on download your statement page");
        Thread.sleep(1000);
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        String downloadStatTitle = downloadStatementPageModal.getModalTileOrBodyText(downloadStatementModalTitle, AutomationData.WAIT_TIME_10S);
        assertTrue(downloadStatTitle.trim().equals(LocaleWeb.OverviewPage.downloadYourStatTitle), " Check if Download Your Statement window title is the proper one!");
    }

    @Override
    public void verifyCardDescriptionOnDownloadStatementModal() throws Exception {
        Logger.logAction("Verifying Card description on download your statement page");
        verifyValueByExpectedLocatorAndRegex(downloadYourStatementPageCardDesc, regexCardDesc);
    }

    @Override
    public void verifyDownloadTransactionsInCSVFormat() throws Exception {
        Logger.logAction("Downloading the transaction in csv format on download your statement page");
        WebElement myPeriodDropDown = findElementByAndTime(period, AutomationData.WAIT_TIME_5S);
        Select selectMenu = new Select(myPeriodDropDown);
        selectMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadPeriodOfYourLastStatement);

        WebElement myFormatDropDown = findElementByAndTime(format, AutomationData.WAIT_TIME_5S);
        Select selectFormatMenu = new Select(myFormatDropDown);
        selectFormatMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadFormatOfStatement);

        clickDownloadTrxBtn();
    }

    @Override
    public void verifyLastDownloadDate() throws Exception {
        Logger.logAction("Verifying the Last Download Date on download your statement page");
        WebElement elm = findElementByAndTime(downloadYourStatementLastDownloadLoc, AutomationData.WAIT_TIME_5S);
        String actualText = replaceNBSP(elm.getText());
        assertTrue(actualText.contains(String.format(LocaleWeb.OverviewPage.downloadLastStatementTxt,
                        common.getLocalDateNow())),
                String.format("Last download date do not match actual (%s) expected (%s)", actualText,
                        String.format(LocaleWeb.OverviewPage.downloadLastStatementTxt,
                                common.getLocalDateNow())));
    }

    @Override
    public void verifyLastDownloadDatePresence() throws Exception {
        try {
            WebElement elm = findDisplayedElementFromElementsByAndTime(downloadYourStatementLastDownloadLoc, AutomationData.WAIT_TIME_10S);
            scrollToElement(elm);
            if (elm.isDisplayed()) {
                Logger.logWarning("Last Download Date is present on Download Statement Page");
                Assert.fail("Last Download Date is present on Download Statement Page");
            }
        } catch (Exception e) {
            Logger.logComment("Last Download Date is NOT present on Download Statement Page hence meeting the requirements");
        }
    }

    @Override
    public void verifyModalDescriptionOnDownloadStatementModal() throws Exception {
        Logger.logAction("Verifying the Modal Description on download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        String downloadStatBodyDesc = downloadStatementPageModal.getModalTileOrBodyText(downloadStatementModalBodyDes, AutomationData.WAIT_TIME_10S);
        assertTrue(downloadStatBodyDesc.trim().equals(LocaleWeb.OverviewPage.downloadYourStatBodyDesc), " Check if Download Your Statement window Body is the proper one!");
    }

    @Override
    public void verifyLabelsOnDownloadStatementModal() throws Exception {
        Logger.logAction("Verifying all the labels on download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadSelectTransactionsLabelTxt, AutomationData.WAIT_TIME_10S);
        downloadStatementPageModal.verifyModalContainsTxtByPassedText(LocaleWeb.OverviewPage.downloadDownloadFormatLabelTxt, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void clickAndCloseModalPage() throws Exception {
        Logger.logAction("Closing the download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        downloadStatementPageModal.clickOnModalCloseBtn(downloadStatementCloseBtn, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyModalPageIsClosed() throws Exception {
        Logger.logAction("Verifying download your statement page is closed");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        downloadStatementPageModal.verifyModalIsClosed(AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void clickDownloadTrxBtn() throws Exception {
        Logger.logAction("Click to download the transactions on Download statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        WebElement elm = downloadStatementPageModal.getElementFromModal(downloadYourStatementBtnOnModalPage, AutomationData.WAIT_TIME_10S);
        scrollToElement(elm);
        elm.click();
    }

    @Override
    public void verifyRequiredFieldValidationOnDownloadStatementModalForCreditCard() throws Exception {
        Logger.logAction("Verifying the rquired field validation on Download statement page");

        WebElement myPeriodDropDown = findElementByAndTime(period, AutomationData.WAIT_TIME_5S);
        Select selectMenu = new Select(myPeriodDropDown);
        selectMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadPerfiodSelectTransactions);

        clickDownloadTrxBtn();
        verifyFormValidationForSelectTransaction();
        verifyFormValidationForDownloadFormat();
    }

    @Override
    public void selectCardWithTransactions() throws Exception {

    }

    @Override
    public void validateCreditCardTransactionTable() throws Exception {

    }

    @Override
    public void validateAndClickOnPayCreditCardButton() throws Exception {

    }

    @Override
    public void verifyFormValidationForSelectTransaction() throws Exception {
        Logger.logAction("Verifying required field validation for Select Transaction Drop down on download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        WebElement elm = downloadStatementPageModal.getElementFromModal(downloadStatementSelectTransaction, AutomationData.WAIT_TIME_10S);
        String strActualText = elm.getText();
        if (strActualText.trim().equals(LocaleWeb.OverviewPage.selectTransactionsError)) {
            Logger.logComment(String.format("Actual error '%s' matched with expected error '%s'", strActualText, LocaleWeb.OverviewPage.selectTransactionsError));
        } else {
            Logger.logWarning("Something is wrong with Required Field Validation, InlineError Text, Default DropDown Selection or Locator has changed");
            Assert.fail("Something is wrong with Required Field Validation, InlineError Text, Default DropDown Selection or Locator has changed");
        }
    }

    @Override
    public void verifyFormValidationForDownloadFormat() throws Exception {
        Logger.logAction("Verifying required field validation for Download Format Drop down on download your statement page");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        WebElement elm = downloadStatementPageModal.getElementFromModal(downloadStatementSelectSoftware, AutomationData.WAIT_TIME_10S);
        String strActualText = elm.getText();
        if (strActualText.trim().equals(LocaleWeb.OverviewPage.selectSoftwareFormatError)) {
            Logger.logComment(String.format("Actual error '%s' matched with expected error '%s'", strActualText, LocaleWeb.OverviewPage.selectSoftwareFormatError));
        } else {
            Logger.logWarning("Something is wrong with Required Field Validation, InlineError Text, Default DropDown Selection or Locator has changed");
            Assert.fail("Something is wrong with Required Field Validation, InlineError Text, Default DropDown Selection or Locator has changed");
        }
    }

    @Override
    public void clickOnCardWithNoTransactions() throws Exception {
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String card = AutomationData.getDataFromExcel("actSummary", "masterCard2");
        lr.clickLeftItemByText(AutomationData.WAIT_TIME_20S, getLast4Characters(card));
    }

    @Override
    public void validateEmptyCreditCardTransactionTable(boolean isEmpty) throws Exception {
        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        if (isEmpty) {
            assertTrue(table.isEmptyTable(false, AutomationData.WAIT_TIME_10S), "Table must be empty.");
            Logger.logAction("Table must be empty");
        } else {
            assertFalse(table.isEmptyTable(true, AutomationData.WAIT_TIME_10S), "Table is not empty.");
            Logger.logAction("Table is not empty");
        }
    }

    @Override
    public void userSelectUSCreditCard() throws Exception {
        String card = AutomationData.getDataFromExcel("actSummary", "linkedCardToSelect");
        By ccAccountPath = By.xpath(
                String.format("//app-accounts-list-group-item//span[contains(@class, 'account-number') and contains(.,'%s')]", getLast4Characters(card)));
        findElementBy(ccAccountPath).click();

    }

    @Override
    public void validateCreditCardContent() throws Exception {
        List<String> balances = new ArrayList<>();
        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1}\\sUS)$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}\\sUSD$";
        }

        List<WebElement> bal = findElementsBy(balancesBy);
        bal.forEach(balance -> {
            try {
                balances.add(replaceNBSP(balance.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        // current Balance
        assertTrue(isPatternMatches(balances.get(0), currencyPattern), "Current Balance pattern doesn't match");
        // Available credit
        assertTrue(isPatternMatches(balances.get(1), currencyPattern), "Available credit doesn't match");

        WebElement creditLimit = findElementBy(creditLimitBy);
        WebElement minimumPayment = findElementBy(minimumPaymentBy);

        assertTrue(isPatternMatches(replaceNBSP(creditLimit.getAttribute("innerText")),
                currencyPattern), "Credit Limit  doesn't match");
        assertTrue(isPatternMatches(replaceNBSP(minimumPayment.getAttribute("innerText")),
                currencyPattern), "Minimum Payment  doesn't match");

        Accordion acc = new Accordion(accordionLocator, accordionBody, accordionButton);
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (!isExpanded) {
            assertFalse(acc.isExpanded(AutomationData.WAIT_TIME_10S), "Accordion is Expanded ?");
            acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        }

        List<WebElement> accBalances = acc.getElementsFromAccordion(accordionBalanceStatementAmt, AutomationData.WAIT_TIME_3S);

        accBalances.forEach(balance -> {
            try {
                balances.add(replaceNBSP(balance.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        // current Balance
        assertTrue(isPatternMatches(balances.get(0), currencyPattern), "Current Balance accordion pattern doesn't match");
        // Last Payment Accordion
        assertTrue(isPatternMatches(balances.get(1), currencyPattern), "Last Payment Accordion pattern doesn't match");
    }

    @Override
    public void validateAllTransactionsInUSIsDisplayed() throws Exception {
        scrollToElement(allTransactionsInUS);
        WebElement allTrx = findElementByAndTime(allTransactionsInUS, AutomationData.WAIT_TIME_3S);
        assertTrue(allTrx.getAttribute("innerText").contains(LocaleWeb.AccountSummary.allTransactionsInUS),
                "check if " + LocaleWeb.AccountSummary.allTransactionsInUS + " is present ");
    }

    @Override
    public void clickOnTransactionHyperlink() throws Exception {

    }

    @Override
    public void validateLendingTransactionTable() throws Exception {
        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        // check table header
        List<String> expectedHeader = Arrays.asList(new String[]{LocaleWeb.Table.dateHeaderLabel, LocaleWeb.Table.transactionPostedDate,
                LocaleWeb.Table.descriptionHeaderLabel, LocaleWeb.Table.amountHeaderLabel});
        assertEquals(expectedHeader, table.getTableHeader(AutomationData.WAIT_TIME_3S));

        // default sorting
        table.assertDefaultSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_20S);

        // initial sorting
        table.assertInitialSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, "class",
                Table.tableSortIndAttributeAsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);
        table.assertInitialSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, "class",
                Table.tableSortIndAttributeDsc, AutomationData.WAIT_TIME_30S);

        // column sorting
        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 50, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 100, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, Table.WhatTypeSort.ASCENDING,
                "class", Table.tableSortIndAttributeAsc, 20, AutomationData.WAIT_TIME_20S);

        table.assertColumnSorting(LocaleWeb.Table.descriptionHeaderLabel, Table.WhatDataType.STRING, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.amountHeaderLabel, Table.WhatDataType.INTEGER, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 100, AutomationData.WAIT_TIME_30S);
        table.assertColumnSorting(LocaleWeb.Table.dateHeaderLabel, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 20, AutomationData.WAIT_TIME_20S);
        table.assertColumnSorting(LocaleWeb.Table.transactionPostedDate, Table.WhatDataType.DATE, Table.WhatTypeSort.DESCENDING, "class",
                Table.tableSortIndAttributeDsc, 50, AutomationData.WAIT_TIME_20S);

    }

    @Override
    public void clickLendingAccountNoTransactions() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getHomeownerLineOfCreditAccount2());
        WebElement homeownerLineOfCreditAccount2 = findElementBy(By.xpath(String.format("//*[@id='accounts-container-LOANS_AND_MORTGAGES']//*[contains(text(),'%s')]", cardPartialTxt)));
        homeownerLineOfCreditAccount2.click();
    }

    @Override
    public void validateLendingEmptyTable() throws Exception {
        Table table = new Table.Builder(GlobalsWeb.table)
                .withHeaderColumns(GlobalsWeb.tableHeader)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName(LocaleWeb.Table.descriptionHeaderLabel)
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator) // to check if table is empty
                .build();

        assertTrue(table.isEmptyTable(false, AutomationData.WAIT_TIME_10S), "Check if table is empty");
    }

    @Override
    public void verifyAllLabelsOfLastStatementAccordionPanelOfLendingAccount() throws Exception {
        Logger.logAction("Verifying each Label under Last Statement Accordion Panel of Overview Tab on Lending Account Details page");
        waitForElementToLoadBy(lastStatementAccordionPanelDateLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelBalanceLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelLastPayAmountLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelLastPayDateLoc, AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(lastStatementAccordionPanelDownloadStatementLoc, AutomationData.WAIT_TIME_10S);
    }


    @Override
    public void getListAndVerifyDateFormat(List<WebElement> ls) throws Exception {
        if (ls.size() <= 0) {
            Assert.fail("List is empty");
        }
        for (int i = 0; i < ls.size(); i++) {
            String strDate = ls.get(i).getText();
            if (strDate.contains(LocaleWeb.OverviewPage.valueUnavailable) || isPatternMatchesForDate(strDate)) {
                Logger.logComment(String.format("Date format is valid: '%s'", strDate));
            } else {
                Assert.fail(String.format("Date format is not valid as specified pattern '%s'", strDate));
            }
        }
    }

    @Override
    public void verifyAmountFormat(List<WebElement> ls) throws Exception {
        if (ls.size() <= 0) {
            Assert.fail("List is empty");
        }
        for (int i = 0; i < ls.size(); i++) {
            String amount = ls.get(i).getText().replaceAll("(USD)|(US)", "").replace("-", "");
            Logger.logComment(String.format(i + " itration Amount Format '%s' is as per Data Dictionary on Overview page", amount));
            boolean isAmountFormat = common.isAmountFormatValid(amount);
            if (isAmountFormat) {
                Logger.logComment(String.format("Amount Format '%s' is as per Data Dictionary on Overview page", amount));
            } else {
                Logger.logComment(String.format("Amount Format '%s' is not as per Data Dictionary on Overview page", amount));
                Assert.fail();
            }
        }
    }

    @Override
    public void verifyAmountFormatUnderBalanceBlockOfLendingAccount() throws Exception {
        Logger.logAction("Validating the Amount format based on provided pattern under Balance Block of Lending Accounts");
        List<WebElement> ls = new ArrayList<>();
        By parent = By.xpath(String.format("//*[starts-with(@id,'ln-overview-tab')]"));
        By child = By.xpath(String.format("//*[contains(@class,'loan-account-details')]//*[contains(text(),'$')]"));
        ls.addAll(getElementsChainedByAndTime(parent, child, AutomationData.WAIT_TIME_5S));
        verifyAmountFormat(ls);
    }

    @Override
    public void clickPersonalLoanPlanLendingAccount() throws Exception {
        Logger.logAction("click on Personal Loan Plan Account");
        LeftRail lr = new LeftRail(GlobalsWeb.leftRail, GlobalsWeb.leftRailGroup, GlobalsWeb.leftRailItems,
                GlobalsWeb.showLessDropDown, GlobalsWeb.showMoreDropDown);
        String card = AutomationData.getPersonalLoanPlanLendingAccount();

        this.selectedAccount = lr.clickAndReturnLeftItemByText(AutomationData.WAIT_TIME_20S, LocaleWeb.OverviewPage.lendingAccountName, true);
    }

    @Override
    public void goToDownloadStatementScreenOfLendingAccount() throws Exception {
        Logger.logAction("Click on Download Link for Lending Account");
        WebElement downloadLastStatementBtn = findDisplayedElementFromElementsByAndTime(downloadYourStatementBtnOfLendingAccount, AutomationData.WAIT_TIME_20S);
        scrollToElement(downloadLastStatementBtn);
        downloadLastStatementBtn.click();
    }

    @Override
    public void goToDownloadStatementScreenFromTransactionsOfLendingAccount() throws Exception {
        Logger.logAction("Click on Download Link under Transactions Section for Lending Account");
        WebElement downloadLastStatementBtn = findDisplayedElementFromElementsByAndTime(downloadYourStatementFromTransactionsOfLendingAccount, AutomationData.WAIT_TIME_20S);
        scrollToElement(downloadLastStatementBtn);
        downloadLastStatementBtn.click();
    }

    @Override
    public void clickAndCloseModalPageOfLendingAccounts() throws Exception {
        Logger.logAction("Closing the download your statement page of Lending Accounts");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        downloadStatementPageModal.clickOnModalCloseBtn(downloadStatementCloseBtnOnModalOfLendingAccount, AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void clickDownloadTrxBtnOfLendingAccounts() throws Exception {
        Logger.logAction("Click to download the transactions on Download statement page of Lending Accounts");
        Modal downloadStatementPageModal = new Modal(downloadYourStatementPage);
        WebElement elm = downloadStatementPageModal.getElementFromModal(downloadYourStatementBtnOnModalPageOfLendingAccount, AutomationData.WAIT_TIME_10S);
        scrollToElement(elm);
        elm.click();
    }

    @Override
    public void verifyRequiredFieldValidationOnDownloadStatementModalForLendingAccounts() throws Exception {
        Logger.logAction("Verifying the required field validation on Download statement page of Lending Accounts");
        WebElement myPeriodDropDown = findElementByAndTime(periodLendingAccount, AutomationData.WAIT_TIME_5S);
        Select selectMenu = new Select(myPeriodDropDown);
        selectMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadPerfiodSelectTransactions);
        clickDownloadTrxBtnOfLendingAccounts();
        verifyFormValidationForSelectTransaction();
        verifyFormValidationForDownloadFormat();
    }

    @Override
    public void verifyDownloadTransactionsInCSVFormatOfLendingAccounts() throws Exception {
        Logger.logAction("Downloading the transaction in csv format on download your statement page of Lending Account");
        WebElement myPeriodDropDown = findElementByAndTime(periodLendingAccount, AutomationData.WAIT_TIME_5S);
        Select selectMenu = new Select(myPeriodDropDown);
        selectMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadPeriodOfYourLastStatement);
        WebElement myFormatDropDown = findElementByAndTime(formatLendingAccount, AutomationData.WAIT_TIME_5S);
        Select selectFormatMenu = new Select(myFormatDropDown);
        selectFormatMenu.selectByVisibleText(LocaleWeb.OverviewPage.downloadFormatOfStatement);
        clickDownloadTrxBtnOfLendingAccounts();
    }

    @Override
    public void verifyCardInfoFormatOfLendingAccounts() throws Exception {
        Logger.logAction("Verifying the lending account name and number format on download your statement page of Lending Account");
        WebElement elm = getElementChainedByAndTime(downloadYourStatementPage, downloadYourStatementAccountNameAndText, AutomationData.WAIT_TIME_5S, true);
        assertTrue(this.selectedAccount.replace(" ", "").contains(elm.getText()), "AccountName and Number format is present on Download Statement Screen of Lending Account");
    }

    // Mortgage Accounts Detail page

    @Override
    public void selectMortgageAccount() throws Exception {
        String card = AutomationData.getFirstMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void selectMortgageAccountWithoutDetails() throws Exception {
        String card = AutomationData.getThirdMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void selectSecondMortgageAccount() throws Exception {
        String card = AutomationData.getSecondMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void selectEighthMortgageAccount() throws Exception {
        String card = AutomationData.getEighthMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void clickOnPersonalLoanPlanAccount() throws Exception {
        String cardPartialTxt = getLast4Characters(AutomationData.getPersonalLoanPlanLendingAccount());
        WebElement personalLoanPlanAccount = findElementBy(By.xpath(String.format("//*[@id='accounts-container-LOANS_AND_MORTGAGES']//*[contains(text(),'%s')]", cardPartialTxt)));
        personalLoanPlanAccount.click();
    }

    @Override
    public void selectFirstMortgageAccount() throws Exception {
        String card = AutomationData.getFirstMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void selectSeventhMortgageAccount() throws Exception {
        String card = AutomationData.getSeventhMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void selectThirdMortgageAccount() throws Exception {
        String card = AutomationData.getThirdMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void selectFourthMortgageAccount() throws Exception {
        String card = AutomationData.getFourthMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    // Mortgage Accounts Detail page Foreclouser State
    @Override
    public void selectMortgageAccountWithForeClouserState() throws Exception {
        selectFourthMortgageAccount();
    }

    // Mortgage Accounts Detail page when Updated Amortization Field is Not Available
    @Override
    public void selectMortgageAccountWhenUpdatedAmortizationFieldIsNotAvailable() throws Exception {
        String card = AutomationData.getFifthMortgageAccount();
        this.selectedAccount = card;
        accountSummary.clickOnMortgageAccountByLast4Characters(getLast4Characters(card));
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    // Mortgage Accounts Detail page for Life Insurance Claim Outstanding State
    @Override
    public void selectMortgageAccountWithLifeInsClaimOutstanding() throws Exception {
        selectThirdMortgageAccount();
    }

    // Mortgage Accounts Detail page with Property Tax and Insurance Details
    @Override
    public void selectMortgageAccountWithPropertyTaxAndInsurancePremium() throws Exception {
        selectSeventhMortgageAccount();
    }

    // Mortgage Accounts Detail page with BMO Prime Rate Interest
    @Override
    public void selectMortgageAccountWithBMOPrimeRateInterest() throws Exception {
        selectEighthMortgageAccount();
    }

    // Mortgage Accounts Detail page with BMO Prime Rate Interest
    @Override
    public void selectMortgageAccountWithJointLifeInsurance() throws Exception {
        String card = AutomationData.getSeventhMortgageAccount();
        this.selectedAccount = card;
        By mortgageAccountPath = By.xpath(
                String.format("//app-accounts-list-group-item//span[contains(@class, 'account-number') and contains(.,'%s')]", getLast4Characters(card)));
        findElementBy(mortgageAccountPath).click();
        //save clicked card
        String cardType = findElementByAndTime(accountNameHeaderLoc, AutomationData.WAIT_TIME_20S).getAttribute("innerText");
        String cardNumber = findElementByAndTime(accountNumberHeaderLoc, AutomationData.WAIT_TIME_20S).getAttribute("innerText");
        this.creditCardTypeNumberModal = LocaleWeb.AccountDetails.mortgageLabel;
    }

    @Override
    public void verifyMortgageAccountOverviewPageWithoutDetails() throws Exception {
        Logger.logAction("Validating the Overview page when no details");
        if (isElementExists(overviewPageNoDetailsLoc)) {
            waitForElementToLoadBy(overviewPageNoDetailsLoc, AutomationData.WAIT_TIME_10S);
            accountSummary.verifyTextByLocatorAndExpectedText(overviewPageNoDetailsLoc, LocaleWeb.OverviewPage.mortgageAccountNoDetailsBannerText);
        } else {
            Logger.logComment("Mortgage Account Details are present.");
        }
    }

    @Override
    public void verifyMortgageAccountNameAndNumber() throws Exception {
        Logger.logAction("Validating the Account Name and Account Number format");
        WebElement elmActNumber = findDisplayedElementFromElementsByAndTime(accountNumberHeaderLoc, AutomationData.WAIT_TIME_10S);
        scrollToElement(elmActNumber);
        WebElement elmActName = findDisplayedElementFromElementsByAndTime(accountNameHeaderLoc, AutomationData.WAIT_TIME_20S);
        scrollToElement(accountNameHeaderLoc);
        String accountNumber = replaceNBSP(elmActNumber.getText());
        String accountName = replaceNBSP(elmActName.getText());

        // check acct number
        assertTrue(this.selectedAccount.contains(accountNumber), "Check account number");

        // check acct name
        assertTrue(this.creditCardTypeNumberModal.contains(accountName), "Check account name");
    }

    @Override
    public void verifyAddressFormat() throws Exception {
        Logger.logAction("Validating the Address format based on provided pattern");
        WebElement elm = findDisplayedElementFromElementsByAndTime(overviewAddressLoc, AutomationData.WAIT_TIME_10S);
        scrollToElement(elm);
        String address = replaceNBSP(elm.getText());
        Boolean isAddress = isPatternMatches(address, regexAddress);
        if (isAddress) {
            Logger.logComment(String.format("Address format '%s' is as per Data Dictionary on Overview page", address));
        } else {
            Logger.logWarning(String.format("Address format '%s' is not as per Data Dictionary on Overview page", address));
            Assert.fail("Address format is not as per Data Dictionary");
        }
    }
    public static By pAndILoc = By.xpath(String.format("(//app-mortgage-total-payment//*[contains(@class,'fdc-primary slate')])[2]"));

    @Override
    public void verifyYourTotalMortgagePaymentAccordion() throws Exception {
        WebElement elm = findDisplayedElementFromElementsByAndTime(pAndILoc, AutomationData.WAIT_TIME_3S);
        scrollToElement(elm);
        this.pAndIAmount = replaceNBSP(elm.getText()).replaceAll("(USD)|(US)", "");
        boolean isAmountFormat = common.isAmountFormatValid(this.pAndIAmount);
        List<String> labels = new ArrayList<>();
        if (isAmountFormat) {
            Logger.logComment(String.format("Amount Format '%s' is as per Data Dictionary on Overview page", this.pAndIAmount));
        } else {
            Logger.logWarning(String.format("Amount Format '%s' is not as per Data Dictionary on Overview page", this.pAndIAmount));
            Assert.fail("Amount format is not as per Data Dictionary");
        }
        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm1 = getElementChainedByAndTime(yourTotalMortgagePaymentAccordionLocatorByID, yourTotalMortgagePaymentAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm1);
        String actualText = replaceNBSP(elm.getText());
        String expectedText = this.pAndIAmount;
        assertEquals(actualText, expectedText, "Accordion title is not same as expected title");


        Accordion acc = new Accordion(yourTotalMortgagePaymentAccordionLocatorByID, yourTotalMortgagePaymentAccordionBody, yourTotalMortgagePaymentAccordionButton);
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);


        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // Principal and interest
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.principalAndInterestLabel, AutomationData.WAIT_TIME_3S);
        // Frequency
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.frequencyLabel, AutomationData.WAIT_TIME_3S);
        // Next payment due
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.nextPaymentDueLabel, AutomationData.WAIT_TIME_3S);
        // Principal and interest payment amount
        acc.verifyAccordionContainsTxtByPassedText(this.pAndIAmount, AutomationData.WAIT_TIME_3S);


        List<WebElement> accValues = acc.getElementsFromAccordion(yourTotalMortgagePaymentAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Principal and interest Payment value
        Logger.logComment("verifying the accordion value for Principal and interest");
        if (labels.size() > 5) {
            // check if no interest payment and tax
            assertEquals(labels.get(0), this.pAndIAmount, "Principal and interest payment value is not same as expected value");
            // Frequency value
            Logger.logComment("verifying the accordion value for Frequency");
            if (labels.get(1).equals(LocaleWeb.OverviewPage.frequencyWeekly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencyBiWeekly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencySemiMonthly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencyMonthly)) {
                Logger.logComment("Frequency value matched with one of the value in Data Dictionary");
            } else {
                Logger.logWarning("Frequency value did not match with one of the value in Data Dictionary");
                Assert.fail("Frequency value failed to match with expected value");
            }
            Logger.logComment("verifying the accordion value for Next Payment due");
            // Next payment due value
            isPatternMatchesForDate(labels.get(2));
        } else {
            // label 0 Principal and interest // label 1 Property tax // label 2 Insurance premium(s)
            assertEquals(getNumberFromString(labels.get(0)) + getNumberFromString(labels.get(2)) + getNumberFromString(labels.get(4)), getNumberFromString(this.nextPaymentAmount), "Principal and interest payment value is not same as expected value");            // Frequency value
            Logger.logComment("verifying the accordion value for Frequency");
            if (labels.get(1).equals(LocaleWeb.OverviewPage.frequencyWeekly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencyBiWeekly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencySemiMonthly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencyMonthly)) {                Logger.logComment("Frequency value matched with one of the value in Data Dictionary");
            } else {
                Logger.logWarning("Frequency value did not match with one of the value in Data Dictionary");
                Assert.fail("Frequency value failed to match with expected value");
            }

            Logger.logComment("verifying the accordion value for Next Payment due");
            // Next payment due value
            isPatternMatchesForDate(labels.get(4));
        }

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyYourTotalMortgagePaymentAccordionWithPropertyTaxAndInsurance() throws Exception {
        List<String> labels = new ArrayList<>();

        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(yourTotalMortgagePaymentAccordionLocatorByID, yourTotalMortgagePaymentAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        String expectedText = LocaleWeb.Accordion.yourTotalMortgagePayment + " " + this.nextPaymentAmount;
        assertEquals(actualText, expectedText, "Accordion title is not same as expected title");


        Accordion acc = new Accordion(yourTotalMortgagePaymentAccordionLocatorByID, yourTotalMortgagePaymentAccordionBody, yourTotalMortgagePaymentAccordionButton);
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);


        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // Principal and interest
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.principalAndInterestLabel, AutomationData.WAIT_TIME_3S);
        // Property Tax
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.propertyTaxLabel, AutomationData.WAIT_TIME_3S);
        // Frequency
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.frequencyLabel, AutomationData.WAIT_TIME_3S);
        // Next payment due
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.nextPaymentDueLabel, AutomationData.WAIT_TIME_3S);


        List<WebElement> accValues = acc.getElementsFromAccordion(yourTotalMortgagePaymentAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Principal and interest Payment value
        Logger.logComment("verifying the accordion value for Principal and interest");
        assertTrue(isPatternMatches(labels.get(0), currencyPattern), "Principal and interest payment amount pattern doesn't match");

        // Property tax value
        Logger.logComment("verifying the accordion value for Property tax");
        assertTrue(isPatternMatches(labels.get(2), currencyPattern), "Property tax amount pattern doesn't match");

        // Frequency value
        Logger.logComment("verifying the accordion value for Frequency");
        if (labels.get(1).equals(LocaleWeb.OverviewPage.frequencyWeekly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencyBiWeekly) || labels.get(1).equals(LocaleWeb.OverviewPage.frequencyMonthly)) {            Logger.logComment("Frequency value matched with one of the value in Data Dictionary");
        } else {
            Logger.logWarning("Frequency value did not match with one of the value in Data Dictionary");
            Assert.fail("Frequency value failed to match with expected value");
        }

        // Next payment due value
        Logger.logComment("verifying the accordion value for Next Payment due");
        isPatternMatchesForDate(labels.get(3));
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyYourInterestRateAccordion() throws Exception {
        List<String> labels = new ArrayList<>();

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(yourInterestRateAccordionLocatorByID, yourInterestRateAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        String expectedText = LocaleWeb.Accordion.yourInterestRate + " " + this.interestRate;
        assertEquals(actualText.trim(), expectedText.trim(), "Accordion title is not same as expected title");
        Accordion acc = new Accordion(yourInterestRateAccordionLocatorByID, yourInterestRateAccordionBody, yourInterestRateAccordionButton);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (!isExpanded) {
            Assert.fail("Accordion is Expanded ?");
        }

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");

        // BMO fixed rate
        String bodyText = getElementText(yourBFRAccordionLocatorByID);
        Assert.assertTrue(bodyText.contains(LocaleWeb.OverviewPage.bmoFixedRate), String.format("Actual Accordion Text '%s' does not contain expected Text '%s'", bodyText, LocaleWeb.OverviewPage.bmoFixedRate));

        // Discount on this rate
        String bodyText1 = getElementText(yourDOTRccordionLocatorByID);
        Assert.assertTrue(bodyText1.contains(LocaleWeb.OverviewPage.discountOnThisRate), String.format("Actual Accordion Text '%s' does not contain expected Text '%s'", bodyText, LocaleWeb.OverviewPage.discountOnThisRate));

        List<WebElement> accValues = acc.getElementsFromAccordion(yourInterestRateAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // BMO fixed rate value
        Logger.logComment("verifying the accordion value for BMO fixed rate");
        isPatternMatches(labels.get(0), regexInterestRate);
        // Discount on this rate value
        Logger.logComment("verifying the accordion value for Discount on this rate");
        isPatternMatches(labels.get(1), regexInterestRate);

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyYourInterestRateAccordionWithRateBuyDown() throws Exception {
        List<String> labels = new ArrayList<>();

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(yourInterestRateAccordionLocatorByID, yourInterestRateAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        String expectedText = LocaleWeb.Accordion.yourInterestRate + " " + this.interestRate;
        assertEquals(actualText, expectedText, "Accordion title is not same as expected title");

        Accordion acc = new Accordion(yourInterestRateAccordionLocatorByID, yourInterestRateAccordionBody, yourInterestRateAccordionButton);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (isExpanded) {
            Assert.fail("Accordion is Expanded ?");
        }
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // BMO fixed rate
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.bmoFixedRate, AutomationData.WAIT_TIME_3S);
        // Discount on this rate
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.discountOnThisRate, AutomationData.WAIT_TIME_3S);
        // Rate Buy Down
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.rateBuyDownLabel, AutomationData.WAIT_TIME_3S);

        scrollToElement(mortgageInsuranceAccordionLocatorByID);

        List<WebElement> accValues = acc.getElementsFromAccordion(yourInterestRateAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // BMO fixed rate value
        Logger.logComment("verifying the accordion value for BMO fixed rate");
        isPatternMatches(labels.get(0), regexInterestRate);
        // Discount on this rate value
        Logger.logComment("verifying the accordion value for Discount on this rate");
        isPatternMatches(labels.get(1), regexInterestRate);
        // Rate buy discount
        Logger.logComment("verifying the accordion value for Rate buy discount");
        isPatternMatches(labels.get(2), regexInterestRate);

        // verify BMO Prime Rate tooltip
        Logger.logComment("verifying the tool tip for Rate Buy Down");
        Tooltip myTooltip = new Tooltip(popoverRateBuyDownToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverRateBuyDownBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.tooltipRateBuyDown), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverRateBuyDownToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverRateBuyDownMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverRateBuyDownBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyMortgageInsuranceAccordion() throws Exception {
        AutomationData.waitForThirtySeconds();
        List<String> labels = new ArrayList<>();

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(mortgageInsuranceAccordionLocatorByID, mortgageInsuranceAccordionButton, AutomationData.WAIT_TIME_5S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.Accordion.mortgageInsurance, "Accordion title is not same as expected title");

        Accordion acc = new Accordion(mortgageInsuranceAccordionLocatorByID, mortgageInsuranceAccordionBody, mortgageInsuranceAccordionButton);

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // Balance Protection
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.balanceProtectionLabel, AutomationData.WAIT_TIME_3S);
        // Payment Protection
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.paymentProtectionLabel, AutomationData.WAIT_TIME_3S);
        // Learn More Link text
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.AccountDetails.gciLink, AutomationData.WAIT_TIME_3S);

        scrollToElement(mortgageInsuranceAccordionLocatorByID);

        List<WebElement> accValues = acc.getElementsFromAccordion(mortgageInsuranceAccordionValues, AutomationData.WAIT_TIME_5S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Balance Protection value
        Logger.logComment("verifying the accordion value for Balance Protection");
        if (labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueYes) || labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueNo) || labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueJoint)) {
            Logger.logComment("Balance Protection value matched with one of the value in Data Dictionary");
        } else {
            Assert.fail("Balance Protection value didn't match with Data Dictionary");
        }

        // Payment Protection value
        Logger.logComment("verifying the accordion value for Payment Protection");
        if (labels.get(1).equals(LocaleWeb.OverviewPage.protectionValueYes) || labels.get(1).equals(LocaleWeb.OverviewPage.protectionValueNo) || labels.get(1).equals(LocaleWeb.OverviewPage.protectionValueJoint)) {
            Logger.logComment("Payment Protection value matched with one of the value in Data Dictionary");
        } else {
            Assert.fail("Payment Protection value didn't match with Data Dictionary");
        }

        // verify hyperLink navigation
        Logger.logComment("verifying the navigation for link");
        WebElement elmLinkNav = findDisplayedElementFromElementsByAndTime(mortgageInsuranceAccordionLinkLocator, AutomationData.WAIT_TIME_10S);
//        elmLinkNav.click();
//        verifyLinkOnNewWindow(LocaleWeb.OverviewPage.learnMoreProtectionInsLinkNavigation);
    }

    @Override
    public void verifyYourMortgageInsuranceAccordionWithJointLifeInsurance() throws Exception {
        List<String> labels = new ArrayList<>();

        //scroll to footer
        waitForElementToLoadBy(scrollLocatorForOverview, false, AutomationData.WAIT_TIME_60S);
        scrollToElement(scrollLocatorForOverview);

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(mortgageInsuranceAccordionLocatorByID, mortgageInsuranceAccordionButton, AutomationData.WAIT_TIME_5S);
        //scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.Accordion.mortgageInsurance, "Accordion title is not same as expected title");

        Accordion acc = new Accordion(mortgageInsuranceAccordionLocatorByID, mortgageInsuranceAccordionBody, mortgageInsuranceAccordionButton);

        try{
            WebElement accordion = findElementByAndTime(this.accordionLocator, AutomationData.WAIT_TIME_3S);
            String bodyText = accordion.getAttribute("innerText");
            // verify accordion labels and values
            Logger.logComment("verifying the accordion labels name");
            // Life Insurance
            acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.lifeInsuranceLabel, AutomationData.WAIT_TIME_3S);
            // Mortgage Disability Insurance
            acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.mortgageDisabilityInsuranceLabel, AutomationData.WAIT_TIME_3S);
            // Learn More Link text
            acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.learnMoreProtectionInsLinkText, AutomationData.WAIT_TIME_3S);

            List<WebElement> accValues = acc.getElementsFromAccordion(mortgageInsuranceAccordionValues, AutomationData.WAIT_TIME_3S);
            accValues.forEach(accValue -> {
                try {
                    labels.add(replaceNBSP(accValue.getAttribute("innerText")));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });

            // Life Insurance value
            Logger.logComment("verifying the accordion value for Life Insurance");
            if (labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueYes) || labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueNo) || labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueJoint) || labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueSingle)) {
                Logger.logComment("Life Insurance value matched with one of the value in Data Dictionary");
            } else {
                Assert.fail("Life Insurance value didn't match with Data Dictionary");
            }

            // Mortgage Disability Insurance value
            Logger.logComment("verifying the accordion value for Mortgage Disability Insurance");
            if (labels.get(1).equals(LocaleWeb.OverviewPage.protectionValueYes) || labels.get(1).equals(LocaleWeb.OverviewPage.protectionValueNo) || labels.get(1).equals(LocaleWeb.OverviewPage.protectionValueJoint) || labels.get(0).equals(LocaleWeb.OverviewPage.protectionValueSingle)) {
                Logger.logComment("Mortgage Disability Insurance value matched with one of the value in Data Dictionary");
            } else {
                Assert.fail("Mortgage Disability Insurance value didn't match with Data Dictionary");
            }
        }catch (Exception e){
            Logger.logComment("No Life Insurance available for the account.");
        }

    }

    @Override
    public void verifyAdditionalInfoAccordionWithMortgageCashAccountBalance() throws Exception {
        List<String> labels = new ArrayList<>();

        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        //scroll to footer
        scrollToElement(scrollLocatorForOverview);

        // verify accordion title
        Logger.logComment("verifying the accordion title name");
        WebElement elm = getElementChainedByAndTime(additionalInfoAccordionLocatorByID, additionalInfoAccordionButton, AutomationData.WAIT_TIME_5S);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.Accordion.additionalInfo, "Accordion title is not same as expected title");

        Accordion acc = new Accordion(additionalInfoAccordionLocatorByID, additionalInfoAccordionBody, additionalInfoAccordionButton);
        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
        Boolean isExpanded = acc.isExpanded(AutomationData.WAIT_TIME_10S);
        if (!isExpanded) {
            Assert.fail("Accordion is Not Expanded by default");
        }

        //scroll to footer
        scrollToElement(scrollLocatorForOverview);

        // verify accordion labels and values
        Logger.logComment("verifying the accordion labels name");
        // Original mortgage amount
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.originalMortgageAmountLabel, AutomationData.WAIT_TIME_3S);
        // Current term
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.currentTermLabel, AutomationData.WAIT_TIME_3S);
        // Mortgage start date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.mortgageStartDateLabel, AutomationData.WAIT_TIME_3S);
        // Renewal date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.renewalDateLabel, AutomationData.WAIT_TIME_3S);
        // Original amortization date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.originalAmortizationDateLabel, AutomationData.WAIT_TIME_3S);
        // Updated amortization date
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.projectedAmortizationDateLabel, AutomationData.WAIT_TIME_3S);
        // Mortgage Cash account balance
        acc.verifyAccordionContainsTxtByPassedText(LocaleWeb.OverviewPage.mortgageCashAccountBalanceLabel, AutomationData.WAIT_TIME_3S);

        List<WebElement> accValues = acc.getElementsFromAccordion(additionalInfoAccordionValues, AutomationData.WAIT_TIME_3S);
        accValues.forEach(accValue -> {
            try {
                labels.add(replaceNBSP(accValue.getAttribute("innerText")));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });

        // Mortgage cash account balance value
        assertTrue(isPatternMatches(labels.get(6), currencyPattern), "Mortgage cash account balance pattern doesn't match");

        // verify updated amortization date tooltip
        Logger.logComment("verifying the tool tip for updated amortization date");
        Tooltip myTooltip = new Tooltip(popoverMortgageCashAccountBalanceToolTipMortgageAccLoc);
        myTooltip.clickOnToolTip(AutomationData.WAIT_TIME_20S);
        String bodyText = myTooltip.getTextElementByInTooTip(popoverMortgageCashAccountBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S);
        assertTrue(bodyText.equalsIgnoreCase(LocaleWeb.OverviewPage.tooltipMortgageCashAccountBalance), "Check body on popover no link");
        assertTrue(myTooltip.isTooltipOpen(popoverMortgageCashAccountBalanceToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is open");
        myTooltip.clickOnTooltipCloseBtn(popoverMortgageCashAccountBalanceMortgageAccCloseBtnId, AutomationData.WAIT_TIME_20S);
        assertFalse(myTooltip.isTooltipOpen(popoverMortgageCashAccountBalanceBodyContentToolTipMortgageAccLoc, AutomationData.WAIT_TIME_20S), "Check if popover no link is closed");

        acc.clickOnAccordion(AutomationData.WAIT_TIME_10S);
    }


    @Override
    public void verifyFooterTextOnMortgageAccountDetailsPage() throws Exception {
        Logger.logAction("verifying the footer text");
        WebElement elm = getElementChainedByAndTime(overviewTabParentLoc, childOverviewFooterTextLoc, AutomationData.WAIT_TIME_3S);
        scrollToElement(elm);
        String actualText = replaceNBSP(elm.getText());
        assertEquals(actualText, LocaleWeb.OverviewPage.allInfoCopyText, "Footer text on Mortgage account is not matching with expected text");
    }

    @Override
    public void verifyCCAccountsDownloadedTrxFile() throws Exception {
        Logger.logAction("Download transaction file from Perfecto and validate csv transaction header");

        String firstColHeaderString = LocaleWeb.TransactionsCSVHeader.creditCardAccountsHeader[0];
        List<String> expectedResults = Arrays.asList(LocaleWeb.TransactionsCSVHeader.creditCardAccountsHeader);

        PerfectoExecutionDownloader.getPerfectoExecutionFile(true, transactionFile);
        List<String> ccAccountsHeader = PerfectoExecutionDownloader.getTransactionsHeader(firstColHeaderString, transactionFile);
        assertEquals(expectedResults, ccAccountsHeader, "Check if credit card  accounts transactions csv header file is the proper one");

    }

    @Override
    public void filterDisputableTransactions(boolean filterDisputable) throws Exception {
        waitForElementToLoadBy(filterButtonBy, false, AutomationData.WAIT_TIME_5S);
        common.scrollAndClickElement(filterButtonBy);

        waitForElementToLoadBy(filterModalTextBoxBy.getFormFieldLocator(), AutomationData.WAIT_TIME_10S);


        if (filterDisputable) {
            clearAndSendKeysToTextBox(
                    filterModalTextBoxBy.getFormFieldLocator(),
                    AutomationData.getDisputableTransactionName(true),
                    10);
            WebElement element = findElementBy(filterModalTextBoxBy.getFormFieldLocator());
            //check for any disputable records with month filters
            for (int i = 0; i <= 3; i++) {
                //click does not work. alt: keyboard TODO: make click radio buttons to work instead of tabs.
                if (i > 0) {
                    By fitlerRadioButton = By.xpath("(//*[@class='fdc-body1 radio ng-star-inserted'])["+(i+2)+"]");
                    common.scrollAndClickElement(fitlerRadioButton);
                }
                common.scrollAndClickElement(filterModalApplyBy);
                try {
                    waitForElementToLoadBy(new ByChained(GlobalsWeb.table, transactionPendingLinkDescription),
                            false, AutomationData.WAIT_TIME_30S);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    Logger.logWarning("Disputable Transactions could not be found with this filter");
                    waitForElementToLoadBy(filterButtonBy, false, AutomationData.WAIT_TIME_5S);
                    common.scrollAndClickElement(filterButtonBy);
                    waitForElementToLoadBy(filterModalTextBoxBy.getFormFieldLocator(), AutomationData.WAIT_TIME_10S);
                }
            }
        } else {
            clearAndSendKeysToTextBox(
                    filterModalTextBoxBy.getFormFieldLocator(),
                    AutomationData.getDisputableTransactionName(false),
                    10);

            common.scrollAndClickElement(filterModalApplyBy);
            waitForElementToLoadBy(new ByChained(GlobalsWeb.table, transactionPendingLinkDescription),
                    false, AutomationData.WAIT_TIME_10S);
        }
    }

    @Override
    public void clickOnTransactionLinkToDisputeCharge() throws Exception {

        By linkBy = new ByChained(GlobalsWeb.table, transactionPendingLinkDescription);
        waitForElementToLoadBy(linkBy, false, AutomationData.WAIT_TIME_10S);

        common.scrollAndClickElement(findElementsBy(linkBy).get(0));
    }

    @Override
    public void clickPaymentsTabOfMortgageAccount() throws Exception {
        Logger.logStep("Click on Payments Tab");
        waitForElementToLoadBy(tabPaymentsBy, AutomationData.WAIT_TIME_20S);
        common.scrollAndClickElement(tabPaymentsBy);
        waitForElementToLoadBy(paymentsTitleBy, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyLabelAndValueOfSkippedPayments() throws Exception {
        List<WebElement> ls = new ArrayList<>();

        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        String datePattern = null;
        if (isFrench()) {
            datePattern = "^[0-9]{2} (.*) [0-9]{4}$";
        } else {
            datePattern = "^[a-zA-Z]{3} [0-9]{2}, [0-9]{4}$";
        }

        // verify header of Payments tab
        scrollToElement(paymentsTitleBy);
        verifyElementText(paymentsTitleBy, LocaleWeb.paymentsTab.paymentTabHeader);

        //Scroll to Skipped Payments section
        scrollToElement(paymentSkippedPaymentsParent);

        //verify skipped payments section
        ls.add(getElementChainedByAndTime(paymentSkippedPaymentsParent, paymentSkippedPaymentsTitle, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(paymentSkippedPaymentsParent, amountSkippedThisYearLabel, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(paymentSkippedPaymentsParent, lastSkippedPaymentLabel, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(paymentSkippedPaymentsParent, amountSkippedThisYearValue, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(paymentSkippedPaymentsParent, lastSkippedPaymentValue, AutomationData.WAIT_TIME_3S));

        //verify Skipped payment title
        verifyElementText(ls.get(0), LocaleWeb.paymentsTab.skippedPaymentLabel);

        //verify Amount skipped this year label
        verifyElementText(ls.get(1), LocaleWeb.paymentsTab.amountSkippedThisYearLabel);

        //verify last skipped payment label
        verifyElementText(ls.get(2), LocaleWeb.paymentsTab.lastSkippedPaymentLabel);

        // Amount skipped this year value
        assertTrue(isPatternMatches(replaceNBSP(ls.get(3).getAttribute("innerText")), currencyPattern), "Mortgage amount pattern doesn't match");

        // last skipped payment value
        String actualText = replaceNBSP(ls.get(4).getText());
        if (!actualText.trim().equals(LocaleWeb.paymentsTab.unavailable) || !actualText.trim().equals(LocaleWeb.paymentsTab.notApplicable) || !actualText.trim().equals(LocaleWeb.paymentsTab.notAvailable) || !isPatternMatches(replaceNBSP(ls.get(4).getAttribute("innerText")), datePattern)) {            Logger.logComment(String.format("Last Skipped payment value '%s' matched with one of the value in Data Dictionary", actualText));
        } else {
            Assert.fail(String.format("Last Skipped payment value '%s' didn't match with Data Dictionary", actualText));
        }
    }

    @Override
    public void verifyLabelAndValueOfMortgagePayments() throws Exception {
        List<WebElement> ls = new ArrayList<>();

        String currencyPattern = null;
        if (isFrench()) {
            currencyPattern = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)?(\\,\\d{1,2}\\s\\${1})$";
        } else {
            currencyPattern = "^\\${1}(([1-9]\\d{0,2}(,\\d{3})*)|0)?\\.\\d{1,2}$";
        }

        String datePattern = null;
        if (isFrench()) {
            datePattern = "^[0-9]{2} (.*) [0-9]{4}$";
        } else {
            datePattern = "^[a-zA-Z]{3} [0-9]{2}, [0-9]{4}$";
        }

        // verify header of Payments tab
        verifyElementText(paymentsTitleBy, LocaleWeb.paymentsTab.paymentTabHeader);

        //Scroll to pre-Payments section
        scrollToElement(mortgagePaymentsParent);

        //verify skipped payments section
        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, mortgagePaymentsTitle, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, amountPrepaidThisYearLabel, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, lastLumpSumPaymentLabel, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, lastPaymentIncreaseLabel, AutomationData.WAIT_TIME_3S));

        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, amountPrepaidThisYearValue, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, lastLumpSumPaymentValue, AutomationData.WAIT_TIME_3S));
        ls.add(getElementChainedByAndTime(mortgagePaymentsParent, lastPaymentIncreaseValue, AutomationData.WAIT_TIME_3S));


        //verify Mortgage payment title
        verifyElementText(ls.get(0), LocaleWeb.paymentsTab.mortgagePrePaymentsLabel);

        //verify Amount prepaid this year label
        verifyElementText(ls.get(1), LocaleWeb.paymentsTab.amountPrepaidThisYearLabel);

        //verify last lump sum payment label
        verifyElementText(ls.get(2), LocaleWeb.paymentsTab.lastLumpSumPaymentLabel);

        //verify last payment increase label
        verifyElementText(ls.get(3), LocaleWeb.paymentsTab.lastPaymentIncreaseLabel);

        // Amount prepaid this year value
        assertTrue(isPatternMatches(replaceNBSP(ls.get(4).getAttribute("innerText")), currencyPattern), "Mortgage amount pattern doesn't match");

        //verify last lump sum payment value
        String actualLumpSumPaymentText = replaceNBSP(ls.get(5).getText());
        if (actualLumpSumPaymentText.trim().equalsIgnoreCase(LocaleWeb.paymentsTab.unavailable) || actualLumpSumPaymentText.trim().equalsIgnoreCase(LocaleWeb.paymentsTab.notApplicable) || actualLumpSumPaymentText.trim().equalsIgnoreCase(LocaleWeb.paymentsTab.notAvailable) || isPatternMatches(replaceNBSP(ls.get(5).getAttribute("innerText")), datePattern)) {
            Logger.logComment("Last Lump Sum payment value matched with one of the value in Data Dictionary");
        } else {
            Assert.fail("Last Lump Sum payment value didn't match with Data Dictionary");
        }

        //verify last payment increase value
        String actualLastPaymentIncreaseText = replaceNBSP(ls.get(6).getText());
        if (actualLastPaymentIncreaseText.trim().equalsIgnoreCase(LocaleWeb.paymentsTab.unavailable) || actualLastPaymentIncreaseText.trim().equalsIgnoreCase(LocaleWeb.paymentsTab.notApplicable) || actualLastPaymentIncreaseText.trim().equalsIgnoreCase(LocaleWeb.paymentsTab.notAvailable) || isPatternMatches(replaceNBSP(ls.get(6).getAttribute("innerText")), datePattern)) {
            Logger.logComment("Last payment increase value matched with one of the value in Data Dictionary");
        } else {
            Assert.fail("Last payment increase value didn't match with Data Dictionary");
        }

        // verify footer of Payments tab
        // scrollToElement(paymentsFooterTextBy);
        // verifyElementText(paymentsFooterTextBy, LocaleWeb.paymentsTab.paymentTabFooterText);
    }

    @Override
    public void clickAnnualSummaryTabOfMortgageAccount() throws Exception {
        Logger.logStep("Click on Annual Summary Tab");
        WebElement elm = findElementBy(tabAnnualSummaryBy);
        scrollToElement(elm);
        elm.click();
        waitForElementToLoadBy(annualSummaryTitleBy, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickPropertyTaxAccountTab() throws Exception {
        Logger.logStep("Click on property Tax Account Tab");
        WebElement elm = findElementBy(tabPropertyTaxAccountBy);
        scrollToElement(elm);
        elm.click();
        waitForElementToLoadBy(propertyTaxAccountTitleBy, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyEmptyCreditLimitInBalanceBlock() throws Exception {
        Logger.logAction("Verifying Credit limit label under Balance Block of Overview Tab on Account Details page when API returned Empty Credit");
        Boolean bCreditLimit = isElementExistsOnScreenBy(creditLimitUnderBalanceBlock, AutomationData.WAIT_TIME_5S);
        if (bCreditLimit) {
            Assert.fail("Credit limit field is available when limit is empty or Test data has changed.");
        }
    }

    @Override
    public void verifyAndClickOnBillPaymentLink() throws Exception {
        waitForElementToPresentAndDisplayed(billPaymentLinkOnOverviewPageXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.OverviewPage.accountOverViewPageTitle);
        common.scrollAndClickElement(billPaymentLinkOnOverviewPageXpath);
    }

    @Override
    public void verifyAndClickOnETransferLink() throws Exception {
        waitForElementToPresentAndDisplayed(eTransferLinkOnOverviewPageXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.OverviewPage.accountOverViewPageTitle);
        common.scrollAndClickElement(eTransferLinkOnOverviewPageXpath);
    }

    @Override
    public void verifyAndClickOnAccountTransfersLink() throws Exception {
        waitForElementToPresentAndDisplayed(accountTransfersLinkOnOverviewPageXpath, AutomationData.WAIT_TIME_60S);
        common.verifyPageTitle(LocaleWeb.OverviewPage.accountOverViewPageTitle);
        common.scrollAndClickElement(accountTransfersLinkOnOverviewPageXpath);
    }

    @Override
    public void clickOnStatementsTabLendingAccount() throws Exception {
        Logger.logStep("Click on Lending Account Statements Tab");
        overviewPage.selectLendingAccountStatementsTab();
    }

    @Override
    public void selectLendingAccountStatementsTab() throws Exception {
        findElementByAndTime(statementsLendingAccountXpath, AutomationData.WAIT_TIME_30S).click();
        waitForElementToLoadBy(statementsLendingAccountTabID, AutomationData.WAIT_TIME_60S);
    }
}
