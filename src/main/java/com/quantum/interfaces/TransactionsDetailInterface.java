package com.quantum.interfaces;

public interface TransactionsDetailInterface {

    /** Apply filter for Order Cheque Image on Bank Account Transactions table
     * @throws Exception
     */
    void applyFilterForOrderChequeImage() throws Exception;

    /** Click on Bank Account Transaction Hyper link
     * @throws Exception
     */
    void clickOnBankAccountTransactionHyperlink() throws Exception;

    /** Verify Bank Account Transaction Detail for Order Cheque Image and Submit Request
     * @throws Exception
     */
    void verifyBankAccountTransactionDetailPage() throws Exception;

    /** Verify Content OF ETD Page
     * @throws Exception
     */
    void verifyContentOFETDPage() throws Exception;

    /** Click on Back arrow btn
     * @throws Exception
     */
    void clickOnBackArrowBtn() throws Exception;
}