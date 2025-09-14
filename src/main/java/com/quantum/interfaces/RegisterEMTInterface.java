//Created by Vivek Gupta - 10th FEB 2022
package com.quantum.interfaces;

import com.quantum.steps.ui.emt.registerEMT.RegisterEMTBase;

public interface RegisterEMTInterface {

    /**
     * Verify Register for EMT Landing Page
     *
     * @throws Exception
     */
    void verifyRegisterEMTLandingPage() throws Exception;

    /**
     * Click on Register on EMT Landing Page
     *
     * @throws Exception
     */
    void clickOnRegisterButton() throws Exception;

    /**
     * Verify Register EMT TakeOver screen
     *
     * @throws Exception
     */
    void verifyRegisterEMTTakeOver() throws Exception;

    /**
     * Click on 'Agree and Register' Button on TakeOver
     *
     * @throws Exception
     */
    void clickOnAgreeAndRegisterButton() throws Exception;

    /**
     * Click on 'Cancel' Button on TakeOver
     *
     * @throws Exception
     */
    void clickOnTakeOverCancelButton() throws Exception;

    /**
     * Verify Mandatory Email Inline Error
     *
     * @throws Exception
     */
    void verifyMandatoryEmailInLineError() throws Exception;

    /**
     * Verify Invalid Format Email Inline Error
     *
     * @throws Exception
     */
    void verifyInvalidFormatEmailInLineError() throws Exception;

    /**
     * Enter Email on Input Field
     *
     * @param email
     * @throws Exception
     */
    void enterEmailOnTakeOver(String email) throws Exception;

    /**
     * Verify Max Length Email Inline Error
     *
     * @throws Exception
     */
    void verifyMaxLengthEmailInLineError() throws Exception;

    /**
     * Verify Exit Banner Content on TakeOver Exit
     *
     * @throws Exception
     */
    void verifyTakeOverExitBannerContent() throws Exception;

    /**
     * Click on Leave Button on Exit Banner
     *
     * @throws Exception
     */
    void clickOnLeaveButtonOnBanner() throws Exception;

    /**
     * Verify Confirmation Modal on Success Registry
     *
     * @throws Exception
     */
    void verifyRegisteredEMTConfirmationModal() throws Exception;

    /**
     * Click on Setup AutoDeposit Button on Confirmation Modal
     *
     * @throws Exception
     */
    void clickOnSetupAutoDeposit() throws Exception;

    /**
     * Verify Invalid Character Email Inline Error
     *
     * @throws Exception
     */
    void verifyInvalidCharacterEmailInLineError() throws Exception;

    /**
     * Verify Register Interac Transfer form for Small Business
     * @param type
     * @throws Exception
     */
    void verifyRegisterForInteracTransferSB(RegisterEMTBase.SB_EMT_PROFILE_NAME_CONDITION type) throws Exception;

    /**
     * Select the Business legal name
     * @throws Exception
     */
    void selectBusinessNameRadioButton() throws Exception;

    /**
     * Verify Top notification banner
     * @throws Exception
     */
    void verifyTopNotificationBanner() throws Exception;
}
