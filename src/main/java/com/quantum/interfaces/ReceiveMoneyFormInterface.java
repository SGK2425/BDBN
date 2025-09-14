package com.quantum.interfaces;

public interface ReceiveMoneyFormInterface {

    /**
     * Method will trigger a Send EMT and get its token i.e payment reference number
     *
     * @return token
     * @throws Exception
     */
    String getReceiveToken() throws Exception;

    /**
     * Navigate to Receive Money form with a token. Use bridge page for Mobile. Use direct link for OLB
     *
     * @param token - payment reference number
     * @throws Exception
     */
    void navigateToReceiveForm(String token) throws Exception;

    /**
     * Wait for Receive Money Form to load
     *
     * @throws Exception
     */
    void waitForReceiveMoneyFormToLoad() throws Exception;

    /**
     * Verify Receive Money Form
     *
     * @throws Exception
     */
    void verifyReceiveMoneyForm() throws Exception;

    /**
     * Fill the Receive Money form
     *
     * @throws Exception
     */
    void fillReceiveMoneyFormAndProceed() throws Exception;

    /**
     * Via BOS API get the details for Receive EMT
     *
     * @throws Exception
     */
    void bosInitReceiveEMTV02ForSessionToken() throws Exception;

    /**
     * Verify money transfer is being received to by the same bank card that sent it Error Screen E Transfers Landing
     *
     * @throws Exception
     */
    void verifyReceiveSameCardError() throws Exception;

    /**
     * Verify Invalid Receive Token Error Screen E Transfers Landing
     *
     * @throws Exception
     */
    void verifyInvalidReceiveTokenError() throws Exception;

}
