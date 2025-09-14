
package com.quantum.interfaces;

public interface BankServicesInterface {

 /**
  * Click and Navigate to Link Your Account page
  *
  * @throws Exception
  */
 void navigateToLinkYourAccountPage() throws Exception;

 /**
  * Verify suppress of Link Your Accounts tile when login with Credit card
  *
  * @throws Exception
  */
 void verifyNoLinkYourAccountsTileWithCreditCard() throws Exception;
 /**
  * Verify Link your account tile on Banking Services page
  *
  * @throws Exception
  */
 void verifyLinkYourAccountsTile() throws Exception;

 /**
  * Verify Banking services Page
  * @throws Exception
  */
 void verifyBankingServicesPage() throws Exception;

 /**
  * Click Change Statements Option
  * @throws Exception
  */
 void clickChangeStatementsOption() throws Exception;

 /**
  * Click View Statements
  * @throws Exception
  */
 void clickViewStatements() throws Exception;

 /**
  * Click CRA Direct Deposit
  * @throws Exception
  */
 void clickCRADirectDeposit() throws Exception;

 /**
  * Click Download Void cheque
  * @throws Exception
  */
 void clickDownloadVoidCheque() throws Exception;

 /**
  * Click Power switch
  * @throws Exception
  */
 void clickPowerSwitch() throws Exception;

 /**
  * Click Order cheques
  * @throws Exception
  */
 void clickOrderCheques() throws Exception;

 /**
  * Click on Bank Services Sub header
  * @throws Exception
  */
 void clickBankServicesSubHeader() throws Exception;
 /**
  * Click on  Link your account tile on Banking Services page
  * @throws Exception
  */
 void clickLinkYourAccountsTile() throws Exception;
 /**
  * Click on  ConsolidateStatements tile on Banking Services page
  * @throws Exception
  */
 void clickConsolidateStatementsTile() throws Exception;

 /**
  * Verify Service charge inquiry tile on Banking Services page
  */
 void verifyServiceChargeInquiryTile() throws Exception;
 /**
  * Verify Reorder Cheques Tile
  */
 void verifyReorderChequesTile() throws Exception;

 /**
  * Navigate to Service charge inquiry Step 1 of 3 page
  */
 void navigateToServiceChargeInquiry() throws Exception;

 /**
  * Verify Service Charger Inquiry for Ineligible users
  */
 void verifyServiceChargeInquiryForIneligibleProfile() throws Exception;
 /**
  * Click on ReorderCheque tile on Banking Services page
  */
 void navigateToReorderCheques() throws Exception;

 /**
  * Verify Reorder cheque tile not displayed for Ineligible cards
  */
 void verifyReorderChequesTileForIneligibeProfile() throws Exception;

 /**
  * Verify Trace a Cheque tile on Banking Services page
  */
 void verifyTraceAChequeTile() throws Exception;

 /**
  * Verify Trace a Cheque tile not displayed on Banking Services page for Ineligible cards
  */
 void verifyTraceAChequeTileForIneligibleProfile() throws Exception;

 /**
  * Click on Trace a cheque tile on Banking Services page
  */
 void navigateToTraceACheque() throws Exception;
}
