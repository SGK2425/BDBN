package com.quantum.interfaces;

public interface RGMTLandingInterface {

	/**
	 * Wait for Global Money Transfer landing screen displayed
	 *
	 * @throws Exception
	 */
	void waitForRGMTLandingScreenToLoad() throws Exception;

	/**
	 * Verify All TABS are loaded shown on the RGMT Landing Page
	 *
	 * @throws Exception
	 */
	void verifyRGMTTabsLoaded() throws Exception;

	/**
	 * Click on Overview TAB
	 *
	 * @throws Exception
	 */
	void clickOnOverviewTabRGMT() throws Exception;

	/**
	 * Click on Global transfer history TAB
	 *
	 * @throws Exception
	 */
	void clickOnGlobalTransferHistoryTab() throws Exception;

	/**
	 * Verify Your currency watchlist on Overview Tab
	 *
	 * @throws Exception
	 */
	void verifyYourCurrencyTab() throws Exception;

	/**
	 * Verify Choose a contact on Overview Tab
	 *
	 * @throws Exception
	 */
	void verifyChooseAContactOnOverviewTab() throws Exception;

	/**
	 * Verify Global transfer history on Overview Tab
	 *
	 * @throws Exception
	 */
	void verifyGlobalTransferHistoryOnOverviewTab() throws Exception;

	/**
	 * Verify Other actions on Overview Tab
	 *
	 * @throws Exception
	 */
	void verifyOtherActionsOnOverviewTab() throws Exception;

	/**
	 * Verify Recipients on Overview Tab
	 *
	 * @throws Exception
	 */
	void verifyRecipientsOnOverviewTab() throws Exception;

	/**
	 * Click on Edit button on Currency Watchlist
	 *
	 * @throws Exception
	 */
	void clickOnEditButton() throws Exception;

	/**
	 * Verify Edit your currency watchlist page
	 *
	 * @throws Exception
	 */
	void verifyEditYourCurrencyWatchlist() throws Exception;

	/**
	 * Click all country in the page
	 *
	 * @throws Exception
	 */
	void clickAllCountryInThePage() throws Exception;

	/**
	 * Verify country name top and bottom list
	 *
	 * @throws Exception
	 */
	void verifyCountryNameTopAndBottomList() throws Exception;

	/**
	 * Click On Continue Button
	 *
	 * @throws Exception
	 */
	void clickOnContinueButton() throws Exception;

	/**
	 * Verify Country name in currency watchlist
	 *
	 * @throws Exception
	 */
	void verifyCountryNameInCurrencyWatchlist() throws Exception;

	/**
	 * Click to remove all country
	 *
	 * @throws Exception
	 */
	void clickToRemoveAllCountry() throws Exception;

	/**
	 * Click random country in the page
	 *
	 * @throws Exception
	 */
	void click5RandomCountryInThePage() throws Exception;

	/**
	 * Click on Cancel button
	 *
	 * @throws Exception
	 */
	void clickOnCancelButton() throws Exception;


	/**
	 * Verify Confirm Cancellation Component in RGMT
	 *
	 * @throws Exception
	 */
	void verifyConfirmCancelRGMT() throws Exception;

	/**
	 * Click on Stay Button
	 *
	 * @throws Exception
	 */
	void clickOnStayButton() throws Exception;

	/**
	 * Click on Leave Button
	 *
	 * @throws Exception
	 */
	void clickOnLeaveButton() throws Exception;

}