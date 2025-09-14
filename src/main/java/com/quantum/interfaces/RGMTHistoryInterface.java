package com.quantum.interfaces;

public interface RGMTHistoryInterface {

	/**
	 * Verify columns on Global transfer history Table on RGMT
	 *
	 * @throws Exception
	 */
	void verifyColumnsRGMTHistoryTableOnRGMT() throws Exception;

	/**
	 * Verify Default sorting on Global transfer history Table on RGMT
	 *
	 * @throws Exception
	 */
	void verifyDefaultSortingRGMTHistoryTableOnRGMT() throws Exception;

	/**
	 * Verify ascending sorting for Date on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyAscSortDateOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify descending sorting for Date on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyDscSortDateOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify ascending sorting for Contact on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyAscSortContactOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify descending sorting for Contact on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyDscSortContactOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify ascending sorting for Amount on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyAscSortAmountOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify descending sorting for Amount on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyDscSortAmountOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify ascending sorting for Status on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyAscSortStatusOnRGMTHistoryTable() throws Exception;

	/**
	 * Verify descending sorting for Status on Global transfer history Table
	 *
	 * @throws Exception
	 */
	void verifyDscSortStatusOnRGMTHistoryTable() throws Exception;

}