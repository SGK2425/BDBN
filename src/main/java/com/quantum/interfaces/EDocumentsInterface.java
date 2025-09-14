package com.quantum.interfaces;

public interface EDocumentsInterface {

    /**
     * verify EDocuments Page Header
     *
     * @throws Exception
     */
    void verifyEDocumentsPageHeader() throws Exception;

    /**
     * verify edocs table
     *
     * @throws Exception
     */
    void verifyEDocumentsPageTable() throws Exception;

    /**
     * Verify Agreements Paln Fee page Url
     *
     * @throws Exception
     */
    void verifyAgreementsPlanFeePageUrl() throws Exception;
}
