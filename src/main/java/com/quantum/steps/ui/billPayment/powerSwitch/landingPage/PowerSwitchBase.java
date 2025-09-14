package com.quantum.steps.ui.billPayment.powerSwitch.landingPage;

import com.quantum.interfaces.PowerSwitchInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.apache.commons.lang.NotImplementedException;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.ArrayList;

public abstract class PowerSwitchBase extends PageObject_Base implements PowerSwitchInterface {
    public static String addressValidationFailureErrorCodeTxt = "PWS/OLB/101";
    public static String primaryPhoneValidationFailureErrorCodeTxt = "PWS/OLB/103";

    private By powerSwitchScreenHeaderXpath = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.PowerSwitch.powerSwithcScreenHeadertxt));
    private By fullPageContentXpath = By.xpath("//app-powerswitch//div[@class='content']");
    private By breadcrumbLinkXpath = By.xpath("//fdc-breadcrumb//a");
    private By powerSwitchExternalLinkXpath = By.xpath("//*[@name='external-link']");
    private By profileLinkXpath = By.xpath(String.format("//*[contains(text(),'%s')]//ancestor::a", LocaleWeb.PowerSwitch.profileTxt));
    private By powerSwitchErrorBannerXpath = By.xpath("//*[@id=\"powerswitch-banner-danger\"]");
    private String billPayWebUrl = "tab=make-bill-pay";
    private String powerSwitchWebUrl = "source=bill-pay";
    private String profilePageWebUrl = "profile/landing";
    private String externalPowerSwitchURL = "Customer/LoadCustomerProfile";


    @Override
    public void verifyPowerSwitchScreenHeader() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(powerSwitchScreenHeaderXpath, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(powerSwitchScreenHeaderXpath).getText().equals(LocaleWeb.PowerSwitch.powerSwithcScreenHeadertxt), "Header title for Enter details is not matched");
    }

    @Override
    public void verifyPowerSwitchScreenContent() throws Exception {
        //Storing expected PowerSwitch description content in the arraylist.
        ArrayList<String> listOfTxtToVerify = new ArrayList<>();
        listOfTxtToVerify.add(LocaleWeb.PowerSwitch.pageContent1);
        listOfTxtToVerify.add(LocaleWeb.PowerSwitch.pageContent2);
        listOfTxtToVerify.add(LocaleWeb.PowerSwitch.pageContent3);
        listOfTxtToVerify.add(LocaleWeb.PowerSwitch.pageContent4);

        waitForElementToPresentAndDisplayed(fullPageContentXpath, AutomationData.WAIT_TIME_60S);
        //Getting complete content of the page and removing new line character.
        String pageContent = findElementBy(fullPageContentXpath).getAttribute("innerText").replace("\n", "");
        //Verifying expected PowerSwitch description is present in the page.
        for (String itemToVerify : listOfTxtToVerify) {
            Logger.logComment(String.format("Verifying TXT '%s' on Additional Info Card", itemToVerify));
            Assert.assertTrue(pageContent.contains(itemToVerify), String.format(
                    "Expected txt '%s' not found in actual text '%s'", itemToVerify, pageContent));
        }
    }

    @Override
    public void verifyPowerSwitchExternalLinkIsPresent() throws Exception {
        waitForElementToPresentAndDisplayed(profileLinkXpath, AutomationData.WAIT_TIME_60S);
        //Checking if the PowerSwitch link is present on the page.
        Assert.assertTrue(common.checkElementPresentOrNotAfter(powerSwitchExternalLinkXpath), "PowerSwitch external link is not present");
    }

    @Override
    public void verifyPowerSwitchExternalLinkIsNotPresent() throws Exception {
        //Checking if the PowerSwitch link is not present on the page.
        Assert.assertFalse(common.checkElementPresentOrNotAfter(powerSwitchExternalLinkXpath), "PowerSwitch external link is present");
    }

    @Override
    public void clickOnPowerSwitchExternalLink() throws Exception {
        waitForElementToPresentAndDisplayed(powerSwitchExternalLinkXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(powerSwitchExternalLinkXpath).click();
    }

    @Override
    public void verifyDynamicBreadcrumbLabelAndNavigation() throws Exception {
        String breadcrumbLinkContent = findElementBy(breadcrumbLinkXpath).getAttribute("innerText");
        if (isBrowserLinkContainsUrl(powerSwitchWebUrl)) {
            Assert.assertTrue(breadcrumbLinkContent.contains(LocaleWeb.PowerSwitch.breadcrumbBillPaymentTxt), String.format(
                    "Expected txt '%s' not found in actual text '%s'", LocaleWeb.PowerSwitch.breadcrumbBillPaymentTxt, breadcrumbLinkContent));
            //Verify clicking on breadcrumb link redirects to Bill payment page.
            clickOnBreadCrumbLink();
            verifyLinkNavigation(billPayWebUrl);
        } else {
            //For now, another launch point for PowerSwitch is not yet developed in the application.
            throw new NotImplementedException("logic to deal with PowerSwitch launch point from BankService is not yet implemented");
        }
    }

    @Override
    public void verifyProfileLink() throws Exception {
        clickOnProfileLink();
        verifyLinkNavigation(profilePageWebUrl);
    }

    @Override
    public void verifyExternalPowerSwitchURL() throws Exception {
        verifyLinkNavigation(externalPowerSwitchURL);
    }

    @Override
    public void clickOnBreadCrumbLink() throws Exception {
        waitForElementToPresentAndDisplayed(breadcrumbLinkXpath, AutomationData.WAIT_TIME_60S);
        findElementBy(breadcrumbLinkXpath).click();
    }

    @Override
    public void clickOnProfileLink() throws Exception {
        waitForElementToPresentAndDisplayed(profileLinkXpath, AutomationData.WAIT_TIME_60S);
        common.scrollAndClickElement(profileLinkXpath);
    }

    @Override
    public void verifyAddressValidationFailureErrorBanner() throws Exception {
        waitForElementToPresentAndDisplayed(powerSwitchErrorBannerXpath, AutomationData.WAIT_TIME_60S);
        //Getting the error banner text include message and code
        String errorBanner = findElementBy(powerSwitchErrorBannerXpath).getText();
        //Verifying expected PowerSwitch address validation failure error message and code is present in the page.
        Logger.logComment(String.format("Verifying PowerSwitch Address Validation Failure Banner Error Message", LocaleWeb.PowerSwitch.addressValidationFailureErrorMessageTxt));
        Assert.assertTrue(errorBanner.contains(LocaleWeb.PowerSwitch.addressValidationFailureErrorMessageTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.PowerSwitch.addressValidationFailureErrorMessageTxt, errorBanner));
        Logger.logComment(String.format("Verifying PowerSwitch Address Validation Failure Banner Error Code", PowerSwitchBase.addressValidationFailureErrorCodeTxt));
        Assert.assertTrue(errorBanner.contains(PowerSwitchBase.addressValidationFailureErrorCodeTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", PowerSwitchBase.addressValidationFailureErrorCodeTxt, errorBanner));
    }

    @Override
    public void verifyPrimaryPhoneValidationFailureErrorBanner() throws Exception {
        waitForElementToPresentAndDisplayed(powerSwitchErrorBannerXpath, AutomationData.WAIT_TIME_60S);
        //Getting the error banner text include message and code
        String errorBanner = findElementBy(powerSwitchErrorBannerXpath).getText();
        //Verifying expected PowerSwitch primary phone (missing home phone) validation failure error message and code is present in the page.
        Logger.logComment(String.format("Verifying PowerSwitch Primary Phone Validation Failure Banner Error Message", LocaleWeb.PowerSwitch.primaryPhoneValidationFailureErrorMessageTxt));
        Assert.assertTrue(errorBanner.contains(LocaleWeb.PowerSwitch.primaryPhoneValidationFailureErrorMessageTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.PowerSwitch.primaryPhoneValidationFailureErrorMessageTxt, errorBanner));
        Logger.logComment(String.format("Verifying PowerSwitch Address Validation Failure Banner Error Code", PowerSwitchBase.primaryPhoneValidationFailureErrorCodeTxt));
        Assert.assertTrue(errorBanner.contains(PowerSwitchBase.primaryPhoneValidationFailureErrorCodeTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", PowerSwitchBase.primaryPhoneValidationFailureErrorCodeTxt, errorBanner));
    }

    @Override
    public void verifyAllAccountsNotEligibleErrorBanner() throws Exception {
        waitForElementToPresentAndDisplayed(powerSwitchErrorBannerXpath, AutomationData.WAIT_TIME_60S);
        //Getting the error banner text include message
        String errorBanner = findElementBy(powerSwitchErrorBannerXpath).getText();
        //Verifying expected PowerSwitch all accounts not eligible failure error message is present in the page.
        Logger.logComment(String.format("Verifying PowerSwitch All Accounts Not Eligible Banner Error Message", LocaleWeb.PowerSwitch.allAccountsNotEligibleErrorMessageTxt));
        Assert.assertTrue(errorBanner.contains(LocaleWeb.PowerSwitch.allAccountsNotEligibleErrorMessageTxt), String.format(
                "Expected txt '%s' not found in actual text '%s'", LocaleWeb.PowerSwitch.allAccountsNotEligibleErrorMessageTxt, errorBanner));
    }
}
