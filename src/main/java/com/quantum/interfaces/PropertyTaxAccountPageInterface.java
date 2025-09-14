package com.quantum.interfaces;

public interface PropertyTaxAccountPageInterface {

    /**
     * Verify property tax account Page
     * @throws Exception
     */
    void verifyPropertyTaxAccountPage() throws Exception;

    /**
     * Verify property tax account Page - No Annual Tax Details
     * @throws Exception
     */
    void verifyPropertyTaxAccountPageNoAnnualTaxDetails() throws Exception;
}