package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertTrue;

public class TermsAndConditions extends PageObject_Base {

    private final String winHandleBefore;
    private final String pageTitle;

    private static By takeOverTermsPage = By.xpath("//ion-app");
    private static By tcBMOLogo = By.id("hn-bmo-logo");
    private static By tcBMOTitle = By.xpath(".//*[@class='fdc-heading1 ng-star-inserted']");
    private static By tcBMOPrintBtn = By.xpath(".//fdc-link[@icon='printer']");
    private static By tcBMOPrivacyFooter = By.xpath(".//*[contains(@id, 'fn-privacy__terms-conditions')]");

    public TermsAndConditions(String winHandleBefore, String pageTitle) {
        this.winHandleBefore = winHandleBefore;
        this.pageTitle = pageTitle;
    }

    public void validateTCPage() throws Exception {
       /* Will be 2 window handles opened after clicking on terms and conditions page.
          Before clicking on TC page existing window handle is saved to come back
          Parsing the array to get the last window handle and to move to terms and condition page*/
        for (String winHandle : getDriver().getWindowHandles()) {
            if (!winHandle.equals(this.winHandleBefore))
                getDriver().switchTo().window(winHandle);
        }
//        WebElement logo = getElementChainedByAndTime(takeOverTermsPage, tcBMOLogo, AutomationData.WAIT_TIME_20S);
//        verifyElementAttributeText(logo, "title", LocaleWeb.Header.headerLogoLabelNotClickable);

        WebElement tcTitle = getElementChainedByAndTime(takeOverTermsPage, tcBMOTitle, AutomationData.WAIT_TIME_10S);
        verifyInnerText(tcTitle, this.pageTitle, true);

        WebElement tcPrint = getElementChainedByAndTime(takeOverTermsPage, tcBMOPrintBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(tcPrint, LocaleWeb.TermsAndConditions.printBtnTxt, true);

        WebElement tcBmoFooter = getElementChainedByAndTime(takeOverTermsPage, tcBMOPrivacyFooter, AutomationData.WAIT_TIME_3S);
        verifyInnerText(tcBmoFooter, LocaleWeb.Footer.footerPrivacyText, true);

        String currentURL = getDriver().getCurrentUrl();
        assertTrue(currentURL.contains(LocaleWeb.TermsAndConditions.urlTCTxt), " TC page url contains text " + LocaleWeb.TermsAndConditions.urlTCTxt);

        getDriver().switchTo().window(winHandleBefore);

    }

    public void validateTCEStatementsPage() throws Exception {
       /* Will be 2 window handles opened after clicking on terms and conditions page.
          Before clicking on TC page existing window handle is saved to come back
          Parsing the array to get the last window handle and to move to terms and condition page*/
        for (String winHandle : getDriver().getWindowHandles()) {
            if (!winHandle.equals(this.winHandleBefore))
                getDriver().switchTo().window(winHandle);
        }

        WebElement tcTitle = getElementChainedByAndTime(takeOverTermsPage, tcBMOTitle, AutomationData.WAIT_TIME_10S);
        verifyInnerText(tcTitle, LocaleWeb.TermsAndConditions.TCEstatementTitleTXT, true);

        WebElement tcPrint = getElementChainedByAndTime(takeOverTermsPage, tcBMOPrintBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(tcPrint, LocaleWeb.TermsAndConditions.printBtnTxt, true);

        WebElement tcBmoFooter = getElementChainedByAndTime(takeOverTermsPage, tcBMOPrivacyFooter, AutomationData.WAIT_TIME_3S);
        verifyInnerText(tcBmoFooter, LocaleWeb.Footer.footerPrivacyText, true);

        String currentURL = getDriver().getCurrentUrl();
        assertTrue(currentURL.contains(LocaleWeb.TermsAndConditions.urlTCEStatementTxt), " TC page url contains text " + LocaleWeb.TermsAndConditions.urlTCEStatementTxt);

        getDriver().switchTo().window(winHandleBefore);

    }
}
