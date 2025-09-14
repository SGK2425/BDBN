/**
 * GIC Renewals WEB methods to be defined in here. Created by Kishore Das - 19th Jul 2022
 */
package com.quantum.steps.ui.investmentAccount.gicRenewals;

import com.quantum.interfaces.GICRenewalsInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.GlobalsWeb;
import com.quantum.steps.ui.globals.freddy.Table;
import com.quantum.steps.ui.globals.freddy.Takeover;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import static com.quantum.locale.LocaleWeb.GICRenewal.*;

public abstract class GICRenewalBase extends PageObject_Base implements GICRenewalsInterface {
    private static final By gicRenewalBannerXpath = By.xpath (String.format("//fdc-button[contains(@id,'gic-link-default')]//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.renewGicButtonLabel));
    private static final By gicRenewalPageHeaderXpath = By.xpath("//gic-renewal-stepper/../../div[contains(@class, 'heading')]");
    private static final By gicRenewalStepperLabelXpath = By.xpath("//gic-renewal-stepper//*[contains(@class,'name-style')]");
    private static final By gicRenewalStepperStepNameXpath = By.xpath("//gic-renewal-stepper//*[contains(@class,'activestep')]");
    private static final By gicRenewalAppropriatenessPageBodyXpath = By.xpath("//gic-appropriatness-page");
    private static final By gicRenewalApprPageHeaderXpath = By.xpath (String.format("//gic-appropriatness-page//div[contains(@class,'heading') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgHeaderLabel));
    private static final By gicRenewalApprPgParagraph1Xpath = By.xpath (String.format("//gic-appropriatness-page//div[contains(@class,'gic-step0-content') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgPara1));
    private static final By gicRenewalApprPgParagraph2Xpath = By.xpath("(//gic-appropriatness-page//div[contains(@class,'gic-step0-content')])[2]");
    private static final By gicRenewalApprPgParagraph3Xpath = By.xpath("(//gic-appropriatness-page//div[contains(@class,'gic-step0-content')])[3]");
    private static final By gicRenewalApprPgParagraph4Xpath = By.xpath (String.format("//gic-appropriatness-page//p[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgPara4));
    private static final By gicRenewalApprPgBulletPoint1Xpath = By.xpath (String.format("//gic-appropriatness-page//li[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgBullet1));
    private static final By gicRenewalApprPgBulletPoint2Xpath = By.xpath (String.format("//gic-appropriatness-page//li[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgBullet2));
    private static final By gicRenewalApprPgBulletPoint3Xpath = By.xpath (String.format("//gic-appropriatness-page//li[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgBullet3));
    private static final By gicRenewalApprPgBMOLinkXpath = By.xpath (String.format("//gic-appropriatness-page//a[contains(@href, \"%s\")]",LocaleWeb.GICRenewal.apprPgBmoLink));
    private static final By gicRenewalApprPgHelpMeLinkXpath = By.xpath (String.format("//gic-appropriatness-page//a[contains(@href, \"%s\")]",LocaleWeb.GICRenewal.apprPgChooseLink));
    private static final By gicRenewalApprPgLearningLinkXpath = By.xpath (String.format("//gic-appropriatness-page//a[contains(@href, \"%s\")]",LocaleWeb.GICRenewal.apprPgLearningLink));
    private static final By gicRenewalApprPgAppointmentLinkXpath = By.xpath (String.format("//gic-appropriatness-page//a[contains(@href, \"%s\")]",LocaleWeb.GICRenewal.apprPgAppointmentLink));
    private static final By gicRenewalPgCancelBtnXpath = By.xpath (String.format("//div[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgCancel));
    private static final By gicRenewalPgContinueBtnXpath = By.xpath (String.format("//div[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.apprPgContinue));
    private static final By gicRenewalPgDisabledContinueBtnXpath = By.xpath ("//button[contains(@id,'sumbit') and contains(@class, 'disabled')]");
    private static final By gicRenewalStep1StepperXpath = By.xpath (String.format("//gic-renewal-stepper//*[contains(@class,'name-style') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1StepperLabel1));
    // Maturing GICs Table
    private static final By gicRenewalStep1MaturingGicsTableXpath = By.xpath ("//multiple-gic//table");
    //Rates Nav Bar
    private static final By gicRenewalStep1RatesNavBarXpath = By.xpath ("//navigation-bar");
    private static final By gicRenewalStep1RatesNavBarTopRatesXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBarTopRate));
    private static final By gicRenewalStep1RatesNavBar18MonthXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBar18Month));
    private static final By gicRenewalStep1RatesNavBar1yrXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBar1Yr));
    private static final By gicRenewalStep1RatesNavBar2yrXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBar2Yr));
    private static final By gicRenewalStep1RatesNavBar3yrXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBar3Yr));
    private static final By gicRenewalStep1RatesNavBar4yrXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBar4Yr));
    private static final By gicRenewalStep1RatesNavBar5yrXpath = By.xpath (String.format("//navigation-bar//span[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1NavBar5Yr));
    // GIC Rates Table
    private static final By gicRenewalStep1RatesTableXpath = By.xpath ("//gic-toprates-table");
    private static final By gicRenewalStep1RatesTableHeadersXpath = By.xpath (".//thead//th");
    private static final By gicRenewalStep1RatesTableSelectColXpath = By.xpath (String.format("//gic-toprates-table//th[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1RateTableCol1));
    private static final By gicRenewalStep1RatesTableNameColXpath = By.xpath (String.format("//gic-toprates-table//th[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1RateTableCol2));
    private static final By gicRenewalStep1RatesTableDigitalRateXpath = By.xpath (String.format("//gic-toprates-table//th[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1RateTableCol3));
    private static final By gicRenewalStep1RatesTableTermColXpath = By.xpath (String.format("//gic-toprates-table//th[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1RateTableCol4));
    private static final By gicRenewalStep1RatesTableInterestColXpath = By.xpath (String.format("//gic-toprates-table//th[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1RateTableCol5));
    private static final By gicRenewalStep1RatesTableReturnXpath = By.xpath (String.format("//gic-toprates-table//th[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1RateTableCol6));
    private static final By gicRenewalStep1CashableHeaderLblXpath = By.xpath (String.format("//div[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicCashableLabel));
    private static final By gicRenewalStep1NonCashableHeaderLblXpath = By.xpath (String.format("//div[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicNonCashableLabel));
    private static final By gicRenewalStep1CashableTableXpath = By.xpath (String.format("//div[contains(text(), '%s')]/../following-sibling::gic-toprates-table[1]",LocaleWeb.GICRenewal.gicCashableLabel));
    private static final By gicRenewalStep1NonCashableTableXpath = By.xpath (String.format("//div[contains(text(), '%s')]/../following-sibling::gic-toprates-table",LocaleWeb.GICRenewal.gicNonCashableLabel));
    private static final By gicRenewalStep1RateRiserMaxLinkXpath = By.xpath (String.format("//gic-toprates-table//a[contains(@href,'%s')]//u[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicTypeRateRiserMaxLink, LocaleWeb.GICRenewal.gicTypeRateRiserMax));
    private static final By gicRenewalStep1RateRiserPlusLinkXpath = By.xpath (String.format("//gic-toprates-table//a[contains(@href,'%s')]//u[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicTypeRateRiserPlusLink, LocaleWeb.GICRenewal.gicTypeRateRiserPlus));
    private static final By gicRenewalStep1BMOGicLinkXpath = By.xpath (String.format("//gic-toprates-table//a[contains(@href,'%s')]//u[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicTypeBmoGicLink, LocaleWeb.GICRenewal.gicTypeBmoGic));
    private static final By gicRenewalStep1BMOTDRLinkXpath = By.xpath (String.format("//gic-toprates-table//a[contains(@href,'%s')]//u[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicTypeBmoTdrLink, LocaleWeb.GICRenewal.gicTypeBmoTdr));
    private static final By gicRenewalStep1CashRateRiserLinkXpath = By.xpath (String.format("//gic-toprates-table//a[contains(@href,'%s')]//u[contains(text(), '%s')]",LocaleWeb.GICRenewal.gicTypeCashRateRiserLink, LocaleWeb.GICRenewal.gicTypeCashRateRiser));
    private static final String gicRenewalStep1RatesTableRadioButton = "mat-radio-button";
    // Maturity instruction section
    private static final By gicRenewalSelectPayoutTextXpath = By.xpath (String.format("//div[contains(@class,'subtitle-heading mt-large') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.gicSelectPayoutText));
    private static final By gicRenewalAutoRolloverRadioBtnXpath = By.xpath (String.format("//span[contains(@class,'mat-radio-label-content') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.gicAutoRolloverRadioBtn));
    private static final By gicRenewalPayToAcctRadioBtnXpath = By.xpath (String.format("//span[contains(@class,'mat-radio-label-content') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.gicPayToAcctRadioBtn));
    private static final By gicRenewalSelectAcctTextXpath = By.xpath (String.format("//div[contains(@class,'lbl-above') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.gicSelectAcctText));
    private static final By gicRenewalBmoAcctDropDownTextXpath = By.xpath (String.format("//label[contains(@class,'lbl-input') and contains(text(), \"%s\")]",LocaleWeb.GICRenewal.gicBmoAcctStaticText));
    private static final By gicRenewalAcctDropDownXpath = By.xpath ("//select[contains(@id,'accountinfo-input-element')]");
    private static final By gicRenewalStep1PageHeader = By.xpath (String.format("//*[contains(text(), '%s')]",LocaleWeb.GICRenewal.renewGicPageHeader));
    private static final By step1NoteSectionHeader = By.xpath (String.format("//gic-reinvest-content//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1NoteSectionHeader));
    private static final By step1NoteSectionContent1 = By.xpath (String.format("//gic-reinvest-content//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1NoteSectionContent1));
    private static final By step1NoteSectionContent3 = By.xpath (String.format("//gic-reinvest-content//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1NoteSectionContent2));
    private static final By step1NoteSectionContent2 = By.xpath ("//gic-reinvest-content//span[2]");
    private static final By step1NoteSectionContent4 = By.xpath ("//gic-reinvest-content//span[3]");
    private static final By step1MaturingInvestmentSectionColumn1 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn1));
    private static final By step1MaturingInvestmentSectionColumn2 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn2));
    private static final By step1MaturingInvestmentSectionColumn3 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn3));
    private static final By step1MaturingInvestmentSectionColumn4 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn4));
    private static final By step1MaturingInvestmentSectionColumn5 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn5));
    private static final By step1MaturingInvestmentSectionColumn6 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn6));
    private static final By step1MaturingInvestmentSectionColumn7 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn7));
    private static final By step1MaturingInvestmentSectionColumn8 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn8));
    private static final By step1MaturingInvestmentSectionColumn9 = By.xpath (String.format("//*[@class='flex-row']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1MatureInvestmentColumn9));
    private static final By step1ChooseYourInvestmentSectionContent = By.xpath (String.format("//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1ChooseYourInvestmentContent));
    private static final By step1ChooseYourInvestmentSectionContentHeader = By.xpath (String.format("//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step1ChooseYourInvestmentHeader));
    private static final By step1ChooseYourInvestmentSectionContentLink = By.xpath (String.format("//*[contains(text(), '%s')]",LocaleWeb.GICRenewal.step1ChooseYourInvestmentLinkLabel));
    private static final By gicRenewalStep2PageHeader = By.xpath (String.format("//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2RenewalGICFlowPageHeader));
    private static final By step2ReinvestmentDetailsSectionHeader = By.xpath (String.format("//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsHeader));
    private static final By step2ReinvestmentDetailsSectionColumn1 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn1));
    private static final By step2ReinvestmentDetailsSectionColumn2 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn2));
    private static final By step2ReinvestmentDetailsSectionColumn3 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn3));
    private static final By step2ReinvestmentDetailsSectionColumn4 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn4));
    private static final By step2ReinvestmentDetailsSectionColumn5 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn5));
    private static final By step2ReinvestmentDetailsSectionColumn6 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn6));
    private static final By step2ReinvestmentDetailsSectionColumn7 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn7));
    private static final By step2ReinvestmentDetailsSectionColumn8 = By.xpath (String.format("//*[@class='mc-spacing']//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2ReinvestmentDetailsColumn8));
    private static final By step2MaturingInvestmentDetailsSectionHeader = By.xpath (String.format("//*[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsHeader));
    private static final By step2MaturingInvestmentDetailsSectionColumn1 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn1));
    private static final By step2MaturingInvestmentDetailsSectionColumn2 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn2));
    private static final By step2MaturingInvestmentDetailsSectionColumn3 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn3));
    private static final By step2MaturingInvestmentDetailsSectionColumn4 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn4));
    private static final By step2MaturingInvestmentDetailsSectionColumn5 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn5));
    private static final By step2MaturingInvestmentDetailsSectionColumn6 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn6));
    private static final By step2MaturingInvestmentDetailsSectionColumn7 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn7));
    private static final By step2MaturingInvestmentDetailsSectionColumn8 = By.xpath (String.format("//*[@class='flex-row']//*[@class='flow-column col-33'][contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2MatureInvestmentDetailsColumn8));
    private static final By gicRenewalStep2ContinueBtnXpath = By.xpath (String.format("//div[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2CancelButtonLabel));
    private static final By gicRenewalStep2BackBtnXpath = By.xpath (String.format("//div[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2BackButtonLabel));
    private static final By gicRenewalStep2RenewGICBtnXpath = By.xpath (String.format("//div[contains(text(), \"%s\")]",LocaleWeb.GICRenewal.step2RenewGICButtonLabel));

    @Override
    public void verifyStep1GicRenewalPageHeader() throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalStep1PageHeader, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyNoteSection() throws Exception {
        waitForElementToPresentAndDisplayed(step1NoteSectionHeader, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(step1NoteSectionContent1, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(step1NoteSectionContent2, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(step1NoteSectionContent4, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyMaturityInvestmentSection() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn1), "Step1 GIC Renewal  Maturing Investment section  Account Number is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn2), "Step1 GIC Renewal  Maturing Investment section  Current product is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn3), "Step1 GIC Renewal  Maturing Investment section  Principal is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn4), "Step1 GIC Renewal  Maturing Investment section  Issue date is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn5), "Step1 GIC Renewal  Maturing Investment section  Maturity date is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn6), "Step1 GIC Renewal  Maturing Investment section  Interest rate is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn7), "Step1 GIC Renewal  Maturing Investment section  Maturity amount is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn8), "Step1 GIC Renewal  Maturing Investment section  Maturity instructions is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step1MaturingInvestmentSectionColumn9), "Step1 GIC Renewal  Maturing Investment section  Pay out instructions is not displayed");
    }

    @Override
    public void verifyChooseYourInvestmentSectionContents() throws Exception {
        waitForElementToPresentAndDisplayed(step1ChooseYourInvestmentSectionContent, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(step1ChooseYourInvestmentSectionContentHeader, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(step1ChooseYourInvestmentSectionContentLink, AutomationData.WAIT_TIME_5S);
        findElementBy(step1ChooseYourInvestmentSectionContentLink).click();
        verifyLinkOnNewWindow(step1ChooseYourInvestmentLinkURL);
    }

    @Override
    public void clickOnGICRenewalBanner() throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalBannerXpath, AutomationData.WAIT_TIME_5S);
        scrollToElement(gicRenewalBannerXpath);
        findElementBy(gicRenewalBannerXpath).click();
    }

    @Override
        public void waitForAppropriatenessPageToBeDisplayed() throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalApprPageHeaderXpath, AutomationData.WAIT_TIME_5S);
        WebElement AppropriatePage = findElementBy(gicRenewalAppropriatenessPageBodyXpath);
        if (AppropriatePage.isDisplayed()) {
            Logger.logComment("GIC Renewal flow-Appropriateness page is displayed");
        } else {
            Logger.logComment("GIC Renewal flow-Appropriateness page is NOT displayed");
        }
    }

    @Override
    public void verifyAllElementsInAppropriatenessPage() throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalApprPageHeaderXpath, AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgParagraph1Xpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgBulletPoint1Xpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgBulletPoint2Xpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgBulletPoint3Xpath,AutomationData.WAIT_TIME_5S);
        common.verifyNonFormattedTxt(apprPgPara2, findElementBy(gicRenewalApprPgParagraph2Xpath).getText());
        common.verifyNonFormattedTxt(apprPgPara3, findElementBy(gicRenewalApprPgParagraph3Xpath).getText());
        waitForElementToPresentAndDisplayed(gicRenewalApprPgParagraph4Xpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgBMOLinkXpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgHelpMeLinkXpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgLearningLinkXpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalApprPgAppointmentLinkXpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalPgCancelBtnXpath,AutomationData.WAIT_TIME_5S);
        waitForElementToPresentAndDisplayed(gicRenewalPgContinueBtnXpath,AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void clickOnCancelBtn() throws Exception {
        clickElement(gicRenewalPgCancelBtnXpath);
    }

    @Override
    public void clickOnContinueBtn() throws Exception {
        clickElement(gicRenewalPgContinueBtnXpath);
    }

    @Override
    public void waitForStep2ofRenewalGICPage() throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalPgContinueBtnXpath, AutomationData.WAIT_TIME_5S);
        clickElement(gicRenewalPgContinueBtnXpath);
        waitForElementToPresentAndDisplayed(gicRenewalStep2PageHeader, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyTheTermNavBar() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBarXpath), "Term Navigation Bar is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBarTopRatesXpath), "Top Rates Tab is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBar18MonthXpath), "18 months Tab is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBar1yrXpath), "1yr Tab is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBar2yrXpath), "2yr Tab is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBar3yrXpath), "3yr Tab is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBar4yrXpath), "4yr Tab is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesNavBar5yrXpath), "5yr Tab is not displayed");
    }

    @Override
    public void verifyAllTableSectionsUnderEachTerm() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableXpath), "Top Rates table is not displayed");
        clickElement(gicRenewalStep1RatesNavBar18MonthXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableHeaderLblXpath), "Non-cashable header is not displayed under 18 months");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableXpath), "Non-cashable Table is not displayed under 18 months");
        clickElement(gicRenewalStep1RatesNavBar1yrXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableHeaderLblXpath), "Cashable header is not displayed under 1yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableTableXpath), "Cashable Table is not displayed under 1yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableHeaderLblXpath), "Non-cashable header is not displayed under 1yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableTableXpath), "Non-cashable Table is not displayed under 1yr");
        clickElement(gicRenewalStep1RatesNavBar2yrXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableHeaderLblXpath), "Cashable header is not displayed under 2yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableTableXpath), "Cashable Table is not displayed under 2yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableHeaderLblXpath), "Non-cashable header is not displayed under 2yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableTableXpath), "Non-cashable Table is not displayed under 2yr");
        clickElement(gicRenewalStep1RatesNavBar3yrXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableHeaderLblXpath), "Cashable header is not displayed under 3yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableTableXpath), "Cashable Table is not displayed under 3yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableHeaderLblXpath), "Non-cashable header is not displayed under 3yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableTableXpath), "Non-cashable Table is not displayed under 3yr");
        clickElement(gicRenewalStep1RatesNavBar4yrXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableHeaderLblXpath), "Cashable header is not displayed under 4yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableTableXpath), "Cashable Table is not displayed under 4yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableHeaderLblXpath), "Non-cashable header is not displayed under 4yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableTableXpath), "Non-cashable Table is not displayed under 4yr");
        clickElement(gicRenewalStep1RatesNavBar5yrXpath);
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableHeaderLblXpath), "Cashable header is not displayed under 5yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashableTableXpath), "Cashable Table is not displayed under 5yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableHeaderLblXpath), "Non-cashable header is not displayed under 5yr");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1NonCashableTableXpath), "Non-cashable Table is not displayed under 5yr");
        clickElement(gicRenewalStep1RatesNavBarTopRatesXpath);
    }

    @Override
    public void verifyTheRatesTable() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableSelectColXpath), "Select column is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableNameColXpath), "Name column is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableDigitalRateXpath), "Digital Rate column is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableTermColXpath), "Term column is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableInterestColXpath), "Interest column is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RatesTableReturnXpath), "Expected Return column is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RateRiserMaxLinkXpath), "Rate Riser Max Link is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1RateRiserPlusLinkXpath), "Rate Riser Plus Link is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1BMOGicLinkXpath), "BMO GIC Link is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1BMOTDRLinkXpath), "BMO TDR Link is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep1CashRateRiserLinkXpath), "Cashable Rate Riser Link is not displayed");
    }

    @Override
    public void searchAndSelectDesiredGICByGICType(String gicName) throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalStep1RatesTableXpath,AutomationData.WAIT_TIME_5S);
        // Create the table instance
        Table ratesTable = new Table.Builder(gicRenewalStep1RatesTableXpath)
                .withHeaderColumns(gicRenewalStep1RatesTableHeadersXpath)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName("")
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        // Find the Row number in table having the expected GIC
        int rowNoWhereGicPresent = ratesTable.getRowNumberWithTextInASpecificColumn(gicName, step1RateTableCol2);
        // Select the radio button next to the expected GIC
        ratesTable.clickDesiredElementByColNameAndRowNum(step1RateTableCol2,rowNoWhereGicPresent, gicRenewalStep1RatesTableRadioButton);
    }

    @Override
    public void verifyGicStepperOnStepX(int currentStep) throws Exception {
        Takeover gicRenewalTakeover = new Takeover(By.xpath("//rid-gic-renewal"), 3);
        //Verify TakeOver Header
        gicRenewalTakeover.verifyTakeoverHeader(gicRenewalPageHeaderXpath, LocaleWeb.GICRenewal.renewGicPageHeader);
        //Verify Step Names
        gicRenewalTakeover.verifyStepLabelOnStepX(currentStep,
                gicRenewalStepperStepNameXpath,
                new String[]{
                        LocaleWeb.GICRenewal.renewGicStep1,
                        LocaleWeb.GICRenewal.renewGicStep2,
                        LocaleWeb.GICRenewal.renewGicStep3
                });
        //Verify Step counts
        gicRenewalTakeover.verifyStepTextOnStepX(currentStep,
                gicRenewalStepperLabelXpath,
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);

    }


    @Override
    public void selectDesiredGicFromMaturingGicsTable(String gicName) throws Exception {
        waitForElementToPresentAndDisplayed(gicRenewalStep1MaturingGicsTableXpath,AutomationData.WAIT_TIME_5S);
        // Create the table instance
        Table maturingGicsTable = new Table.Builder(gicRenewalStep1MaturingGicsTableXpath)
                .withHeaderColumns(gicRenewalStep1RatesTableHeadersXpath)
                .withBody(GlobalsWeb.tableBody)
                .withBodyRows(GlobalsWeb.tableRows)
                .withDescriptionColName("")
                .withHeaderColSortingIconAttribute(GlobalsWeb.tableSortIconAttribute)
                .withEmptyBody(GlobalsWeb.tableEmptyLocator)
                .build();
        // Find the Row number in table having the expected GIC
        int rowNoWhereGicPresent = maturingGicsTable.getRowNumberWithTextInASpecificColumn(gicName, step1MaturingGicsTableCol2);
        // Select the radio button next to the expected GIC
        maturingGicsTable.clickDesiredElementByColNameAndRowNum(step1MaturingGicsTableCol2,rowNoWhereGicPresent, gicRenewalStep1RatesTableRadioButton);
    }

    @Override
    public void verifyMaturityInstructionsSection() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalSelectPayoutTextXpath), "Select your maturity instructions text is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalAutoRolloverRadioBtnXpath), "Auto Rollover radio button and text  is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalPayToAcctRadioBtnXpath), "Pay to BMO Acct radio button and text  is not displayed");
    }

    @Override
    public void selectPayToBankAcctRadioButton() throws Exception {
        clickElement(gicRenewalPayToAcctRadioBtnXpath);
    }

    @Override
    public void selectAutoRolloverRadioButton() throws Exception {
        clickElement(gicRenewalPayToAcctRadioBtnXpath);
    }

    @Override
    public void verifySelectAccountDropDownNotDisplayed() throws Exception {
        Assert.assertFalse(isElementExistsOnScreenBy(gicRenewalAcctDropDownXpath), "Account dropdown is displayed");
    }

    @Override
    public void verifySelectAccountDropDownDisplay() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalSelectAcctTextXpath), "Select the account text  is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalBmoAcctDropDownTextXpath), "BMO Account text  is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalAcctDropDownXpath), "Account dropdown is not displayed");
    }

    @Override
    public void verifyContinueBtnIsDisabled() throws Exception {
        Assert.assertTrue(findElementBy(gicRenewalPgDisabledContinueBtnXpath).isDisplayed(), "Continue button is expected to be Disabled but it's Enabled");
    }

    @Override
    public void verifyContinueBtnIsEnabled() throws Exception {
        Assert.assertTrue(findElementBy(gicRenewalPgContinueBtnXpath).isEnabled(), "Continue button is expected to be Enabled but it's Disabled");
    }

    @Override
    public void selectAnAccountFromPayToBankDropdown(Integer AcctIndex) throws Exception {
        Select account = new Select(findElementBy(gicRenewalAcctDropDownXpath));
        account.selectByIndex(AcctIndex);
    }

    @Override
    public void verifyStep2ButtonSection() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep2ContinueBtnXpath), "Step2 GIC Renewal Continue button  is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep2BackBtnXpath), "Step2 GIC Renewal Back button  is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(gicRenewalStep2RenewGICBtnXpath), "Step2 GIC Renewal Renew GIC button is not displayed");
    }

    @Override
    public void clickBackButtonInStep2RenewalGICPage() throws Exception {
        clickElement(gicRenewalStep2BackBtnXpath);
    }

     @Override
    public void verifyStep2MaturingInvestmentDetailsSection() throws Exception {
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionHeader), "Step2 GIC Renewal Maturing Investment Header is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn1), "Step2 GIC Renewal maturing Investment section Current product is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn2), "Step2 GIC Renewal maturing Investment section Term is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn3), "Step2 GIC Renewal maturing Investment section Issue date is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn4), "Step2 GIC Renewal maturing Investment section Maturity date is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn5), "Step2 GIC Renewal maturing Investment section Interest rate is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn6), "Step2 GIC Renewal maturing Investment section Maturity amount is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn7), "Step2 GIC Renewal maturing Investment section Maturity instructions: is not displayed");
         Assert.assertTrue(isElementExistsOnScreenBy(step2MaturingInvestmentDetailsSectionColumn8), "Step2 GIC Renewal maturing Investment section Pay out instructions: is not displayed");
    }

    @Override
    public void verifyStep2ReinvestmentDetailsSection() throws Exception {
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionHeader), "Step2 GIC Renewal  ReInvestment section Header is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn1), "Step2 GIC Renewal  ReInvestment section Renewal Product is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn2), "Step2 GIC Renewal  ReInvestment section Term is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn3), "Step2 GIC Renewal  ReInvestment section Renewal amount is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn4), "Step2 GIC Renewal  ReInvestment section Maturity date is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn5), "Step2 GIC Renewal  ReInvestment section Interest frequency is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn6), "Step2 GIC Renewal  ReInvestment section Interest rate is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn7), "Step2 GIC Renewal  ReInvestment section Maturity instructions is not displayed");
        Assert.assertTrue(isElementExistsOnScreenBy(step2ReinvestmentDetailsSectionColumn8), "Step2 GIC Renewal  ReInvestment section Access to funds is not displayed");
    }
}
