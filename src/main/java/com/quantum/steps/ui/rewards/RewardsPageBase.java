/**
 * Overview Tab WEB methods to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.rewards;

import com.quantum.interfaces.RewardsPageInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

import static com.quantum.locale.LocaleBase.isEnglish;
import static com.quantum.locale.LocaleBase.isFrench;


public abstract class RewardsPageBase extends PageObject_Base implements RewardsPageInterface {

    /* Locators for BMO MasterCard with CASH BACK */
    private static By rewardsMainTitle = By.xpath(String.format("(//*[contains(@id,'rewardscontainer')]//*[contains(@class,'fdc-title2 bold')])[1]"));
    private static By rewardsMCAirportExp = By.xpath(String.format("//fdc-card//*[contains(@class,'fdc-title1')]"));
    private static By rewardsMCAirportRegisterLink = By.xpath(String.format(".//*[starts-with(@id,'r-loungekey-mastercard')]"));
    private static By rewardsMCCashBackBalance = By.xpath("//*[contains(@id,'rewards-bmo-cash-back-balance')]");
    private static By rewardsMCCashBackEarned = By.xpath("//*[contains(@id,'rewards-bmo-cash-back-earned')]");
    private static By rewardsMCCashBackRedeemed = By.xpath("//*[contains(@id,'rewards-bmo-cash-back-redeemed')]");

    /* Locators for BMO MasterCard with AIR MILES */
    private static By collectorNumberLoc = By.xpath("//*[contains(@id,'rewards-airmiles-collector-number')]");
    public static String regexCollectorNumber = "[0-9]{11}";

    /* Locators for BMO Rewards */
    private static By collectorNumberBMORewardsLoc = By.xpath("//*[contains(@id,'rewards-bmo-rewards-collector-number')]");
    public static String regexBMORewardsCollectorNumber = "[0-9]{12}";
    private static By bmoRewardsPointsLoc = By.xpath("//*[contains(@id,'rewards-bmo-rewards-points')]");
    public static String regexBMORewardsPointEN = "^([1-9]\\d{0,2}(,\\d{3})*)|0$";
    public static String regexBMORewardsPointFR = "^(([1-9]\\d{0,2}(\\s\\d{3})*)|0)$";

    private static By compareCreditCardLinkLoc = By.xpath("//*[contains(@id,'r-compare-link')]//a");

    /* Locators for Club Rewards */
    private static By bmoRewardsPointsBalanceLoc = By.xpath("//*[contains(@id,'rewards-club-rewards-balance')]");
    private static By bmoRewardsPointsEarnedLoc = By.xpath("//*[contains(@id,'rewards-club-rewards-earned')]");

    private By getLocatorByContainsText(String childLocator) throws Exception {
        return By.xpath(String.format("//*[contains(text(),\"%s\")]",childLocator));
    }

    private By getLocatorByMatchedText(String childLocator) throws Exception {
        return By.xpath(String.format("//app-rewards//*[text()=\"%s\"]",childLocator));
    }


    @Override
    public void verifyTitleAndLabelsOnRewardTabForCashBack() throws Exception {
        Logger.logAction("Verifying Title, Sub-titles and all Labels under Rewards tab on Account Details page");
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsCashBackSummaryTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsCashBackStatementTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsCashBackLabelTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsCashBackEarnedTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsCashBackRedeemedTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsHeadsUpHeaderTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsCashBackHeadsUpMsgTxt), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyTitleAndLabelsOnRewardTabForAirMiles() throws Exception {
        Logger.logAction("Verifying Title, Sub-titles and all Labels under Rewards tab on Account Details page for Air Miles Card");
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsAirMilesSummaryTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsAirMilesStatementTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsAirMilesCashTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsAirMilesDreamTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsAirMilesTotalTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsHeadsUpHeaderTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsAirMilesHeadsUpMsgTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsAirMilesCollectorNumberLabelTxt), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyTitleAndLabelsOnRewardTabForBMORewards() throws Exception {
        Logger.logAction("Verifying Title, Sub-titles and all Labels under Rewards tab on Account Details page for BMO Rewards");
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsBMORewardsSummaryTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsBMORewardsPointsLabelTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsHeadsUpHeaderTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsBMORewardsHeadsUpMsgTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsAirMilesCollectorNumberLabelTxt), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyTitleAndLabelsOnRewardTabForClubRewards() throws Exception {
        Logger.logAction("Verifying Title, Sub-titles and all Labels under Rewards tab on Account Details page for Club Rewards");
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsClubRewardsSummaryTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsClubRewardsStatementTitleTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsClubRewardsPointsBalanceLabelTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsClubRewardsPointsEarnedLabelTxt) , AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsHeadsUpHeaderTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsClubRewardsHeadsUpMsgTxt), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyMainTitleOnRewardTab(By expectedLocator, String expectedText) throws Exception {
        Logger.logAction("Verifying the Main Title under Rewards tab on Account Details page");
        WebElement elm = findElementByAndTime(expectedLocator, AutomationData.WAIT_TIME_20S);
        String actualTxt = replaceNBSP(elm.getText());
        if (actualTxt.trim().contains(expectedText)){
            Logger.logComment(String.format("Expected Title '%s' matched with Actual Title '%s'",expectedText, actualTxt));
        }
        else{
            Assert.fail(String.format("Expected Title '%s' did not match with Actual Title '%s'",expectedText, actualTxt));
        }
    }

    @Override
    public void verifyMainTitleOnRewardTabForCashBack() throws Exception{
        verifyMainTitleOnRewardTab(rewardsMainTitle,LocaleWeb.RewardsPage.rewardsCashBackMainTitleTxt);
    }

    @Override
    public void verifyMainTitleOnRewardTabForAirMiles() throws Exception{
        verifyMainTitleOnRewardTab(rewardsMainTitle,LocaleWeb.RewardsPage.rewardsAirMilesMainTitleTxt);
    }

    @Override
    public void verifyMainTitleOnRewardTabForBMORewards() throws Exception{
        verifyMainTitleOnRewardTab(rewardsMainTitle,LocaleWeb.RewardsPage.rewardsBMORewardsMainTitleTxt);
    }

    @Override
    public void verifyMainTitleOnRewardTabForClubRewards() throws Exception{
        verifyMainTitleOnRewardTab(rewardsMainTitle,LocaleWeb.RewardsPage.rewardsClubRewardsMainTitleTxt);
    }

    @Override
    public void getAndVerifyCollectorNumber() throws Exception {
        WebElement elmCollectorNumber = findElementBy(collectorNumberLoc);
        scrollToElement(elmCollectorNumber);
        String sCollectorNumber = elmCollectorNumber.getText().trim();
        Boolean bCollectorNumber = isPatternMatches(sCollectorNumber, regexCollectorNumber);
        if (bCollectorNumber){
            Logger.logComment(String.format("Collector number '%s' matched with Regex pattern on Reward page", sCollectorNumber));
        }
        else{
            Logger.logWarning(String.format("Collector number '%s' is not as per specifications on Reward page",sCollectorNumber));
            Assert.fail(String.format("Collector number '%s' is not as per specifications",sCollectorNumber));
        }
    }

    @Override
    public void clickAndVerifyRedeemYourCashBackNavigation() throws Exception {
        Logger.logAction(String.format("verifying Redeem your cash back rewards button and Click to check navigation"));
        WebElement elm = findElementByAndTime(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsRedeemYourCashBackBtnTxt),AutomationData.WAIT_TIME_10S);
        elm.click();
        verifyLinkOnNewWindow(LocaleWeb.RewardsPage.redeemCashBackNavigationTxt);
    }

    @Override
    public void clickAndVerifyCompareCreditCardLinkNavigation() throws Exception {
        Logger.logAction(String.format("verifying Compare Credit Card Rewards Link and Click to check navigation"));
        WebElement elm = findElementByAndTime(compareCreditCardLinkLoc, AutomationData.WAIT_TIME_10S);
        elm.click();
        verifyLinkOnNewWindow(LocaleWeb.RewardsPage.compareCreditCardLinkNavigationTxt);
    }

    @Override
    public void verifyTitleAndLabelsOnRewardTabForSecondaryUser() throws Exception {
        Logger.logAction("Verifying Title, Sub-titles and all Labels under Rewards tab on Account Details page for Secondary user");
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsHeadsUpHeaderTxt), AutomationData.WAIT_TIME_10S);
        waitForElementToLoadBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsSecondaryUserHeadsUpMsgTxt), AutomationData.WAIT_TIME_10S);
    }

    @Override
    public void verifyHeadingOfAirportExperiences() throws Exception {
        Logger.logAction("Verifying Airport Experience section when customer has access to LoungeKey");
        WebElement elm = findElementBy(rewardsMCAirportExp);
        scrollToElement(elm);
        String actualTxt = elm.getText();
        if (actualTxt.trim().contains(LocaleWeb.RewardsPage.rewardsMCAirportExpTxt)){
            Logger.logComment(String.format("Expected '%s' Header has matched with Actual Header '%s'",LocaleWeb.RewardsPage.rewardsMCAirportExpTxt, actualTxt));
        }
        else{
            Assert.fail(String.format("Expected '%s' Header did not match with Actual Header '%s'",LocaleWeb.RewardsPage.rewardsMCAirportExpTxt, actualTxt));
        }
    }

    @Override
    public void clickAndVerifyRegisterLinkNavigationForAirportExp() throws Exception {
        Logger.logAction(String.format("verifying register link for Airport Experiences and Click to check navigation"));
        WebElement elm = findElementByAndTime(rewardsMCAirportRegisterLink,AutomationData.WAIT_TIME_10S);
        elm.click();
        verifyLinkOnNewWindow(LocaleWeb.RewardsPage.redeemBMOrewardsNavigationTxt);
    }

    @Override
    public void verifyDescriptionOfAirportExperiences() throws Exception {
        Logger.logAction("Verifying Airport Experience Description text when customer has access to LoungeKey");
        WebElement elm = findElementBy(getLocatorByContainsText(LocaleWeb.RewardsPage.rewardsMCAirportExpDesTxt));
        scrollToElement(elm);
        String actualTxt = elm.getText();
        if (actualTxt.trim().contains(LocaleWeb.RewardsPage.rewardsMCAirportExpDesTxt)){
            Logger.logComment(String.format("Expected '%s' Description has matched with Actual Description '%s'",LocaleWeb.RewardsPage.rewardsMCAirportExpDesTxt, actualTxt));
        }
        else{
            Assert.fail(String.format("Expected '%s' Description did not match with Actual Description '%s'",LocaleWeb.RewardsPage.rewardsMCAirportExpDesTxt, actualTxt));
        }
    }

    @Override
    public void verifyAmountFormatOnRewards(By expectedLocator) throws Exception {
        Logger.logAction("Verifying Amount field value under Rewards Tab");
        WebElement elm = findElementBy(expectedLocator);
        String amount = elm.getText();
        boolean isAmountFormat = common.isAmountFormatValid(amount);
        if (isAmountFormat){
            Logger.logComment(String.format("Amount Format '%s' is as per Data Dictionary on Rewards page", amount));
        }
        else{
            Logger.logWarning(String.format("Amount Format '%s' is not as per Data Dictionary on Rewards page",amount));
            Assert.fail("Amount Format is not as per Data Dictionary on Rewards page");
        }
    }

    @Override
    public void verifyCashBackBalanceAmountFormat() throws Exception {
        Logger.logAction("Verifying Amount format for BMO CashBack Balance");
        verifyAmountFormatOnRewards(rewardsMCCashBackBalance);
    }

    @Override
    public void verifyCashBackEarnedAmountFormat() throws Exception {
        Logger.logAction("Verifying Amount format for BMO CashBack Earned");
        verifyAmountFormatOnRewards(rewardsMCCashBackEarned);
    }

    @Override
    public void verifyCashBackRedeemedAmountFormat() throws Exception {
        Logger.logAction("Verifying Amount format for BMO CashBack Redeemed");
        verifyAmountFormatOnRewards(rewardsMCCashBackRedeemed);
    }

    @Override
    public void clickAndVerifySpendYourMilesNavigation() throws Exception {
        Logger.logAction(String.format("verifying Spend your miles rewards button and Click to check navigation"));
        WebElement elm = findElementByAndTime(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsAirMilesSpendYourMilesBtnTxt), AutomationData.WAIT_TIME_10S);
        elm.click();
        verifyLinkOnNewWindow(LocaleWeb.RewardsPage.redeemBMOrewardsNavigationTxt);
    }

    @Override
    public void getAndVerifyCollectorNumberForBMORewards() throws Exception {
        WebElement elmCollectorNumber = findElementBy(collectorNumberBMORewardsLoc);
        scrollToElement(elmCollectorNumber);
        String sCollectorNumber = replaceNBSP(elmCollectorNumber.getText());
        Boolean bCollectorNumber = isPatternMatches(sCollectorNumber, regexBMORewardsCollectorNumber);
        if (bCollectorNumber){
            Logger.logComment(String.format("Collector number '%s' matched with Regex pattern on Reward page for BMO Rewards", sCollectorNumber));
        }
        else{
            Logger.logWarning(String.format("Collector number '%s' is not as per specifications on Reward page for BMO Rewards",sCollectorNumber));
            Assert.fail(String.format("Collector number '%s' is not as per specifications on Reward page for BMO Rewards",sCollectorNumber));
        }
    }

    @Override
    public void clickAndVerifySpendYourRewardsPointsNavigation() throws Exception {
        Logger.logAction(String.format("verifying Spend your rewards points button and Click to check navigation"));
        WebElement elm = findElementByAndTime(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsBMORewardsSpendYourPointsBtnTxt), AutomationData.WAIT_TIME_10S);
        elm.click();
        verifyLinkOnNewWindow(LocaleWeb.RewardsPage.redeemBMOrewardsNavigationTxt);
    }

    @Override
    public void getAndVerifyBMORewardsPoints() throws Exception {
        WebElement elmRewardsPoints = findElementBy(bmoRewardsPointsLoc);
        scrollToElement(elmRewardsPoints);
        Boolean bCollectorNumber=false;
        String sRewardsPoints = replaceNBSP(elmRewardsPoints.getText());
        if (isEnglish()) {
             bCollectorNumber = isPatternMatches(sRewardsPoints, regexBMORewardsPointEN);
        }else if (isFrench()) {
             bCollectorNumber = isPatternMatches(sRewardsPoints, regexBMORewardsPointFR);
        }
        if (bCollectorNumber) {
            Logger.logComment(String.format("BMO Rewards Points '%s' matched with Regex pattern on Reward page for BMO Rewards", sRewardsPoints));
        } else {
            Logger.logWarning(String.format("BMO Rewards Points '%s' is not as per specifications on Reward page for BMO Rewards", sRewardsPoints));
            Assert.fail(String.format("BMO Rewards Points '%s' is not as per specifications on Reward page for BMO Rewards", sRewardsPoints));
        }
    }

    @Override
    public void clickAndVerifyCompareDinersClubCardLinkNavigation() throws Exception {
        Logger.logAction(String.format("verifying Compare Diners Club Card Rewards Link and Click to check navigation"));
        List<WebElement> ls = findElementsBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsClubCompareDinersClubCardsLinkTxt));
        if(ls.size() > 0){
            Logger.logComment(String.format("Compare Diners Club Card Link exists on Rewards page"));
            for(int i=0; i < ls.size(); i++){
                scrollToElement(ls.get(i));
                ls.get(i).click();
                verifyLinkOnNewWindow(LocaleWeb.RewardsPage.redeemClubrewardsNavigationTxt);
            }
        }
        else {
            Logger.logWarning(String.format("Compare Diners Club Card Rewards Link is missing"));
            Assert.fail("Compare Diners Club Card Rewards Link is missing");
        }
    }

    @Override
    public void verifyClubRewardsPointsBalance() throws Exception {
        WebElement elmRewardsPoints = findElementBy(bmoRewardsPointsBalanceLoc);
        scrollToElement(elmRewardsPoints);
        Boolean bCollectorNumber=false;
        String sRewardsPoints = replaceNBSP(elmRewardsPoints.getText());
        if (isEnglish()) {
             bCollectorNumber = isPatternMatches(sRewardsPoints, regexBMORewardsPointEN);
        }else if (isFrench()) {
             bCollectorNumber = isPatternMatches(sRewardsPoints, regexBMORewardsPointFR);
        }
        if (bCollectorNumber) {
            Logger.logComment(String.format("Balance Club Rewards Points '%s' matched with Regex pattern on Reward page for Club Rewards", sRewardsPoints));
        } else {
            Logger.logWarning(String.format("Balance Club Rewards Points '%s' is not as per specifications on Reward page for Club Rewards", sRewardsPoints));
            Assert.fail(String.format("Balance Club Rewards Points '%s' is not as per specifications on Reward page for Club Rewards", sRewardsPoints));
        }
    }

    @Override
    public void verifyClubRewardsPointsEarned() throws Exception {
        WebElement elmRewardsPoints = findElementBy(bmoRewardsPointsEarnedLoc);
        scrollToElement(elmRewardsPoints);
        Boolean bCollectorNumber=false;
        String sRewardsPoints = replaceNBSP(elmRewardsPoints.getText());
        if (isEnglish()) {
             bCollectorNumber = isPatternMatches(sRewardsPoints, regexBMORewardsPointEN);
        }else if (isFrench()) {
             bCollectorNumber = isPatternMatches(sRewardsPoints, regexBMORewardsPointFR);
        }
        if (bCollectorNumber) {
            Logger.logComment(String.format("Earned Club Rewards Points '%s' matched with Regex pattern on Reward page for Club Rewards", sRewardsPoints));
        } else {
            Logger.logWarning(String.format("Earned Club Rewards Points '%s' is not as per specifications on Reward page for Club Rewards", sRewardsPoints));
            Assert.fail(String.format("Earned Club Rewards Points '%s' is not as per specifications on Reward page for Club Rewards", sRewardsPoints));
        }
    }

    @Override
    public void verifySpendYourClubRewardsPointsNavigation() throws Exception {
        Logger.logAction(String.format("verifying Spend your club rewards points button and Click to check navigation"));
        List<WebElement> ls = findElementsBy(getLocatorByMatchedText(LocaleWeb.RewardsPage.rewardsClubRewardsSpendYourPointsBtnTxt));
        if(ls.size() > 0){
            Logger.logComment(String.format("Spend your club rewards points button exists on Rewards page"));
            for(int i=0; i < ls.size(); i++){
                scrollToElement(ls.get(i));
                ls.get(i).click();
                verifyLinkOnNewWindow(LocaleWeb.RewardsPage.redeemClubrewardsNavigationTxt);
            }
        }
        else {
            Logger.logWarning(String.format("Spend your club rewards points button is missing"));
            Assert.fail("Spend your club rewards points button is missing");
        }
    }
}
