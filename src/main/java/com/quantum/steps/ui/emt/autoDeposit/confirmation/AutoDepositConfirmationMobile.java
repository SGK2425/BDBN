package com.quantum.steps.ui.emt.autoDeposit.confirmation;

import com.quantum.interfaces.AutoDepositConfirmationInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleMobile;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMobile;
import org.openqa.selenium.By;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

public class AutoDepositConfirmationMobile extends AutoDepositConfirmationBase {

    // Screen text
    private static String confirmationAccountText = LocaleMobile.AutoDeposit.confirmationAccountText;
    private static String almostDoneText = LocaleMobile.AutoDeposit.almostDoneText;
    private static String checkInboxText = LocaleMobile.AutoDeposit.checkInboxText;
    private static String youGetEmailText = LocaleMobile.AutoDeposit.youGetEmailText;
    private static String gotItButtonText = LocaleMobile.AutoDeposit.gotItButtonText;
    private static String confirmationTextOnceYouVerify = LocaleMobile.AutoDeposit.confirmationTextOnceYouVerify;

    private static String almostDoneLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, almostDoneText);
    private static String checkInboxLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, checkInboxText);
    private static String youGetEmailLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, youGetEmailText);
    private static String gotItButtonLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, gotItButtonText);
    private static String confirmationTextOnceYouVerifyLocator = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, confirmationTextOnceYouVerify);

    // Locators
    private static String accountLocator  = String.format("//*[contains(%s,'%s')]", CommonFunctionsMobile.idType, confirmationAccountText);
    private static final By successNotificationBanner = By.xpath("//*[@id='mah-ll-success-notification']/div");
    private static final By successNotificationCloseButtonXpath = By.xpath(".//button/fdc-icon/*[contains(@class,'close')]");

    @Override
    public void waitForAutoDepositConfirmationScreen() throws Exception {
        waitForElementToLoadByLocator(almostDoneText);
    }

    @Override
    public void verifyConfirmationScreen() throws Exception {
        common.waitForLoadingIndicatorToDisappear();

        String expectedText = getElementText(almostDoneLocator);
        Assert.assertTrue(expectedText.contains(almostDoneText), String.format("Text mismatch, expected - '%s', actual - '%s'", expectedText, almostDoneText));

        expectedText = getElementText(checkInboxLocator);
        Assert.assertTrue(expectedText.contains(checkInboxText), String.format("Text mismatch, expected - '%s', actual - '%s'", expectedText, checkInboxText));

        expectedText = getElementText(youGetEmailLocator);
        Assert.assertTrue(expectedText.contains(youGetEmailText), String.format("Text mismatch, expected - '%s', actual - '%s'", expectedText, youGetEmailText));

        scrollToFindElementByLabel(gotItButtonText);
        expectedText = getElementText(gotItButtonLocator);
        Assert.assertTrue(expectedText.contains(gotItButtonText), String.format("Text mismatch, expected - '%s', actual - '%s'", expectedText, gotItButtonText));
    }

    @Override
    public void selectGotItButton() throws Exception {
        scrollDown(2);
        selectButtonByName(gotItButtonText);
        common.waitForLoadingIndicatorToDisappear();
        autoDepositList.waitForManageAutoDepositListScreen();
    }

    @Override
    public void registerAndVerifyEmailAndAccountOnConfirmation() throws Exception {
        String emailOnForm = autoDepositForm.getEmail();
        String accountOnForm = autoDepositForm.getADFormAccountValue();

        autoDepositForm.selectRegister();
        waitForAutoDepositConfirmationScreen();
        verifyConfirmationScreen();

        String confirmationEmailAndAccount = findElementByLoc(confirmationTextOnceYouVerifyLocator).getAttribute("name");
        String accountOnConfirmation = getADConfirmationAccountValue();

        Assert.assertTrue(confirmationEmailAndAccount.contains(emailOnForm),
                String.format("Email on form '%s' does not match with confirmation screen '%s'", emailOnForm, confirmationEmailAndAccount));
        Assert.assertTrue(confirmationEmailAndAccount.contains(accountOnForm),
                String.format("Account on form '%s' does not match with confirmation screen '%s'", accountOnForm, confirmationEmailAndAccount));
        Assert.assertTrue(accountOnConfirmation.equalsIgnoreCase(accountOnForm),
                String.format("Account on form '%s' does not match with confirmation screen '%s'", accountOnForm, accountOnConfirmation));
    }

    @Override
    public void verifyAutoDepositConfirmationBanner() throws Exception {
        waitForElementToPresentAndDisplayed(successNotificationBanner, AutomationData.WAIT_TIME_60S);
        String bannerContent = findElementBy(successNotificationBanner).getAttribute("innerText").trim();
        waitForElementToPresentAndDisplayed(new ByChained(successNotificationBanner, successNotificationCloseButtonXpath), AutomationData.WAIT_TIME_60S);
        String[] expectedAccount = autoDeposits.getAccount().split("::");
        String expectedBanner = String.format(LocaleWeb.AutoDeposit.autoDepositConfirmationTxt, autoDeposits.getEmail(), replaceNBSP(expectedAccount[0]).replaceAll("     ", " "));
        String accountName = String.format("%s %s", expectedAccount[0].replaceAll("[^\\p{IsAlphabetic}]", ""), expectedAccount[1]);
        Logger.logComment(String.format("Account Name : '%s'", accountName));
        autoDeposits.setAccount(accountName);
        autoDepositConfirmation.addToAutoDepositsObject();
        Logger.logComment(String.format("Verifying the banner content: '%s'", expectedBanner));
        Assert.assertTrue(bannerContent.contains(expectedBanner),
                String.format("'%s' expected Banner content not matching actual banner '%s'", expectedBanner, bannerContent));
        clickElement(new ByChained(successNotificationBanner, successNotificationCloseButtonXpath));
    }

    /**
     * Get the Account details from Auto Deposit Confirmation screen
     * @return account value after formatting to match with AD form
     * @throws Exception
     */
    private String getADConfirmationAccountValue() throws Exception {
        Logger.logAction("Get the Account Value from AutoDeposit Confirmation screen");
        //  Account needs to be obtained from locator --> //*[@text="once you verify, all interac e-transfers to steave@bmo.ca will now be automatically deposited in chequing dash 9 9 6 8."]
        String accountNonFormattedValue =  findElementByXpath(accountLocator).getText();
        Logger.logComment("AD account value in non formatted form: " + accountNonFormattedValue);
        String accountValue;

        //chequing dash 9 9 6 8
        accountValue = accountNonFormattedValue.split(confirmationAccountText)[1];  //confirmationAccountText = "will now be automatically deposited in";

        //chequing - 9 9 6 8
        accountValue = accountValue.replace(LocaleBase.Commons.accountDelimiterDash, "-");

        //chequing-9968.
        accountValue = accountValue.replace(" ", "");

        accountValue = accountValue.substring(0, accountValue.length() - 1);

        accountValue = accountValue.replace("-", " - ");

        Logger.logComment(String.format("Account value in AD Confirmation screen: %s", accountValue));

        // Returns values in format: chequing-9968
        return accountValue;
    }
}
