package com.quantum.steps.ui.emt.autoDeposit.form;

import com.quantum.locale.LocaleOLB;
import com.quantum.steps.Logger;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AutoDepositFormOLB extends AutoDepositFormBase {
    public final String autoDepositRegisterSetUpTextXpath = "//*[@id='manage_autodeposit']/fieldset/div[1]/p";
    public static String autoDepositEmailLabelID = "etADR_Email";
    public static String autoDepositEmailFieldXpath = "//*[@id='manage_autodeposit']/fieldset/span[3]";
    public static String accountID = "etADR_AccountSelect";
    private static String customerNameLocator = "//*[contains(@for, 'etADR_Name')]";
    public final String registerBtnID = "//*[@id='btnAddAutoDepositRegistration']/span[1]";
    public final String errorMessageID = "generalErrorMsg";
    public final String autoDepositNoteXpath = "//*[@class='autoDepositNameNote']";

    protected static String registerLabel = LocaleOLB.AutoDeposit.registerLabel;
    protected static String emailAddressText = LocaleOLB.AutoDeposit.emailAddressText;
    public final String errorMessageText = LocaleOLB.AutoDeposit.errorMessageText;
    public final String AD_Registration_Text_3 = LocaleOLB.AutoDeposit.adRegistrationText3;
    public final String autoDepositNoteText = LocaleOLB.AutoDeposit.autoDepositNoteText;
    public static final String EMAIL_FORMAT_REGEX = "^(.+)@(.+)$";


    @Override
    public void waitForAutoDepositRegistrationForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectYesAndVerifyADRegistrationFlow() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectNoAndVerifyADRegistrationFlow() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectXToCloseADRegistrationForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyRetailCustomerNameExists() throws Exception {
        Logger.logAction("Verifying customer name exist on the AD registration form");
        String legalName = getCustomerName();
        Logger.logComment(String.format("Retail Customer name shown : '%s'", legalName));
        Assert.assertTrue(!StringUtils.isEmpty(legalName), String.format("Legal Name is empty '%s'", legalName));
        Assert.assertTrue(!StringUtils.isBlank(legalName), String.format("Legal Name is blank '%s'", legalName));
    }

    @Override
    public void verifySmallBusinessCustomerNameExists() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAutoDepositRegistrationForm() throws Exception {
        Logger.logAction("Verifying Auto Deposit registration form");
        verifyNotesAndHelperTextExists();
        Assert.assertTrue(isRegisterButtonDisplayed(), "Register button is not available");
        Assert.assertTrue(isAccountNotPopulated(), "Account not populated");
    }

    @Override
    public void verifyEmailPrePopulated() throws Exception {
        Logger.logAction("Verifying email address is pre-populated on the Auto Deposit registration form");
        String emailValue = getEmail();
        verifyElementXpathHasText(autoDepositEmailFieldXpath, emailAddressText);
        Assert.assertTrue(!isEmailNotPopulated(emailValue), "Email field is populated");
        Assert.assertTrue(isEmailValidFormat(emailValue), "Email value format is correct");
    }

    @Override
    public String getEmail() throws Exception {
        String emailValue;
        emailValue = findElementByID(autoDepositEmailLabelID).getAttribute("value");
        Logger.logComment("Email before format: " + emailValue);
        return emailValue;
    }

    @Override
    public String getADFormAccountValue() throws Exception {
        throw new Exception("No Implementation please delete in future");
    }

    @Override
    public void verifyEmailOnAutoDepositRegistrationForm(String email) throws Exception {
        String emailInForm = getEmail();
        Assert.assertEquals(email, emailInForm, "Email displayed on Auto Deposit registration form does not match" + "1 " + email + "2 " + emailInForm);
    }

    @Override
    public void verifyEmailNotEnteredError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAccountNotSelectedError() throws Exception {
        verifyElementIDHasText(errorMessageID, errorMessageText);
    }

    @Override
    public void verifyADRegistrationFormErrors() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectEmailOnADRegistrationForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectRegister() throws Exception {
        findElementByXpath(registerBtnID).click();
    }

    @Override
    public void waitForEmailOfAutoDepositRegistrationForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void cancelEditEmail() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectDoneOnEditEmail() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterEmailToEdit(String email) throws Exception {
        enterTextByID(autoDepositEmailLabelID, email);

    }

    @Override
    public void clearEmailInEditForm() throws Exception {
        clearTextByID(autoDepositEmailLabelID);
    }

    @Override
    public void verifyEmptyErrorOnEmailEditForm() throws Exception {
        verifyElementIDHasText(errorMessageID, errorMessageText);
    }

    @Override
    public void verifyIncorrectErrorOnEmailEditForm() throws Exception {
        verifyElementIDHasText(errorMessageID, errorMessageText);
    }

    @Override
    public void verifyRegisteredErrorOnEmailEditForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickCancelToCloseADRegistrationForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnLeaveBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterEmail(String email) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAccountOnADForm(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEditADForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickUpdate() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectAccountOnEditADForm(int index) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void enterDuplicateEmailOnADForm() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyDuplicateEmailEnteredError() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    /**
     * Check notes and helper text exists.
     *
     * @throws Exception
     */
    private void verifyNotesAndHelperTextExists() throws Exception {
        Logger.logAction("Verify 'Note' and helper texts are displayed and content matches");
        verifyElementXpathHasText(autoDepositRegisterSetUpTextXpath, AD_Registration_Text_3);
        verifyElementXpathHasText(autoDepositNoteXpath, autoDepositNoteText);
    }

    /**
     * Check if Register button is shown
     *
     * @return true if Register button available else false
     * @throws Exception
     */
    private boolean isRegisterButtonDisplayed() throws Exception {
        return isElementExistsOnScreenByXpath(registerBtnID);
    }

    /**
     * Check if Account is empty
     *
     * @return true if Account is empty and not populated, else false
     * @throws Exception
     */
    private boolean isAccountNotPopulated() throws Exception {
        Logger.logAction("Checking Account field is populated or not");
        String accountValue = getElementTextByID(accountID);
        //TODO: update this logic so that we handle the checking of empty account field
        return (!accountValue.contains(" - "));
    }

    /**
     * Check if Email is empty
     *
     * @return true if Email is empty and not populated, else false
     * @throws Exception
     */
    private boolean isEmailNotPopulated(String emailValue) throws Exception {
        Logger.logAction("Checking Email field is populated or not");
        return ((emailValue.length() < 4) && !emailValue.contains("@"));
    }

    /**
     * Check if Email format is valid
     *
     * @return true if Email format valid else false
     * @throws Exception
     */
    private boolean isEmailValidFormat(String emailValue) throws Exception {
        Logger.logAction("Checking Email format");
        Pattern pattern = Pattern.compile(EMAIL_FORMAT_REGEX);
        Matcher matcher = pattern.matcher(emailValue);
        return matcher.matches();
    }

    /**
     * Gets customer name from Auto Deposit registration form
     *
     * @return
     * @throws Exception
     */
    private String getCustomerName() throws Exception {
        Logger.logAction("Getting customer Legal name from Autodeposit Registration form");
        String customerName = getElementTextByXPath(customerNameLocator);
        Logger.logComment(String.format("Customer Name in Auto Deposit Registration for: %s", customerName));
        return customerName;
    }
}