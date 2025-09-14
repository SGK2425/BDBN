package com.quantum.interfaces;

public interface InstallmentLendingTabInterface {
    /**
     * Wait for Installment Lending Tab to appear
     * @throws Exception
     */
    void waitForInstallmentLendingTab() throws Exception;

    /**
     * Click Installment Lending tab
     * @throws Exception
     */
    void clickInstallmentLendingTab() throws Exception;

    /**
     * Verify Installment Lending Tab Title
     * @throws Exception
     */
    void verifyInstallmentLendingTabTitle() throws Exception;

    /**
     * Wait for Active Plans Tab to Load
     * @throws Exception
     */
    void waitForActivePlansTab() throws Exception;

    /**
     * Click Active Plans Tab
     * @throws Exception
     */
    void clickActivePlansTab() throws Exception;

    /**
     * Verify Active Plans Tab Title
     * @throws Exception
     */
    void verifyActivePlansTabTitle() throws Exception;

    /**
     * Verify Active Plans Tab Name Column Text
     * @throws Exception
     */
    void verifyActivePlansTabNameColumnText() throws Exception;

    /**
     * Verify Active Plans Tab Purchase Amount Column Text
     * @throws Exception
     */
    void verifyActivePlansTabPurchaseAmountColumnText() throws Exception;

    /**
     * Verify Active Plans Tab Monthly Payment Column Text
     * @throws Exception
     */
    void verifyActivePlansTabMonthlyPaymentColumnText() throws Exception;

    /**
     * Verify Active Plans Tab Payments Left Column Text
     * @throws Exception
     */
    void verifyActivePlansTabPaymentsLeftColumnText() throws Exception;

    /**
     * Wait for Past Plans Tab to Load
     * @throws Exception
     */
    void waitForPastPlansTabToLoad() throws Exception;

    /**
     * Click Past Plans Tab
     * @throws Exception
     */
    void clickPastPlansTab() throws Exception;

    /**
     * Verify Past Plans Tab Title
     * @throws Exception
     */
    void verifyPastPlansTabTitle() throws Exception;

    /**
     * Verify Past Plans Tab Name column Text
     * @throws Exception
     */
    void verifyPastPlansTabNameColumnText() throws Exception;

    /**
     * Verify Past Plans Tab Date Ended column Text
     * @throws Exception
     */
    void verifyPastPlansTabDateEndedColumnText() throws Exception;

    /**
     * Verify Past Plans Tab Total Paid column Text
     * @throws Exception
     */
    void verifyPastPlansTabTotalPaidColumnText() throws Exception;

    /**
     * Verify Create A Plan CTA Text
     * @throws Exception
     */
    void verifyCreateAPlanCTAText() throws Exception;

}
