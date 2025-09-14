package com.quantum.interfaces;

public interface CreditLimitDecreaseInterface {
    /**
     * Verify Credit Limit Decrease Modal Opened
     * @throws Exception
     */
    void verifyCreditLimitDecreaseModalOpened() throws Exception;

    /**
     * Verify Credit Limit Decrease Form Field Validations
     * @throws Exception
     */
    void verifyFormFieldValidations() throws Exception;

    /**
     * User Enters Valid Data to Credit Limit Decrease Form
     * @throws Exception
     */
    void userEntersValidDataToForm() throws Exception;

    /**
     * User Click Decrease Credit Limit Primary Button
     * @throws Exception
     */
    void userClickPrimaryButton() throws Exception;

    /**
     * Verify Credit Limit Decrease Modal Components
     * @throws Exception
     */
    void verifyModalComponents() throws Exception;

    /**
     * User Click Decrease Credit Limit Exit Button
     * @throws Exception
     */
    void userClickExitButton() throws Exception;

    /**
     * User Click Decrease Credit Limit Close Icon
     * @throws Exception
     */
    void userClickCloseIcon() throws Exception;

    /**
     * Verify Decrease Credit Limit Success Banner Displayed on Manage Account Hub Page
     * @throws Exception
     */
    void verifySuccessBannerDisplayed() throws Exception;

    /**
     * User Click on Close Button for Decrease Credit Limit Success Banner on Manage Account Hub Page$
     * @throws Exception
     */
    void userClickOnCloseButtonOfSuccessBanner() throws Exception;

    /**
     * Verify Credit Limit Success Banner Disappear on Manage Account Hub Page
     * @throws Exception
     */
    void verifySuccessBannerDisappear() throws Exception;
}