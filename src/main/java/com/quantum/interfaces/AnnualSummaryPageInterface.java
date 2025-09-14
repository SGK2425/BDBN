package com.quantum.interfaces;

public interface AnnualSummaryPageInterface {

    /**
     * Verify text on annual summary Page
     * @throws Exception
     */
    void verifyTextByExpectedText(String expectedText) throws Exception;

    /**
     * Verify all labels, text and values on annual summary Page
     * @throws Exception
     */
    void verifyAnnualSummaryPage() throws Exception;
}