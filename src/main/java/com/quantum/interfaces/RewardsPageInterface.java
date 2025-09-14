
package com.quantum.interfaces;

import org.mozilla.javascript.EcmaError;
import org.openqa.selenium.By;

public interface RewardsPageInterface {

    /**
     * Verifying to Title, SubTitles and All the Labels on Rewards Tab for CashBack card
     * @throws Exception
     */
    void verifyTitleAndLabelsOnRewardTabForCashBack() throws Exception;

    /**
     * Verifying to Title, SubTitles and All the Labels on Rewards Tab for Air Miles card
     * @throws Exception
     */
    void verifyTitleAndLabelsOnRewardTabForAirMiles() throws Exception;

    /**
     * Get and Verifying Title on Rewards Tab
     * @throws Exception
     */
    void verifyMainTitleOnRewardTab(By expectedLocator, String expectedText) throws Exception;

    /**
     * Verifying the Main Title on Rewards Tab for CashBack Card
     * @throws Exception
     */
    void verifyMainTitleOnRewardTabForCashBack() throws Exception;

    /**
     * Verifying the Main Title on Rewards Tab for AirMiles Card
     * @throws Exception
     */
    void verifyMainTitleOnRewardTabForAirMiles() throws Exception;

    /**
     * Click and Verify Redeem Your Cash Back Navigation on Rewards Tab
     * @throws Exception
     */
    void clickAndVerifyRedeemYourCashBackNavigation() throws Exception;

    /**
     * Click and Verify Spend your miles Navigation on Rewards Tab
     * @throws Exception
     */
    void clickAndVerifySpendYourMilesNavigation() throws Exception;

    /**
     * Click and Verify Compare Credit Card Reward Link Navigation on Rewards Tab
     * @throws Exception
     */
    void clickAndVerifyCompareCreditCardLinkNavigation() throws Exception;

    /**
     * Get and Verify Collector Number on Rewards page
     * @throws Exception
     */
    void getAndVerifyCollectorNumber()throws Exception;

    /**
     * Verifying to Title, SubTitles and All the Labels on Rewards Tab for Secondary user
     * @throws Exception
     */
    void verifyTitleAndLabelsOnRewardTabForSecondaryUser() throws Exception;

    /**
     * Verifying the Heading of Airport exp. section when user has access to LoungeKey
     * @throws Exception
     */
    void verifyHeadingOfAirportExperiences() throws Exception;

    /**
     * Click and Verify Register Link Navigation under Airport Exp. section
     * @throws Exception
     */
    void clickAndVerifyRegisterLinkNavigationForAirportExp() throws Exception;

    /**
     * Verifying the description when user has access to LoungeKey
     * @throws Exception
     */
    void verifyDescriptionOfAirportExperiences() throws Exception;

    /**
     * Verifying the Amount Format based on expected Locator
     * @throws Exception
     */
    void verifyAmountFormatOnRewards(By expectedLocator) throws Exception;

    /**
     * Verifying the Amount Format for Cash Back Balance
     * @throws Exception
     */
    void verifyCashBackBalanceAmountFormat() throws Exception;

    /**
     * Verifying the Amount Format for Cash Back Earned
     * @throws Exception
     */
    void verifyCashBackEarnedAmountFormat() throws Exception;

    /**
     * Verifying the Amount Format for Cash Back Redeemed
     * @throws Exception
     */
    void verifyCashBackRedeemedAmountFormat() throws Exception;

    /**
     * Verifying the Title and Label on Rewards tab for BMO Rewards
     * @throws Exception
     */
    void verifyTitleAndLabelsOnRewardTabForBMORewards() throws Exception;

    /**
     * Verifying the Main Title on Rewards tab for BMO Rewards
     * @throws Exception
     */
    void verifyMainTitleOnRewardTabForBMORewards() throws Exception;

    /**
     * Verifying the Collector Number on Rewards tab for BMO Rewards
     * @throws Exception
     */
    void getAndVerifyCollectorNumberForBMORewards() throws Exception;

    /**
     * Click and Verifying the Naviation for Spend Your Rewards button on Rewards tab for BMO Rewards
     * @throws Exception
     */
    void clickAndVerifySpendYourRewardsPointsNavigation() throws Exception;

    /**
     * Verifying the formatting of Rewards Points on Rewards tab for BMO Rewards
     * @throws Exception
     */
    void getAndVerifyBMORewardsPoints() throws Exception;

    /**
     * Verifying the Title and Label on Rewards tab for Club Rewards
     * @throws Exception
     */
    void verifyTitleAndLabelsOnRewardTabForClubRewards() throws Exception;

    /**
     * Verifying the Main Title on Rewards tab for Club Rewards
     * @throws Exception
     */
    void verifyMainTitleOnRewardTabForClubRewards() throws Exception;

    /**
     * Click and Verifying the Navigation for Compare Diners Club Card link on Rewards tab for Club Rewards
     * @throws Exception
     */
    void clickAndVerifyCompareDinersClubCardLinkNavigation() throws Exception;

    /**
     * Verifying the formatting of Rewards Points Balance on Rewards tab for Club Rewards
     * @throws Exception
     */
    void verifyClubRewardsPointsBalance() throws Exception;

    /**
     * Verifying the formatting of Rewards Points Earned on Rewards tab for Club Rewards
     * @throws Exception
     */
    void verifyClubRewardsPointsEarned() throws Exception;

    /**
     * Click and Verifying the navigation of Spend your Club Rewards button on Rewards tab for Club Rewards
     * @throws Exception
     */
    void verifySpendYourClubRewardsPointsNavigation() throws Exception;

}
