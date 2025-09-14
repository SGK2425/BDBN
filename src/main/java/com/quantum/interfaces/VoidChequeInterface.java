package com.quantum.interfaces;

public interface VoidChequeInterface {

    /**
     * Click Download void cheque link
     * @throws Exception
     */
    void clickDownloadVoidCheque() throws Exception;

    /**
     * Verify Void cheque is downloaded to local system
     * @throws Exception
     */
    void verifyVoidChequeIsDownloaded() throws Exception;

    /**
     * Read PDF file from local system and verify content
     * @throws Exception
     */
    void readPDFAndVerifyContent() throws Exception;

    /**
     * Verify Copy Header and Content
     * @throws Exception
     */
    void verifyHeaderAndContentVoidCheque() throws Exception;

    /**
     * Click download cheque from Bank services
     * @throws Exception
     */
    void downloadVoidChequeBankServices() throws Exception;

    /**
     * Verify Inline Error for No Account selected
     * @throws Exception
     */
    void verifyAccountSelectionInlineError() throws Exception;

    /**
     * Select account from dropdown
     * @throws Exception
     */
    void selectAccountFromDropdown() throws Exception;

    /**
     * Verify Back to Bank services link
     * @throws Exception
     */
    void verifyBackToBankServicesLink() throws Exception;

    /**
     * Click Bank to Bank services Link
     * @throws Exception
     */
    void clickBackToBankServicesLink() throws Exception;
}
