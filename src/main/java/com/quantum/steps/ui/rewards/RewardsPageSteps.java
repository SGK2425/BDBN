/**
 * Account Summary steps to be used by feature files / scripts to be defined in here. Created by Vivek Gupta - 2nd March 2021
 */
package com.quantum.steps.ui.rewards;

import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import cucumber.api.java.en.Then;

public class RewardsPageSteps extends PageObject_Base {

    @QAFTestStep
    @Then("^Verify Title and Sub-titles and all labels on Rewards tab for CashBack$")
    public void verifyTitleAndLabelsOnRewardTabForCashBack() throws Exception {
        Logger.logStep("Verifying all the title, sub-titles and labels on rewards page");
        rewards.verifyTitleAndLabelsOnRewardTabForCashBack();
    }

    @QAFTestStep
    @Then("^Verify Title, Sub-titles and all labels on Rewards tab for AirMiles$")
    public void verifyTitleAndLabelsOnRewardTabForAirMiles() throws Exception {
        Logger.logStep("Verifying all the title, sub-titles and labels on rewards page");
        rewards.verifyTitleAndLabelsOnRewardTabForAirMiles();
    }

    @QAFTestStep
    @Then("^Verify the Navigation of Redeem Your Cash Back Rewards Button$")
    public void clickAndVerifyRedeemYourCashBackNavigation() throws Exception {
        Logger.logStep("Verifying that the user is navigated to expected page");
        rewards.clickAndVerifyRedeemYourCashBackNavigation();
    }

    @QAFTestStep
    @Then("^Verify the Navigation of Spend Your Miles Rewards Button$")
    public void clickAndVerifySpendYourMilesNavigation() throws Exception {
        Logger.logStep("Verifying that the user is navigated to expected page");
        rewards.clickAndVerifySpendYourMilesNavigation();
    }

    @QAFTestStep
    @Then("^Verify the Navigation of Compare Credit Card Rewards Link$")
    public void clickAndVerifyCompareCreditCardLinkNavigation() throws Exception {
        Logger.logStep("Verifying that the user is navigated to expected page");
        rewards.clickAndVerifyCompareCreditCardLinkNavigation();
    }

    @QAFTestStep
    @Then("^Verify the Main Title Text on Reward tab for CashBack$")
    public void verifyMainTitleOnRewardTabForCashBack() throws Exception {
        Logger.logStep("Verifying that actual and expected title on Rewards page");
        rewards.verifyMainTitleOnRewardTabForCashBack();
    }

    @QAFTestStep
    @Then("^Verify the Main Title Text on Reward tab for AirMiles")
    public void verifyMainTitleOnRewardTabForAirMiles() throws Exception {
        Logger.logStep("Verifying that actual and expected title on Rewards page");
        rewards.verifyMainTitleOnRewardTabForAirMiles();
    }

    @QAFTestStep
    @Then("^Verify the Content on Rewards page with Secondary user$")
    public void verifyTitleAndLabelsOnRewardTabForSecondaryUser() throws Exception {
        Logger.logStep("Verifying the Subtitles and Labels on Rewards page when login with secondary user");
        rewards.verifyTitleAndLabelsOnRewardTabForSecondaryUser();
    }

    @QAFTestStep
    @Then("^Verify the Header for Airport Experience when Customer has access to LoungeKey$")
    public void verifyHeadingOfAirportExperiences() throws Exception {
        Logger.logStep("Verify the Header for Airpot Experience when Customer has access to LoungeKey");
        rewards.verifyHeadingOfAirportExperiences();
    }

    @QAFTestStep
    @Then("^Verify the Navigation for Registration Link for Airport Experience$")
    public void clickAndVerifyRegisterLinkNavigationForAirportExp() throws Exception {
        Logger.logStep("Verifying the Subtitles and Labels on Rewards page when login with secondary user");
        rewards.clickAndVerifyRegisterLinkNavigationForAirportExp();
    }

    @QAFTestStep
    @Then("^Verify the Description for Airport Experience when Customer has access to LoungeKey$")
    public void verifyDescriptionOfAirportExperiences() throws Exception {
        Logger.logStep("Verifying the Subtitles and Labels on Rewards page when login with secondary user");
        rewards.verifyDescriptionOfAirportExperiences();
    }

    @QAFTestStep
    @Then("^Verify Amount format for BMO Cashback Balance on Rewards Page$")
    public void verifyCashBackBalanceAmountFormat() throws Exception {
        Logger.logStep("Verifying the Amount Format for Balance");
        rewards.verifyCashBackBalanceAmountFormat();
    }

    @QAFTestStep
    @Then("^Verify Amount format for BMO Cashback Earned on Rewards Page$")
    public void verifyCashBackEarnedAmountFormat() throws Exception {
        Logger.logStep("Verifying the Amount Format for Earned");
        rewards.verifyCashBackEarnedAmountFormat();
    }

    @QAFTestStep
    @Then("^Verify Amount format for BMO Cashback Redeemed on Rewards Page$")
    public void verifyCashBackRedeemedAmountFormat() throws Exception {
        Logger.logStep("Verifying the Amount Format for Redeemed");
        rewards.verifyCashBackRedeemedAmountFormat();
    }

    @QAFTestStep
    @Then("^Verify Collector Number format for BMO AirMiles Card on Rewards Page$")
    public void getAndVerifyCollectorNumber() throws Exception {
        Logger.logStep("Verifying the Collector Number Format for AirMiles Card");
        rewards.getAndVerifyCollectorNumber();
    }


    @QAFTestStep
    @Then("^Verify the Main Title Text on Reward tab for  BMO Rewards")
    public void verifyMainTitleOnRewardTabForBMORewards() throws Exception {
        Logger.logStep("Verifying that actual and expected title on Rewards page");
        rewards.verifyMainTitleOnRewardTabForBMORewards();
    }

    @QAFTestStep
    @Then("^Verify Rewards Points format for BMO Rewards Card on Rewards Page$")
    public void getAndVerifyBMORewardsPoints() throws Exception {
        Logger.logStep("Verifying the BMO Rewards Points Format for Balance");
        rewards.getAndVerifyBMORewardsPoints();
    }

    @QAFTestStep
    @Then("^Verify Collector Number format for BMO Rewards Card on Rewards Page$")
    public void getAndVerifyCollectorNumberForBMORewards() throws Exception {
        Logger.logStep("Verifying the Collector Number Format for BMO Rewards Card");
        rewards.getAndVerifyCollectorNumberForBMORewards();
    }

    @QAFTestStep
    @Then("^Verify the Navigation of Spend Your Rewards Points Rewards Button$")
    public void clickAndVerifySpendYourRewardsPointsNavigation() throws Exception {
        Logger.logStep("Verifying that the user is navigated to expected page");
        rewards.clickAndVerifySpendYourRewardsPointsNavigation();
    }

    @QAFTestStep
    @Then("^Verify Title, Sub-titles and all labels on Rewards tab for  BMO Rewards$")
    public void verifyTitleAndLabelsOnRewardTabForBMORewards() throws Exception {
        Logger.logStep("Verifying all the title, sub-titles and labels on rewards page");
        rewards.verifyTitleAndLabelsOnRewardTabForBMORewards();
    }

    @QAFTestStep
    @Then("^Verify the Main Title Text on Reward tab for Club Rewards")
    public void verifyMainTitleOnRewardTabForClubRewards() throws Exception {
        Logger.logStep("Verifying that actual and expected title on Rewards page");
        rewards.verifyMainTitleOnRewardTabForClubRewards();
    }

    @QAFTestStep
    @Then("^Verify Title, Sub-titles and all labels on Rewards tab for Club Rewards$")
    public void verifyTitleAndLabelsOnRewardTabForClubRewards() throws Exception {
        Logger.logStep("Verifying all the title, sub-titles and labels on rewards page");
        rewards.verifyTitleAndLabelsOnRewardTabForClubRewards();
    }

    @QAFTestStep
    @Then("^Verify Club Rewards Points Balance format for Club Rewards Card on Rewards Page$")
    public void verifyClubRewardsPointsBalance() throws Exception {
        Logger.logStep("Verifying the Rewards points balance Format for Club Rewards Card");
        rewards.verifyClubRewardsPointsBalance();
    }

    @QAFTestStep
    @Then("^Verify Club Rewards Points Earned format for Club Rewards Card on Rewards Page$")
    public void verifyClubRewardsPointsEarned() throws Exception {
        Logger.logStep("Verifying the Rewards points earned Format for Club Rewards Card");
        rewards.verifyClubRewardsPointsEarned();
    }

    @QAFTestStep
    @Then("^Verify the Navigation of Spend Your Club Rewards Button$")
    public void verifySpendYourClubRewardsPointsNavigation() throws Exception {
        Logger.logStep("Verifying that the user is navigated to expected page");
        rewards.verifySpendYourClubRewardsPointsNavigation();
    }

    @QAFTestStep
    @Then("^Verify the Navigation of Compare Diners Club Card Link$")
    public void clickAndVerifyCompareDinersClubCardLinkNavigation() throws Exception {
        Logger.logStep("Verifying that the user is navigated to expected page");
        rewards.clickAndVerifyCompareDinersClubCardLinkNavigation();
    }

}
