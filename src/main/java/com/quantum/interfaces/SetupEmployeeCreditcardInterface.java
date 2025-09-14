package com.quantum.interfaces;

public interface SetupEmployeeCreditcardInterface {

    /**
     * Verify user is on Step X of Set up Employee cards
     * @param currentStep
     * @throws Exception
     */
    void verifyUserIsOnStepXOfSetupEmployeeCard(int currentStep) throws Exception;

    /**
     * Verify the content on Set up employee cards Step 1
     * @throws Exception
     */
    void verifyContentOnSetupEmployeeCardStep1() throws Exception;

    /**
     * Click on Leave button on the warning notification of Set up employee cards Step X
     * @param currentStep
     * @throws Exception
     */
    void clickOnLeaveButtonSetupEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Click on Stay button on the warning notification of Set up employee cards Step X
     * @param currentStep
     * @throws Exception
     */
    void clickOnStayButtonSetupEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Click on Cancel Button on Step X of Set up employee cards
     * @param currentStep
     * @throws Exception
     */
    void clickOnCancelButtonSetupEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Verify the Cancel Banner content on Step X of Set up employee cards
     * @param currentStep
     * @throws Exception
     */
    void verifyCancelBannerSetupEmployeeCardStepX(int currentStep) throws Exception;

    /**
     * Click on the Primary button on Step X of Set up employee cards
     * @param currentStep
     * @throws Exception
     */
    void clickPrimaryButtonOnStepX(int currentStep) throws Exception;

    /**
     * Verify user enters valid data on Set up employee cards Step 1
     * @throws Exception
     */
    void userEntersValidDataOnSetupEmployeeCardsStep1() throws Exception;

    /**
     * Select DOB on Set up employee cards Step 1
     * @throws Exception
     */
    void selectDateInSetupEmployeeCardsForm() throws Exception;

    /**
     * Verify Errors on Set up Employee Cards Step 1
     * @throws Exception
     */
    void verifyErrorsOnSetupEmployeeCardsStep1() throws Exception;

    /**
     * Verify the content on Set up employee cards Step 2
     * @throws Exception
     */
    void verifyContentOnSetupEmployeeCardStep2() throws Exception;

    /**
     * Click on Edit Button on Setup Employee Cards Step 2
     * @throws Exception
     */
    void clickOnEditInSetupEmployeeCardStep2() throws Exception;

    /**
     * Verify the Content on Setup Employee Cards Step 3
     * @throws Exception
     */
    void verifyContentOnSetupEmployeeCardStep3() throws Exception;
}