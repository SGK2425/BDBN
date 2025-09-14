package com.quantum.interfaces;

public interface AFEInterface {

    /**
     * Navigate to AFE Screen
     *
     * @throws Exception
     */
    void navigateToAFEScreen() throws Exception;

    /**
     * Verify AFE screen static context
     *
     * @throws Exception
     */
    void verifyAFEScreenStaticContext() throws Exception;

    /**
     * Click on quick set up terms link
     *
     * @throws Exception
     */
    void clickQuickSetupTermsLink() throws Exception;

    /**
     * Click maybe later button
     *
     * @throws Exception
     */
    void clickMaybeLaterButton() throws Exception;


}
