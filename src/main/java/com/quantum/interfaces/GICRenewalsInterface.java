//Created by Kishore Das - 19th Jul 2022
package com.quantum.interfaces;

public interface GICRenewalsInterface {

    /**
     * To click on the GIC Renewal banner
     * @throws Exception
     */
    void clickOnGICRenewalBanner() throws Exception;

    /**
     * To validate that the appropriateness page is displayed in GIC renewal flow
     * @throws Exception
     */
    void waitForAppropriatenessPageToBeDisplayed() throws Exception;

    /**
     * To validate all elements and content present in the appropriateness page
     * @throws Exception
     */
    void verifyAllElementsInAppropriatenessPage() throws Exception;

    /**
     * To click on Cancel button present in the appropriateness page
     * @throws Exception
     */
    void clickOnCancelBtn() throws Exception;

    /**
     * To click on Continue button present in the appropriateness page
     * @throws Exception
     */
    void clickOnContinueBtn() throws Exception;

    /**
     * To validate that the stepper & page header in StepX of 3 of GIC renewal flow
     * @throws Exception
     */
    void verifyGicStepperOnStepX(int currentStep) throws Exception;

    /**
     * To validate the Term navigation Bar in Step1 of 3 of GIC renewal flow
     * @throws Exception
     */
    void verifyTheTermNavBar() throws Exception;

    /**
     * To validate all the tables and sections present under each Term of Rates Table section
     * @throws Exception
     */
    void verifyAllTableSectionsUnderEachTerm() throws Exception;

    /**
     * To validate all the components present under the Top Rates Table section
     * @throws Exception
     */
    void verifyTheRatesTable() throws Exception;

    /**
     * This method will allow to search for a particular GIC by it's name and select it from the Rates table
     * @throws Exception
     */
    void searchAndSelectDesiredGICByGICType(String GICName) throws Exception;

    /**
     * This method will allow to search for a particular GIC by it's name and select it from the Maturing GICs table
     * @throws Exception
     */
    void selectDesiredGicFromMaturingGicsTable(String gicName) throws Exception;

    /**
     * This method will validate the texts and radio buttons presence on selection of GIC from rates table
     * @throws Exception
     */
    void verifyMaturityInstructionsSection() throws Exception;

    /**
     * This method is for selecting the Pay to my Bank Account Radio button
     * @throws Exception
     */
    void selectPayToBankAcctRadioButton() throws Exception;

    /**
     * This method is for selecting the Auto ROllover Radio button
     * @throws Exception
     */
    void selectAutoRolloverRadioButton() throws Exception;

    /**
     * This method is to validate the Select the Account static text and visibility of the Account drop down
     * @throws Exception
     */
    void verifySelectAccountDropDownDisplay() throws Exception;

    /**
     * This method is to validate that the Account drop down is not displayed
     * @throws Exception
     */
    void verifySelectAccountDropDownNotDisplayed() throws Exception;

    /**
     * This method is to validate that Continue button is disabled
     * @throws Exception
     */
    void verifyContinueBtnIsDisabled() throws Exception;

    /**
     * This method is to validate that Continue button is Enabled
     * @throws Exception
     */
    void verifyContinueBtnIsEnabled() throws Exception;

    /**
     * This method is to select an account from Pay to my bank account dropdown based on index
     * @throws Exception
     */
    void selectAnAccountFromPayToBankDropdown(Integer AcctIndex) throws Exception;


    /**
     * To validate the Header page of GIC renewal flow
     * @throws Exception
     */
    void verifyStep1GicRenewalPageHeader() throws Exception;

    /**
     * To validate the Note section of Step1 of GIC renewal page
     * @throws Exception
     */
    void verifyNoteSection() throws Exception;

    /**
     * This method will verify the column section of maturing investment section in step1 of renew GIC table.
     * @throws Exception
     */
    void verifyMaturityInvestmentSection() throws Exception;

    /**
     * This method will verify the content of Choose your investment section in step1 of renewal GIC
     * @throws Exception
     */
    void verifyChooseYourInvestmentSectionContents() throws Exception;

    /**
     * This method will click the continue button in step1 of renewal GIC flow
     * @throws Exception
     */
    void waitForStep2ofRenewalGICPage() throws Exception;

    /**
     * This method will verify the step2 of maturing Investment Details section
     * @throws Exception
     */
    void verifyStep2MaturingInvestmentDetailsSection() throws Exception;

    /**
     * This method will verify the step2 of Reinvestment Details section
     * @throws Exception
     */
    void verifyStep2ReinvestmentDetailsSection() throws Exception;

    /**
     * This method will verify the existense of Back, cancel and Renew GIC button in step2 of Renewal GIC flow.
     * @throws Exception
     */
    void verifyStep2ButtonSection() throws Exception;

    /**
     * This method will click the button in step2 of Renewal GIC page
     * @throws Exception
     */
    void clickBackButtonInStep2RenewalGICPage() throws Exception;

}
