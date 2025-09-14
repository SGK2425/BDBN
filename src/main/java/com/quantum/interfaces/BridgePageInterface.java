package com.quantum.interfaces;

public interface BridgePageInterface {

    /**
     * Launch Receive Bridge Page url or Receive link
     * @param token token to use in receive
     * @throws Exception
     */
    void launchReceiveBridgePage(String token) throws Exception;

    /**
     * Launch FulFill Bridge Page url or FulFill link
     * @param token token to use in fulfill
     * @throws Exception
     */
    void launchFulFillBridgePage(String token) throws Exception;

    /**
     * Select Deposit money on Bridge Page
     * @throws Exception
     */
    void selectDepositMoneyOnBridgePage() throws Exception;

    /**
     * Select FulFill money on Bridge page
     * @throws Exception
     */
    void selectFulFillMoneyOnBridgePage() throws Exception;
}
