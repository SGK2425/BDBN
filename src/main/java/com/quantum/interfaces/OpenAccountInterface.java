package com.quantum.interfaces;

public interface OpenAccountInterface {

    /**
     * Complete Step 1 of the Open Account process
     *
     * @param accountTypeIndex index of Account Type option to be clicked
     * @throws Exception
     */
    void completeStep1(int accountTypeIndex) throws Exception;

    /**
     * Complete Step 2 of the Open Account process
     *
     * @throws Exception
     */
    void completeStep2() throws Exception;

    /**
     * Verify Personal Information on Step 3 of the Open Account process
     *
     * @throws Exception
     */
    void verifyPersonalInformation() throws Exception;
}
