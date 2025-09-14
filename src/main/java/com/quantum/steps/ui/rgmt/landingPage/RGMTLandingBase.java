/**
 * RGMT related common methods to be defined in here. Created by Aydin Mustafayev - 22th August 2022
 */
package com.quantum.steps.ui.rgmt.landingPage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.google.common.collect.ImmutableMap;
import com.quantum.interfaces.RGMTLandingInterface;
import com.quantum.locale.LocaleBase;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.rgmt.BOS_getRGMTFXIndicativeRates;
import com.quantum.steps.api.bos.rgmt.BOS_getRGMTFavoriteCurrency;
import com.quantum.steps.api.bos.rgmt.BOS_getRGMTPaymentHistory;
import com.quantum.steps.api.bos.rgmt.BOS_getRecipient;
import com.quantum.steps.api.bos.rgmt.BOS_retrieveRDMDataset;
public abstract class RGMTLandingBase extends PageObject_Base implements RGMTLandingInterface {
	public static final String RGMTDigitImageSrc = "-1.svg";
	private static final By RGMTRecipientCardLogoXpath = By.xpath(".//img");
	private static final By RGMTRecipientCardXpath = By.xpath("//app-rgmt-contacts//div[@class='content']");
	private static final By updateProfInfoXpath = By.xpath("//fdc-link[@internalrouterlink='/profile/your-information']//a[contains(@class,'mercury link primary medium')]");
	private static final By yourInformationTxtXpath = By.xpath(String.format("//app-rgmt-actions//*[contains(text(),'%s')]", LocaleWeb.RGMT.yourInformationTxt));
	private static final By reviewAlertPrefXpath = By.xpath("//fdc-link[@internalrouterlink='/alert-preference']//a[contains(@class,'mercury link primary medium')]");
	private static final By alertPrefTxtXpath = By.xpath(String.format("//app-rgmt-actions//*[contains(text(),'%s')]", LocaleWeb.RGMT.alertPrefTxt));
	private static final By otherActionsTxtXpath = By.xpath(String.format("//app-rgmt-actions//*[contains(text(),'%s')]", LocaleWeb.RGMT.otherActionsTxt));
	private static final By RGMTViewAllTextXpath = By.xpath(String.format("//app-rgmt-history-card//span[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtViewAllText));
	private static final By RGMTHistoryXpath = By.xpath(String.format("//fdc-card//div[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtHistoryTxt));
	private static final By RGMTHistoryCardXpath = By.xpath("//app-rgmt-history-card//a[@class='payment-border history-item-button']");
	private static final By RGMTAddContactLinkXpath = By.xpath("//app-rgmt-contacts//a[contains(@class,'primary medium')]");
	private static final By RGMTAddContactCircleXpath = By.xpath("//app-rgmt-dashboard//*[contains(@class,'circle-with-plus')]");
	private static final By RGMTChooseContactTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtChooseAContactTxt));
	private static final By rateTxtXpath = By.xpath(String.format("//fdc-card//span[contains(text(),'%s')]", LocaleWeb.RGMT.rateTxt));
	private static final By editLinkXpath = By.xpath("//fdc-button//button[@class='mercury no-print primary micro no-marg']");
	private static final By flagCanada = By.xpath("//app-rgmt-watchlist-card//img[@src='./assets/images/rgmt/CA.svg']");
	private static final By countryCanada = By.xpath("//app-rgmt-watchlist-card//div[contains(text(),'CAD')]");
	private static final By currencyCAD = By.xpath("//app-rgmt-watchlist-card//div[contains(text(),'Canada')]");
	private static final By rate = By.xpath(String.format("//app-rgmt-watchlist-card//div[contains(text(),'%s')]", LocaleWeb.RGMT.rateText));
	private static final By yourCurrencyWatchlistTxtXpath = By.xpath(String.format("//*[contains(text(),'%s')]", LocaleWeb.RGMT.yourCurrencyWatchlist));
	private static final By globalTransferHistory = By.xpath("//app-rgmt//fdc-tab-container//*[contains(@id,'-tab-1')]");
	private static final By RGMTManageContactsTabXpath = By.xpath("//app-rgmt//fdc-tab-container//*[contains(@id,'-tab-2')]");
	private static final By overviewTabXpath = By.xpath("//app-rgmt//fdc-tab-container//*[contains(@id,'-tab-0')]");
	private static final By RGMTPageTitleXpath = By.xpath("//app-rgmt//*[contains(@class,'fdc-heading1 bold')]");
	private static final By editYourCurWatchTxtXpath = By.xpath(String.format("//app-add-currency//*[contains(text(),'%s')]", LocaleWeb.RGMT.editYourCurWatchTxt));
	private static final By selCurThatYouMustOftenTxtXpath = By.xpath(String.format("//app-add-currency//*[contains(text(),'%s')]", LocaleWeb.RGMT.selCurThatYouMustOftenTxt));
	public static final By addCountryListXpath = By.xpath("//app-add-currency//button[@class='flag ng-star-inserted']");
	public static final By removeCountryListXpath = By.xpath("//app-add-currency//button[@aria-pressed='true']");
	public static final By cancelButtonTxtXpath = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.RGMT.cancelButtonTxt));
	public static final By continueButtonTxtXpath = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.RGMT.continueButtonTxt));
	public static final By countriesTopLineXpath = By.xpath("//app-inline-takeover//div[2]/span");
	public static final By countriesBottomLineXpath = By.xpath("//app-inline-takeover//div[4]/span");
	public static final By RGMTCountriesListXpath = By.xpath("//app-rgmt-watchlist-card//div[contains(@class,'countryName')]");
	public static final By RGMTCountriesFlagListXpath = By.xpath("//app-rgmt-watchlist-card//div[@class='country']//img");
	public static final By RGMTCurrencyListXpath = By.xpath("//app-rgmt-watchlist-card//div[contains(@class,'currencyCode')]");
	public static final By RGMTCountryRateListXpath = By.xpath("//app-rgmt-watchlist-card//div[contains(@class,'country-rate')]");
	public static final By selectedCountryListXpath = By.xpath("//app-add-currency//button[contains(@class,'ng-star-inserted') and @aria-pressed='true']");
	public static final By selectedCountryNameListXpath = By.xpath("//app-add-currency//button[contains(@class,'ng-star-inserted') and @aria-pressed='true']//span[1]");
	public static final By rgmtCancelConfirmHeaderXpath = By.xpath("//fdc-overlay//h2[contains(@id,header)]");
	public static final By rgmtCancelConfirmContentXpath = By.xpath("//fdc-overlay//p[contains(@id,content)]");
	public static final By rgmtSendAgainXpath = By.xpath(".//following-sibling::fdc-link");
	public static final By rgmtCancelConfirmStayButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtCancelConfirmStayText));
	public static final By rgmtCancelConfirmLeaveButton = By.xpath(String.format("//fdc-button//span[contains(text(),'%s')]", LocaleWeb.RGMT.rgmtCancelConfirmLeaveText));

	public static Map<String, String> rgmtMapOfStatus = ImmutableMap.<String, String>builder()
			.put("SUCCESS", LocaleWeb.RGMT.rgmtSuccess)
			.put("REJECTED", LocaleWeb.RGMT.rgmtRejected)
			.put("IN PROGRESS", LocaleWeb.RGMT.rgmtInProgress)
			.put("CANCELLED", LocaleWeb.RGMT.rgmtCancelled)
			.build();

	public void waitForRGMTLandingScreenToLoad() throws Exception {
		waitForElementToPresentAndDisplayed(RGMTPageTitleXpath, AutomationData.WAIT_TIME_30S);
		String RGMTTitle = replaceNBSP(findElementBy(RGMTPageTitleXpath).getAttribute("innerText")).trim();
		Assert.assertTrue(RGMTTitle.contains(LocaleWeb.Banking.labelRGMT), String.format("'%s' EMT page title doesn't contain expected txt '%s'", RGMTTitle, LocaleWeb.Banking.labelRGMT));
		common.verifyPageTitle(LocaleWeb.RGMT.rgmtLandingPageTitle);
		waitForElementToPresentAndDisplayed(overviewTabXpath, AutomationData.WAIT_TIME_60S);
	}

	@Override
	public void verifyRGMTTabsLoaded() throws Exception {
		waitForElementToPresentAndDisplayed(overviewTabXpath, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(globalTransferHistory, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(RGMTManageContactsTabXpath, AutomationData.WAIT_TIME_60S);
		String overviewTxt = findElementBy(overviewTabXpath).getAttribute("innerText");
		String globalTransferHistoryTxt = findElementBy(globalTransferHistory).getAttribute("innerText");
		String RGMTManageContactsTxt = findElementBy(RGMTManageContactsTabXpath).getAttribute("innerText");
		Assert.assertEquals(overviewTxt, LocaleWeb.RGMT.overview, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", overviewTxt, LocaleWeb.RGMT.overview));
		Assert.assertEquals(globalTransferHistoryTxt, LocaleWeb.RGMT.globalTransferHistory, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", globalTransferHistoryTxt, LocaleWeb.RGMT.globalTransferHistory));
		Assert.assertEquals(RGMTManageContactsTxt, LocaleWeb.RGMT.rgmtManageContacts, String.format("Actual Tab Txt '%s' does not match expected Txt '%s'", RGMTManageContactsTxt, LocaleWeb.RGMT.rgmtManageContacts));
	}

	@Override
	public void clickOnOverviewTabRGMT() throws Exception {
		waitForElementToPresentAndDisplayed(overviewTabXpath, AutomationData.WAIT_TIME_60S);
		common.scrollAndClickElement(overviewTabXpath);
	}

	@Override
	public void clickOnGlobalTransferHistoryTab() throws Exception {
		waitForElementToPresentAndDisplayed(globalTransferHistory, AutomationData.WAIT_TIME_60S);
		common.scrollAndClickElement(globalTransferHistory);
		common.verifyTextByContainText(LocaleWeb.RGMT.globalTransferHistoryTxt);
	}

	@Override
	public void verifyYourCurrencyTab() throws Exception {
		Logger.logComment(String.format("Verifying Section '%s'", editLinkXpath));
		waitForElementToPresentAndDisplayed(editLinkXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", yourCurrencyWatchlistTxtXpath));
		waitForElementToPresentAndDisplayed(yourCurrencyWatchlistTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.RGMT.actualTransferRateTxt));
		common.verifyTextByContainText(LocaleWeb.RGMT.actualTransferRateTxt);
		waitForElementToPresentAndDisplayed(rateTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Txt '%s'", LocaleWeb.RGMT.rateTxt));
		Logger.logComment(String.format("Verifying Section '%s'", flagCanada));
		waitForElementToPresentAndDisplayed(flagCanada, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", countryCanada));
		waitForElementToPresentAndDisplayed(countryCanada, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", currencyCAD));
		waitForElementToPresentAndDisplayed(currencyCAD, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", rate));
		waitForElementToPresentAndDisplayed(rate, AutomationData.WAIT_TIME_60S);
		Assert.assertTrue(findElementBy(editLinkXpath).isEnabled(), String.format("'%s' Link is expected to be enabled", editLinkXpath));
	}

	@Override
	public void verifyChooseAContactOnOverviewTab() throws Exception {
		Logger.logComment(String.format("Verifying Section '%s'", RGMTChooseContactTxtXpath));
		waitForElementToPresentAndDisplayed(RGMTChooseContactTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", RGMTAddContactCircleXpath));
		waitForElementToPresentAndDisplayed(RGMTAddContactCircleXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", RGMTAddContactLinkXpath));
		waitForElementToPresentAndDisplayed(RGMTAddContactLinkXpath, AutomationData.WAIT_TIME_90S);
		Assert.assertTrue(findElementBy(RGMTAddContactLinkXpath).isEnabled(), String.format("'%s' Link is expected to be enabled", RGMTAddContactLinkXpath));
	}

	@Override
	public void verifyGlobalTransferHistoryOnOverviewTab() throws Exception {
		List<Map> rgmtHistoryList = BOS_getRGMTPaymentHistory.getRGMTPaymentHistoryList();
		List<WebElement> transactionCards = findElementsBy(RGMTHistoryCardXpath);
		Assert.assertTrue(transactionCards.size() <= 3, String.format("'%s' Recent EMT Cards not seen, '%s' cards actually seen", 3, transactionCards.size()));
		waitForElementToPresentAndDisplayed(RGMTHistoryXpath, AutomationData.WAIT_TIME_60S);
		waitForAnElementPresenceToBeLocatedBy(RGMTViewAllTextXpath, AutomationData.WAIT_TIME_20S);
		scrollToElement(RGMTViewAllTextXpath);
		WebElement rgmtViewAll = findElementBy(RGMTViewAllTextXpath);
		waitForElementToLoadBy(RGMTViewAllTextXpath, AutomationData.WAIT_TIME_20S);
		common.verifyTextByContainText(LocaleWeb.RGMT.rgmtViewAllText);
		Assert.assertTrue(rgmtViewAll.isEnabled(), String.format("'%s' Link expected to be enabled", rgmtViewAll));
		if (rgmtHistoryList.size() == 0) {
			Logger.logComment("No RGMT History expected exiting the function");
			return;
		}
		int count = Math.min(rgmtHistoryList.size(), 3);
		for (int i = 0; i < count; i++) {
			Map rgmtHistory = rgmtHistoryList.get(i);
			WebElement transactionCard = transactionCards.get(i);
			scrollToElement(transactionCard);
			String cardTxt = replaceNBSP(transactionCard.getAttribute("innerText"));
			Logger.logComment("Card Text: " + cardTxt);
			String firstName = (String) rgmtHistory.get(BOS_Base.Key.rgmtHistoryFirstName);
			String lastName = (String) rgmtHistory.get(BOS_Base.Key.rgmtHistoryLastName);
			String status = rgmtHistory.get(BOS_Base.Key.rgmtStatus).toString();
			String transactionDate = rgmtHistory.get(BOS_Base.Key.rgmtTransactionDate).toString();
			Date date = new SimpleDateFormat("yyyy-MM-dd").parse(transactionDate.split(" ")[0]);
			String sendRGMTDate = replaceNBSP(common.getShortDateFormat(date));
			String remittanceAmount = (String) rgmtHistory.get(BOS_Base.Key.rgmtRemittanceAmount);
			String transactionAmount = (String) rgmtHistory.get(BOS_Base.Key.rgmtTransactionAmount);
			if(LocaleBase.isFrench()) {
				remittanceAmount = remittanceAmount.replace(".", "");
				transactionAmount = transactionAmount.replace(".", "");
			}
			String remittanceAmountCurrencyCode = (String) rgmtHistory.get(BOS_Base.Key.rgmtRemittanceAmountCurrencyCode);
			String transactionAmountCurrencyCode = (String) rgmtHistory.get(BOS_Base.Key.rgmtRemittanceAmountCurrencyCode);
			String rgmtStatus = StringUtils.capitalize(rgmtMapOfStatus.get(status));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", firstName));
			Assert.assertTrue(cardTxt.contains(firstName), String.format("'%s' RGMT Transaction History doesn't contain expected text '%s'", cardTxt, firstName));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", lastName));
			Assert.assertTrue(cardTxt.contains(lastName), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", cardTxt, lastName));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", rgmtStatus));
			Assert.assertTrue(cardTxt.contains(rgmtStatus), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", cardTxt, rgmtStatus));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", sendRGMTDate));
			Assert.assertTrue(cardTxt.contains(sendRGMTDate), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", cardTxt, sendRGMTDate));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", remittanceAmount));
			Assert.assertTrue(cardTxt.replace(",","").replaceAll(" +", "").contains(remittanceAmount), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", cardTxt, remittanceAmount));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", transactionAmount));
			Assert.assertTrue(cardTxt.replace(",","").replaceAll(" +", "").contains(transactionAmount), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", cardTxt, transactionAmount));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", remittanceAmountCurrencyCode));
			Assert.assertTrue(cardTxt.contains(remittanceAmountCurrencyCode), String.format("'%s' RGMT Transaction doesn't contain expected text '%s'", cardTxt, remittanceAmountCurrencyCode));
			Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", transactionAmountCurrencyCode));
			Assert.assertTrue(cardTxt.contains(transactionAmountCurrencyCode), String.format("'%s' EMT Transaction doesn't contain expected text '%s'", cardTxt, transactionAmountCurrencyCode));
			if(cardTxt.contains(LocaleWeb.RGMT.rgmtSuccess)) {
				String sendAgainText = transactionCard.findElement(rgmtSendAgainXpath).getAttribute("innerText");
				Logger.logComment(String.format("Verifying RGMT Transaction History contains expected text '%s'", LocaleWeb.RGMT.rgmtSendAgainText));
				Assert.assertTrue(sendAgainText.contains(LocaleWeb.RGMT.rgmtSendAgainText), String.format("'%s' RGMT Transaction History doesn't contain expected text '%s'", sendAgainText, LocaleWeb.RGMT.rgmtSendAgainText));
			}
		}
	}

	@Override
	public void verifyOtherActionsOnOverviewTab() throws Exception {
		Logger.logComment(String.format("Verifying Section '%s'", otherActionsTxtXpath));
		waitForElementToPresentAndDisplayed(otherActionsTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", alertPrefTxtXpath));
		waitForElementToPresentAndDisplayed(alertPrefTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", reviewAlertPrefXpath));
		waitForElementToPresentAndDisplayed(reviewAlertPrefXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", yourInformationTxtXpath));
		waitForElementToPresentAndDisplayed(yourInformationTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", updateProfInfoXpath));
		waitForElementToPresentAndDisplayed(updateProfInfoXpath, AutomationData.WAIT_TIME_60S);
		Assert.assertTrue(findElementBy(updateProfInfoXpath).isEnabled(), String.format("'%s' Link is expected to be enabled", updateProfInfoXpath));
	}

	@Override
	public void verifyRecipientsOnOverviewTab() throws Exception {
		List<Map> recipientList = BOS_getRecipient.getRGMTRecipient();
		List<WebElement> recipientCardLst = findElementsBy(RGMTRecipientCardXpath);
		Assert.assertEquals(recipientList.size(), recipientCardLst.size(), String.format("'%s' Expected count of Recipient not matching actual count '%s'", recipientList.size(), recipientCardLst.size()));
		for (WebElement recipientCard : recipientCardLst) {
			String recipientFirtsName, recipientLastName, imageSrcName = "";
			Boolean isDigitFlag, isCardFound = false;
			scrollToElement(recipientCard);
			WebElement logo = recipientCard.findElement(RGMTRecipientCardLogoXpath);
			Assert.assertTrue(logo.isDisplayed(), String.format("Recipient Logo '%s' is expected " + "but not displayed", RGMTRecipientCardLogoXpath));
			String logoSrc = logo.getAttribute("src");
			String recipientCardTxt = replaceNBSP(recipientCard.getText());
			for (int i = 0; i < recipientList.size(); i++) {
				Map recipient = (Map) recipientList.get(i).get(BOS_Base.Key.rgmtRecipient);
				recipientFirtsName = (String) recipient.get(BOS_Base.Key.rgmtFirstName);
				recipientLastName = (String) recipient.get(BOS_Base.Key.rgmtLastName);
				if (recipientCardTxt.contains(recipientFirtsName) && recipientCardTxt.contains(recipientLastName)) {
					Logger.logComment(String.format("Verifying for '%s' recipient Name", recipientFirtsName));
					Logger.logComment(String.format("Recipient Matched at index : %s", i));
					isDigitFlag = Character.isDigit(recipientFirtsName.charAt(0));
					if (isDigitFlag) imageSrcName = RGMTDigitImageSrc;
					else imageSrcName = StringUtils.capitalize(recipientFirtsName).charAt(0) + ".svg";
					isCardFound = true;
					recipientList.remove(i);
					break;
				}
			}
			Assert.assertTrue(isCardFound, String.format("'%s' Recipient Card not found in API response '%s'", recipientCardTxt, recipientList));
			Logger.logComment(String.format("Validating Img Src: '%s'", imageSrcName));
			Logger.logComment(String.format("Verifying for '%s' logo", logoSrc));
			Assert.assertTrue(logoSrc.contains(imageSrcName), String.format("'%s' image src not as expected '%s'", logoSrc, imageSrcName));
		}
	}

	@Override
	public void clickOnEditButton() throws Exception {
		waitForElementToPresentAndDisplayed(editLinkXpath, AutomationData.WAIT_TIME_60S);
		common.scrollAndClickElement(editLinkXpath);
	}

	@Override
	public void verifyEditYourCurrencyWatchlist() throws Exception {
		Logger.logComment(String.format("Verifying Section '%s'", editYourCurWatchTxtXpath));
		waitForElementToPresentAndDisplayed(editYourCurWatchTxtXpath, AutomationData.WAIT_TIME_60S);
		Logger.logComment(String.format("Verifying Section '%s'", selCurThatYouMustOftenTxtXpath));
		waitForElementToPresentAndDisplayed(selCurThatYouMustOftenTxtXpath, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(cancelButtonTxtXpath, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(continueButtonTxtXpath, AutomationData.WAIT_TIME_60S);
	}

	@Override
	public void clickAllCountryInThePage() throws Exception {
		List<WebElement> countryList = findElementsBy(addCountryListXpath);
		for (WebElement countryListName : countryList) {
			common.scrollAndClickElement(countryListName);
		}
	}

	@Override
	public void verifyCountryNameTopAndBottomList() throws Exception {
		List<WebElement> countryNameList = findElementsBy(selectedCountryNameListXpath);
		List<String> countryNames = new ArrayList<>();
		for(WebElement countryListName: countryNameList) {
			Logger.logComment("countryList" + countryListName.toString());
			countryNames.add(countryListName.getText().toString());
		}
		String contriesTopLine = findElementBy(countriesTopLineXpath).getText();
		String contriesBottomLine = findElementBy(countriesBottomLineXpath).getText();
		for(String countryName: countryNames) {
			Assert.assertTrue(contriesTopLine.contains(countryName), String.format("'%s' country name is not expected '%s'", contriesTopLine, countryName));
			Assert.assertTrue(contriesBottomLine.contains(countryName), String.format("'%s' country name is not expected '%s'", contriesBottomLine, countryName));
		}
	}

	@Override
	public void clickOnContinueButton() throws Exception {
		waitForElementToPresentAndDisplayed(continueButtonTxtXpath, AutomationData.WAIT_TIME_60S);
		common.scrollAndClickElement(continueButtonTxtXpath);
	}

	@Override
	public void verifyCountryNameInCurrencyWatchlist() throws Exception {
		Map<String,String> rateMap = BOS_getRGMTFXIndicativeRates.getRGMTFXIndicativeRatesList();
		Map<String,String> countryMapAll = BOS_retrieveRDMDataset.getRDMDatasetCurrencyAndCountryMap();
		Map<String,String> countryCodeAll = BOS_retrieveRDMDataset.getRDMDatasetCountryCode();
		List<String> favoriteCountryList = BOS_getRGMTFavoriteCurrency.getRGMTFavoriteCurrencyList();
		Map<String,String> countryList = new HashMap<>();
		for(String favCurrency: favoriteCountryList) {
			if(countryMapAll.containsKey(favCurrency))
				countryList.put(favCurrency, countryMapAll.get(favCurrency));
		}
		List<WebElement> countryFlagListUI = findElementsBy(RGMTCountriesFlagListXpath);
		List<WebElement> countryListUI = findElementsBy(RGMTCountriesListXpath);
		List<WebElement> currencyListUI = findElementsBy(RGMTCurrencyListXpath);
		List<WebElement> rateListUI = findElementsBy(RGMTCountryRateListXpath);
		Assert.assertEquals(countryList.size(), countryListUI.size()-1, String.format("'%s' Expected count of Country not matching actual count '%s'", countryList.size(), countryListUI.size()-1));
		for(int i=1; i < countryListUI.size(); i++) {
			String currencyTextFromUI = currencyListUI.get(i).getText().trim();
			String countryTextFromAPI = countryList.get(currencyTextFromUI).trim();
			String rateTextFromAPI = rateMap.get(currencyTextFromUI).trim();
			String countryTextFromUI = countryListUI.get(i).getText().trim();
			String rateTextFromUI = null;
			rateTextFromUI = rateListUI.get(i).getText().replace(",", "").replaceAll(" +", "").trim();
			Assert.assertTrue(countryTextFromAPI.equalsIgnoreCase(countryTextFromUI),String.format("From UI %s, From API %s Country Name not matching", countryTextFromUI, countryTextFromAPI));
			Assert.assertTrue(rateTextFromAPI.equalsIgnoreCase(rateTextFromUI),String.format("From UI %s, From API %s Rate not matching", rateTextFromUI, rateTextFromAPI));
			Logger.logComment(String.format("From UI %s, From API %s Rate not matching", rateTextFromUI, rateTextFromAPI));
			scrollToElement(countryListUI.get(i));
			WebElement logo = countryListUI.get(i).findElement(By.xpath("./..")).findElement(RGMTRecipientCardLogoXpath);
			Assert.assertTrue(logo.isDisplayed(), String.format("Country Logo '%s' is expected " + "but not displayed", RGMTRecipientCardLogoXpath));
			String imgSrc = countryFlagListUI.get(i).getAttribute("src");
			String reqCountryCode = "";
			for (String countryCode: countryCodeAll.keySet()) {
				if(countryCodeAll.get(countryCode).equalsIgnoreCase(countryTextFromUI))
					reqCountryCode = countryCode;
			}
			Logger.logComment("reqCountryCode = " + reqCountryCode);
			Assert.assertTrue(imgSrc.contains(reqCountryCode), String.format("Country flag image src '%s' is expected " + "but '%s' displayed", imgSrc, reqCountryCode));
		}
	}

	@Override
	public void clickToRemoveAllCountry() throws Exception {
		List<WebElement> countryList = findElementsBy(removeCountryListXpath);
		for (WebElement countryListName : countryList) {
			common.scrollAndClickElement(countryListName);
		}
	}

	@Override
	public void click5RandomCountryInThePage() throws Exception {
		List<WebElement> countryList = findElementsBy(addCountryListXpath);
		Logger.logComment("To tell number of country = " + countryList.size());
		Set<Integer> randomList = getRandomSet(8, countryList.size()-1, 5);
		for (int i = 0; i < countryList.size(); i++) {
			if (randomList.contains(i))
				common.scrollAndClickElement(countryList.get(i));
		}
	}

	@Override
	public void clickOnCancelButton() throws Exception {
		waitForElementToPresentAndDisplayed(cancelButtonTxtXpath, AutomationData.WAIT_TIME_60S);
		common.scrollAndClickElement(cancelButtonTxtXpath);
	}

	@Override
	public void verifyConfirmCancelRGMT() throws Exception {
		waitForElementToPresentAndDisplayed(rgmtCancelConfirmHeaderXpath, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(rgmtCancelConfirmContentXpath, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(rgmtCancelConfirmStayButton, AutomationData.WAIT_TIME_60S);
		waitForElementToPresentAndDisplayed(rgmtCancelConfirmLeaveButton, AutomationData.WAIT_TIME_60S);
	}

	@Override
	public void clickOnStayButton() throws Exception {
		common.scrollAndClickElement(rgmtCancelConfirmStayButton);
	}

	@Override
	public void clickOnLeaveButton() throws Exception {
		common.scrollAndClickElement(rgmtCancelConfirmLeaveButton);
	}
}