package com.quantum.interfaces;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.AutomationData;
import cucumber.api.java.en.When;
import org.openqa.selenium.WebElement;

public interface RGMTSendMoneyInterface {

    /**
     * Click on last added contact on Overview Page
     *
     * @throws Exception
     */
    void clickOnLastAddedContact() throws Exception;

    /**
     * Verify Global money transfer Page
     *
     * @throws Exception
     */
    void verifyGMTPage() throws Exception;

    /**
     * Click Got It button
     *
     * @throws Exception
     */
    void clickGotItButton() throws Exception;

    /**
     * Verify Step 1 page in Transfer Money
     *
     * @throws Exception
     */
    void verifyStep1Page() throws Exception;

    /**
     * Verify From Account Inline Error
     *
     * @throws Exception
     */
    void verifyFromAccountInlineError() throws Exception;

    /**
     * Verify You send Inline Error in Forward FX Quote
     *
     * @throws Exception
     */
    void verifyYouSendInlineError() throws Exception;

    /**
     * Click Reverse FX Quote button
     *
     * @throws Exception
     */
    void clickFXQuoteButton() throws Exception;

    /**
     * Verify They Receive Inline Error in Reverse FX Quote
     *
     * @throws Exception
     */
    void verifyTheyReceiveInlineError() throws Exception;

    /**
     * Verify Reason for Sending Inline Error
     *
     * @throws Exception
     */
    void verifyReasonForSendingInlineError() throws Exception;

    /**
     * Select "1" Account in DropDown
     *
     * @throws Exception
     */
    void selectAccountInDropDown(int index) throws Exception;

    /**
     * Select "1" Reason in DropDown
     *
     * @throws Exception
     */
    void selectReasonInDropDown(int index) throws Exception;

    /**
     * Select "1" Nationality in DropDown
     *
     * @throws Exception
     */
    void selectNationalityInDropDown(int index) throws Exception;

    /**
     * Select "1" Source Of Income in DropDown
     *
     * @throws Exception
     */
    void selectSenderSourceOfIncomeInDropDown(int index) throws Exception;

    /**
     * Select "1" Occupation in DropDown
     *
     * @throws Exception
     */
    void selectOccupationInDropDown(int index) throws Exception;

    /**
     * Enter amount in Forward and Reverse FX Quote
     *
     * @throws Exception
     */
    void enterAmount(String amount) throws Exception;

    /**
     * Verify min limit inline error in Forward FX Quote
     *
     * @throws Exception
     */
    void verifyMinLimitInlineErrorInForward() throws Exception;

    /**
     * Verify min limit inline error in Reverse FX Quote
     *
     * @throws Exception
     */
    void verifyMinLimitInlineErrorInReverse() throws Exception;

    /**
     * Verify max limit inline error in Forward FX Quote
     * <p>
     * throws Exception
     */
    void verifyMaxLimitInlineErrorInForward() throws Exception;

    /**
     * Verify max limit inline error in Reverse FX Quote
     * <p>
     * throws Exception
     */
    void verifyMaxLimitInlineErrorInReverse() throws Exception;

    /**
     * Select "1" Alert in DropDown
     * <p>
     * throws Exception
     */
    void selectAlertInDropDown(int index) throws Exception;

    /**
     * Click Exchange button
     * <p>
     * throws Exception
     */
    void clickExchangeButton() throws Exception;

    /**
     * Verify Step 2 Page in Transfer Money
     * <p>
     * throws Exception
     */
    void verifyStep2Page() throws Exception;

    /**
     * Verify Yellow Banner
     * <p>
     * throws Exception
     */
    void verifyYellowBanner() throws Exception;

    /**
     * Verify how much they will receive money in foreign currency
     * <p>
     * throws Exception
     */
    void verifyHowMuch() throws Exception;


    /**
     * Verify how much they need to send local currency
     * <p>
     * throws Exception
     */
    //void verifyTheyReciev() throws Exception;
    void verifyHowMuchTheyReceive() throws Exception;

    /**
     * Verify Exchange rate
     * <p>
     * throws Exception
     */
    void verifyExchangeRate() throws Exception;

    /**
     * Click back button
     * <p>
     * throws Exception
     */
    void clickBackButtonInRgmt() throws Exception;

    /**
     * Verify Step 3 Page in Transfer Money
     * <p>
     * throws Exception
     */
    void verifyStep3Page() throws Exception;

    /**
     * Click Check Status Button
     * <p>
     * throws Exception
     */
    void clickCheckStatus() throws Exception;

    /**
     * Search and Click last added contact name on RGMT history page
     * <p>
     * throws Exception
     */
    void searchAndClickLastContact() throws Exception;

    /**
     * Verify Transfer Details Page on Money transfer history
     * <p>
     * throws Exception
     */
    void verifyTransferDetailsPage() throws Exception;

    /**
     * Click Money transfer history link
     * <p>
     * throws Exception
     */
    void clickLink() throws Exception;

    /**
     * enter Sender Phone Number
     * <p>
     * throws Exception
     */
    void enterSenderPhoneNumber(String phoneNumber) throws Exception;

    /**
     * select Purpose of Payment
     * <p>
     * throws Exception
     */
    void selectPurposeOfPayment(String purposeOfPayment) throws Exception;

    /**
     * select Nationality
     * <p>
     * throws Exception
     */
    void selectNationality(String nationality) throws Exception;

    /**
     * select Sender Source Of Income
     * <p>
     * throws Exception
     */
    void selectSenderSourceOfIncome(String sourceOfIncome) throws Exception;

    /**
     * select Sender Information in Transfer Screen
     * <p>
     * throws Exception
     */
    void enterSenderInfoInTransferScreen() throws Exception;


    /**
     * Enter Occupation in Transfer Screen
     * <p>
     * throws Exception
     */
    void selectOccupation(String occupation) throws Exception;

    /**
     * Verify Transaction Fees Amount for BMO Harris Account in Step 1 Page
     * <p>
     * throws Exception
     */
    void verifyStep1PageWithOutTransactionFees() throws Exception;

    /**
     * Verify Transaction Fees Amount for BMO Harris Account in Step 2 Page
     * <p>
     * throws Exception
     */
    void verifyStep2PageWithOutTransactionFees() throws Exception;

    /**
     * Verify Transaction Fees Amount for BMO Harris Account in Step 3 Page
     * <p>
     * throws Exception
     */
    void verifyStep3PageWithOutTransactionFees() throws Exception;
}


