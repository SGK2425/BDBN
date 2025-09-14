package com.quantum.steps.ui.investmentAccount.gic;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableMap;
import com.quantum.interfaces.PurchaseGICInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.purchaseSecureForms.BOS_InitPurchaseGIC;
import com.quantum.steps.transactions.PurchaseGICTransaction;
import com.quantum.steps.transactions.PurchaseGICTransaction.PurchaseGICData;
import com.quantum.steps.ui.globals.freddy.*;
import oracle.ucp.util.Pair;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.Assert;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class PurchaseGICBase extends PageObject_Base implements PurchaseGICInterface {
    private static int maxDateLength = 20;
    private static int maxAmountLength = 20;
    private static int maxSinLength = 9;
    private static int maxJobRoleLength = 27;
    private static int maxNameLength = 25;
    private static BigDecimal minAmountToInvest = new BigDecimal("111111.00");

    private static String coOwnerSin = "000000000";
    private static String airMilesNo = "12345678910";
    private static Pattern patternName = Pattern.compile("^[a-zA-ZÀ-ÿ0-9-.' ]+$");
    private static Pattern patternJobRole = Pattern.compile("^[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyzéèêëàâîïôùûüçìòáíóúÉÈÊËÀÂÎÏÔÙÛÜÇÌÒÁÍÓÚ]+$");
    private static String[] listNotAllowedFrenchCharacters = {"Æ", "æ", "Ä", "ä", "Ë", "ë", "Î", "î", "Œ", "œ", "Ö", "ö", "Ù", "ù", "Ÿ", "ÿ"};
    private static String[] nameValidationData = {
            "-1101010", "Person's Name 500.",
            "Name !@#$% 999", "Name !@#$%^&*()<>?/{}[]`~<>?|",
            "ÆæÄäËëÎîŒœÖöÙùŸÿ"};

    /**
     * Investment option list having Key and corresponding translation value
     */
    private static Map<PurchaseGICTransaction.InvestmentOption, String> investmentOptionList =
            ImmutableMap.<PurchaseGICTransaction.InvestmentOption, String>builder()
                    .put(PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC,
                            LocaleWeb.InvestmentOptions.BMOAirMilesGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            LocaleWeb.InvestmentOptions.BMOCashableRateRiserGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            LocaleWeb.InvestmentOptions.BMOGuaranteedInvestmentCertificateGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            LocaleWeb.InvestmentOptions.BMORateOptimizerMaxGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            LocaleWeb.InvestmentOptions.BMORateOptimizerPlusGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            LocaleWeb.InvestmentOptions.BMORateRiserMAXGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            LocaleWeb.InvestmentOptions.BMORateRiserPLUSGIC)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORedeemableShortTermInvestmentCertificate,
                            LocaleWeb.InvestmentOptions.BMORedeemableShortTermInvestmentCertificate)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOShortTermInvestmentCertificate,
                            LocaleWeb.InvestmentOptions.BMOShortTermInvestmentCertificate)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt,
                            LocaleWeb.InvestmentOptions.BMOTermDepositReceipt)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarRedeemableShortTermInvestment,
                            LocaleWeb.InvestmentOptions.BMOUSDollarRedeemableShortTermInvestment)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt,
                            LocaleWeb.InvestmentOptions.BMOUSDollarTermDepositReceipt)
                    .build();

    /**
     * Investment option min and max amount to invest value pair if contributing towards an existing GIC
     */
    private static Map<PurchaseGICTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>> investmentOptionMinMaxValuesListForExistingGIC =
            ImmutableMap.<PurchaseGICTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>>builder()
                    .put(PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORedeemableShortTermInvestmentCertificate,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOShortTermInvestmentCertificate,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt,
                            new Pair<>(new BigDecimal("100000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarRedeemableShortTermInvestment,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("9999999999.99")))
                    .build();

    /**
     * Investment option min and max amount to invest value pair if contributing towards new GIC
     */
    private static Map<PurchaseGICTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>> investmentOptionMinMaxValuesListForNonExistingGIC =
            ImmutableMap.<PurchaseGICTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>>builder()
                    .put(PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORedeemableShortTermInvestmentCertificate,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOShortTermInvestmentCertificate,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt,
                            new Pair<>(new BigDecimal("100000.00"), new BigDecimal("999999.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarRedeemableShortTermInvestment,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("499999.00")))
                    .build();

    /**
     * Investment option interest rate shows up based on min and max amount to invest
     */
    private static Map<PurchaseGICTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>> investmentOptionInterestRateShowUpMinMaxValuesList =
            ImmutableMap.<PurchaseGICTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>>builder()
                    .put(PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORedeemableShortTermInvestmentCertificate,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOShortTermInvestmentCertificate,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("999999.99")))
                    //BMOTermDepositReceipt interest rates disappears based on term selected. Usen min and max values as 0.00 to ignore its validation.
                    .put(PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("0.00")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarRedeemableShortTermInvestment,
                            new Pair<>(new BigDecimal("5000.00"), new BigDecimal("499999.99")))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("499999.99")))
                    .build();

    /**
     * Investment option list having Key and corresponding important information content
     */
    private static Map<PurchaseGICTransaction.InvestmentOption, List<String>> investmentOptionImportantInformation =
            ImmutableMap.<PurchaseGICTransaction.InvestmentOption, List<String>>builder()
                    .put(PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMORedeemableShortTermInvestmentCertificate,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOShortTermInvestmentCertificate,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt,
                            List.of(
                                    // TODO: uncomment after https://jira.bmogc.net/browse/BDBN-10959
                                    // LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content6,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content7,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_Content8
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarRedeemableShortTermInvestment,
                            List.of(
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_Content6
                            ))
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt,
                            List.of(
                                    // TODO: uncomment after https://jira.bmogc.net/browse/BDBN-10959
                                    // LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content1,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content2,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content3,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content4,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content5,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content6,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content7,
                                    LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_Content8
                            ))
                    .build();

    /**
     * Investment option list having Key and corresponding translation value
     */
    private static Map<PurchaseGICTransaction.InvestmentOption, String> investmentAgreementPrivacyDisclosureLinks =
            ImmutableMap.<PurchaseGICTransaction.InvestmentOption, String>builder()
                    .put(PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoAirMilesGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoCashableRateRiserGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerMaxGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateOptimizerPlusGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserMAXGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoRateRiserPLUSGIC_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMORedeemableShortTermInvestmentCertificate,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoRedeemableShortTermInvestmentCertificate_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOShortTermInvestmentCertificate,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoShortTermInvestmentCertificate_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoTermDepositReceipt_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarRedeemableShortTermInvestment,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarRedeemableShortTermInvestment_PrivacyDisclosureLink)
                    .put(PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt,
                            LocaleWeb.PurchaseGIC.ImportantInformation.bmoUSDollarTermDepositReceipt_PrivacyDisclosureLink)
                    .build();

    // Global Locators Start

    private Takeover takeoverInvalidAddress = new Takeover(By.xpath("//app-inline-takeover-error//div[contains(@class,'inline-takeover')]"), 3);

    private List<Takeover> takeovers = List.of(
            new Takeover(By.xpath("//app-gic-purchase-step0//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-gic-purchase-step1//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-gic-purchase-step2//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-gic-purchase-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> titleBys = List.of(
            By.id("gic-purchase-step-0-takeover-takeover-title"),
            By.id("gic-purchase-step1-inline-takeover-takeover-title"),
            By.id("gic-purchase-step-2-takeover-takeover-title"),
            By.id("gic-purchase-step-3-takeover-takeover-title"));

    private static List<By> exitButtonBys = List.of(
            By.xpath(".//*[@id='gic-purchase-step-0-takeover-takeover-bottom-link']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='gic-purchase-step1-inline-takeover-takeover-bottom-link']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='gic-purchase-step-2-takeover-takeover-bottom-link']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='gic-purchase-step-3-takeover-takeover-bottom-link-text']//span[contains(@class, 'content-span')]"));

    private static List<By> primaryButtonBys = List.of(
            By.xpath(".//*[@id='gic-purchase-step-0-takeover-takeover-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='gic-purchase-step1-inline-takeover-takeover-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='gic-purchase-step-2-takeover-takeover-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='gic-purchase-step-3-takeover-takeover-primary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> confirmCancellationHeaderBys = List.of(
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-message')]//h2"));

    private static List<By> confirmCancellationInstructionsBys = List.of(
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//fdc-overlay-banner//*[contains(@class, 'dismiss-body')]"));

    private static List<By> confirmCancellationLeaveButtonBys = List.of(
            By.xpath("//*[@id='gic-purchase-step-0-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='overlay-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='gic-purchase-step-2-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='gic-purchase-step-3-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> confirmCancellationStayButtonBys = List.of(
            By.xpath("//*[@id='gic-purchase-step-0-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='overlay-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='gic-purchase-step-2-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='gic-purchase-step-3-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> stepperProgressBarTextBys = List.of(
            By.id("gic-purchase-step0-inline-takeover-takeover-stepper-step-label"),
            By.id("gic-purchase-step1-inline-takeover-takeover-stepper-step-label"),
            By.id("gic-purchase-step-2-takeover-takeover-stepper-step-label"),
            By.id("gic-purchase-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> stepperTitleBys = List.of(
            By.id("gic-purchase-step0-inline-takeover-takeover-stepper-step-name"),
            By.id("gic-purchase-step1-inline-takeover-takeover-stepper-step-name"),
            By.id("gic-purchase-step-2-takeover-takeover-stepper-step-name"),
            By.id("gic-purchase-step-3-takeover-takeover-stepper-step-name"));

    private static By interestRateContainerBy = By.xpath(".//*[text()[contains(., 'Interest rate')]]//parent::div[contains(@class, 'fdc-row')]");

    private static By importantInformationModalBy = By.xpath("//app-gic-purchase-step2//*[@id='gic-purchase-step-2-modal']//div[contains(@role, 'dialog')]");
    private static By importantInformationModalCloseButtonBy = By.xpath("//app-gic-purchase-step2//*[@id='global-modal-close-button']//span[contains(@class, 'content-span')]");

    private static By notificationBannerBy = By.xpath(".//fdc-notification-banner//div[@role='alert']");
    private static By step2EditButtonBy = By.xpath(".//*[@id='gic-purchase-step-2-takeover-takeover-secondary-button']//span[contains(@class, 'content-span')]");
    private static By step2ImportantInformationReadMoreBy = By.xpath("//*[@id='gic-purchase-step-2-important-info']//a");

    private static By step2PurchaseAgreementLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-2-bmo-purchase-agreements-link']//a");
    private static By step2PrivacyDisclosureLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-2-terms-and-conditions-link']//a");
    private static By step2CDICLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-2-cdic-link']//a");

    private static By step3HeaderBy = By.id("gic-purchase-step-3-title");
    private static By step3SubHeaderBy = By.id("gic-purchase-step-3-description");
    private static By step3PrintButtonBy = By.id("gic-purchase-step-3-print-button");
    private static By step3ReferenceNumberLabelBy = By.id("gic-purchase-step-3-reference");

    // Global Locators End

    // Step 0 Locators

    private static By step0ProductDetailsAndFeaturesLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-0-gic-products-link']//a");
    private static By step0HelpChooseInvestmentLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-0-help-choose-investment-link']//a");
    private static By step0LearningCentreLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-0-learning-centre-link']//a");
    private static By step0BookAnAppointmentLinkBy = By.xpath("//fdc-link[@id='gic-purchase-step-0-book-appointment-link']//a");

    private InputLocatorProvider step0ConfirmsHeWillThisAccountAlone =
            new InputLocatorProvider("gic-purchase-step-0-personal-transaction-button",
                    InputLocatorProvider.ControlType.RadioGroup,
                    this.takeovers.get(0).getModalWindowLocator());

    // Step 0 Locators

    // Step 1 Locators

    private static By hideShowSin = By.xpath(".//fdc-input[@id='gic-purchase-step1-sin']//span[contains(@class, 'icon-button')]");
    private static By updateContactInfoLinkBy = By.xpath("(.//a[contains(@class, 'link')])[1]");
    private static By interestRatesLinkBy = By.xpath("(.//a[contains(@class, 'link')])[2]");

    private static By termToolTipIconOpenBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'information')])[1]");
    private static By termToolTipIconCloseBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'close')])[1]");
    private static By interestFrequencyToolTipIconOpenBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'information')])[2]");
    private static By interestFrequencyToolTipIconCloseBy = By.xpath(".//fdc-popover//div[@id='gic-frequency-info']//*[contains(@class, 'close')]");
    private static By renewalInstructionsToolTipIconOpenBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'information')])[3]");
    private static By renewalInstructionsToolTipIconCloseBy = By.xpath("//fdc-popover//div[@id='gic-renewal-info']//*[contains(@class, 'close')]");

    private InputLocatorProvider sin = new InputLocatorProvider("gic-purchase-step1-sin",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider dateOfBirth = new InputLocatorProvider("gic-purchase-step1-dob",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider employmentStatus = new InputLocatorProvider("gic-purchase-step1-employment-status",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobCategory = new InputLocatorProvider("gic-purchase-step1-employment-category",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobTitle = new InputLocatorProvider("gic-purchase-step1-employment-title",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobRole = new InputLocatorProvider("gic-purchase-step1-employment-description",
            this.takeovers.get(1).getModalWindowLocator());

    private InputLocatorProvider hasCoOwner =
            new InputLocatorProvider("gic-purchase-step1-co-owner-radio",
                    InputLocatorProvider.ControlType.RadioGroup,
                    this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider coOwnerTitle = new InputLocatorProvider("gic-purchase-step1-co-owner-title",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider coOwnerFirstName = new InputLocatorProvider("gic-purchase-step1-co-owner-first-name",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider coOwnerLastName = new InputLocatorProvider("gic-purchase-step1-co-owner-last-name",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider coOwnerSIN = new InputLocatorProvider("gic-purchase-step1-co-owner-sin",
            this.takeovers.get(1).getModalWindowLocator());
    private static By hideShowCoOwnerSin = By.xpath(".//fdc-input[@id='gic-purchase-step1-co-owner-sin']//span[contains(@class, 'icon-button')]");

    private InputLocatorProvider investmentOption = new InputLocatorProvider("gic-purchase-step1-investment-option",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider airMilesCollectorNumber = new InputLocatorProvider("gic-purchase-step1-investment-air-miles",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider amountToInvest = new InputLocatorProvider("gic-purchase-step1-investment-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider term = new InputLocatorProvider("gic-purchase-step1-investment-term",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider interestFrequency = new InputLocatorProvider("gic-purchase-step1-investment-frequency",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider renewalInstructions = new InputLocatorProvider("gic-purchase-step1-investment-renewal",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());

    private InputLocatorProvider openNewAccount = new InputLocatorProvider("gic-purchase-step1-contribution-existing-radio",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider contributeToGIC = new InputLocatorProvider("gic-purchase-step1-contribution-gic",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider accountToDebit = new InputLocatorProvider("gic-purchase-step1-contribution-account-debit",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());

    private By maturityDate = new ByChained(this.takeovers.get(1).getModalWindowLocator(),
            By.xpath(String.format(".//*[text()[contains(., \"%s\")]]//following-sibling::div",
                    LocaleWeb.PurchaseGIC.maturityDate)));

    private By manageProfileTitle = By.xpath(String.format("//app-landing//*[text()[contains(., \"%s\")]]",
            LocaleWeb.ManageProfile.myProfileTitleText));

    // Step 2 Locators
    private static By step2HideShowSin = By.xpath(".//fdc-input[@id='gic-purchase-step-2-sin-value']//span[contains(@class, 'icon-button')]");
    private static By step2HideShowCoOwnerSin = By.xpath(".//fdc-input[@id='gic-purchase-step-2-co-owner-sin-value']//span[contains(@class, 'icon-button')]");

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(titleBys.get(currentStep), LocaleWeb.PurchaseGIC.header);
        //Verify Stepper Label
        takeover.verifyStepLabelOnStepX(currentStep,
                stepperTitleBys.get(currentStep),
                new String[]{
                        LocaleWeb.TakeoverThreeSteps.stepOneProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepTwoProgressBarTitle,
                        LocaleWeb.TakeoverThreeSteps.stepThreeProgressBarTitle
                });
        //Verify Stepper's Label
        takeover.verifyStepTextOnStepX(currentStep,
                stepperProgressBarTextBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
        //Verify the Progress Bar
        takeover.verifyProgressBarOnStepX(currentStep,
                GlobalsWeb.stepperProgressBarIndicatorsBy);
        //Verify Exit Button is present
        takeover.verifyExitButtonOnStepX(currentStep,
                exitButtonBys.toArray(new By[exitButtonBys.size()]),
                new String[]{
                        LocaleWeb.PurchaseGIC.exitButton,
                        LocaleWeb.PurchaseGIC.exitButton,
                        LocaleWeb.PurchaseGIC.exitButton,
                        LocaleWeb.PurchaseGIC.exitButton
                },
                true);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                primaryButtonBys.toArray(new By[primaryButtonBys.size()]),
                new String[]{
                        LocaleWeb.PurchaseGIC.step0PrimaryButton,
                        LocaleWeb.PurchaseGIC.primaryButton,
                        LocaleWeb.PurchaseGIC.step2PrimaryButton,
                        LocaleWeb.PurchaseGIC.step3PrimaryButton
                },
                true);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Reference Number is present
        takeover.verifyReferenceNumberOnStepX(currentStep,
                step3ReferenceNumberLabelBy,
                LocaleWeb.PurchaseGIC.step3RefNumberHeader);
    }

    @Override
    public void verifyUserIsOnTakeoverStepX(int currentStep) throws Exception {
        takeovers.get(currentStep).verifyStepTextOnStepX(currentStep,
                stepperProgressBarTextBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.stepProgressBarText);
    }

    @Override
    public void clickOnTakeoverPrimaryButton(int currentStep) throws Exception {
        Thread.sleep(4000);
        takeovers.get(currentStep).clickOnPrimaryButton(primaryButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverExitButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnExitButton(exitButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverEditButton() throws Exception {
        takeovers.get(2).clickOnEditButton(step2EditButtonBy);
    }

    @Override
    public void verifyConfirmCancellationComponents(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        takeover.verifyConfirmCancellationHeader(
                confirmCancellationHeaderBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationHeader);
        takeover.verifyConfirmCancellationInstructions(
                confirmCancellationInstructionsBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationInstructions);
        takeover.verifyConfirmCancellationLeaveButton(
                confirmCancellationLeaveButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationLeaveButtonText);
        takeover.verifyConfirmCancellationStayButton(
                confirmCancellationStayButtonBys.get(currentStep),
                LocaleWeb.TakeoverThreeSteps.confirmCancellationStayButtonText);
    }

    @Override
    public void clickOnTakeoverStayButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnStayButton(confirmCancellationStayButtonBys.get(currentStep));
    }

    @Override
    public void clickOnTakeoverLeaveButton(int currentStep) throws Exception {
        takeovers.get(currentStep).clickOnLeaveButton(confirmCancellationLeaveButtonBys.get(currentStep));
    }

    @Override
    public void verifyTakeoverOpenedOrClosed(boolean checkForOpen) throws Exception {
        if (checkForOpen) {
            Thread.sleep(1000);
            assertTrue(takeovers.get(0).isModalOpen(AutomationData.WAIT_TIME_60S), "Takeover has not opened");
        } else {
            for (int i = 0; i < takeovers.size(); i++) {
                Logger.logComment(String.format("Try exiting takeover from step (%s)", i));
                takeovers.get(i)
                        .exitInAnyCase(confirmCancellationLeaveButtonBys.get(i),
                                exitButtonBys.get(i),
                                primaryButtonBys.get(i));
            }
        }
    }

    @Override
    public void verifyContactDetailsOnStep(int currentStep) throws Exception {
        verifyContactDetails(currentStep);
    }

    @Override
    public void verifyPercentageDetailsOnStep(int currentStep) throws Exception {
        verifyPercentageDetails(currentStep);
    }

    @Override
    public void verifyInitialView() throws Exception {
        verifyInitialState();
    }

    @Override
    public void initiate(String investmentOption, boolean hasAnExistingGIC) throws Exception {
        initiateData(investmentOption, hasAnExistingGIC);
    }

    @Override
    public void verifyFormComponents() throws Exception {
        verifyComponents();
    }

    @Override
    public void userEntersValidDataToForm() throws Exception {
        fillData();
        updateData();
    }

    @Override
    public void verifyDetailsBasedOnDataProvidedByUser() throws Exception {
        verifyDetails();
    }

    @Override
    public void verifyConfirmationDetails() throws Exception {
        verifyConfirmation();
    }

    @Override
    public void verifyRequiredFieldValidationOnInitialView() throws Exception {
        verifyRequiredFieldsOnInitialView();
    }

    @Override
    public void verifyRequiredFieldValidation() throws Exception {
        verifyRequiredFields();
    }

    @Override
    public void verifyJobRelatedFieldValidation() throws Exception {
        verifyJobRelatedRequiredFields();
    }

    @Override
    public void verifyFormatFieldValidation() throws Exception {
        verifyFormatValidations();
    }

    @Override
    public void verifyAmountFormatFieldValidation() throws Exception {
        verifyAmountFormatValidations();
    }

    @Override
    public void verifyImportantInformation() throws Exception {
        verifyImportantInformationAndTerms();
    }

    @Override
    public void verifyImportantInformationLinks() throws Exception {
        verifyImportantInformationAndTermLinks();
    }

    @Override
    public void verifyFormDataStillPersists() throws Exception {
        verifyFormDataPersistence();
    }

    @Override
    public void userConfirmsWhoWillUseTheAccount(boolean onlyOneUsingAccount) throws Exception {
        purchaseGICTransaction.setOnlyOneUsingAccount(onlyOneUsingAccount);
        if (onlyOneUsingAccount)
            common.scrollAndClickElement(
                    findElementByIndex(step0ConfirmsHeWillThisAccountAlone.getFormFieldInteractiveElementLocator(),
                            0));
        else
            common.scrollAndClickElement(
                    findElementByIndex(step0ConfirmsHeWillThisAccountAlone.getFormFieldInteractiveElementLocator(),
                            1));
    }

    @Override
    public void userEntersInvalidSin() throws Exception {
        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                "111111111",
                maxSinLength, true);

        if (purchaseGICTransaction.getPurchaseGICData().getHasCoOwner()) {
            clearAndSendKeysToTextBox(coOwnerSIN.getFormFieldLocator(),
                    "111111112",
                    maxSinLength, true);
        }
    }

    @Override
    public void verifyInvalidSin() throws Exception {
        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.sinFormatFieldError);
        scrollToElement(sin.getFieldErrorLabelLocator());

        if (purchaseGICTransaction.getPurchaseGICData().getHasCoOwner()) {
            verifyElementText(coOwnerSIN.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.coOwnerSinFormatFieldError);
            scrollToElement(coOwnerSIN.getFieldErrorLabelLocator());
        }
    }

    @Override
    public void verifyContentOnInitialStep() throws Exception {
        verifyInitialStepContent();
    }

    @Override
    public void verifyNavigationLinks() throws Exception {
        verifyLinkNavigation(step0ProductDetailsAndFeaturesLinkBy, LocaleWeb.PurchaseGIC.step0ProductDetailsAndFeaturesLink);
        verifyLinkNavigation(step0HelpChooseInvestmentLinkBy, LocaleWeb.PurchaseGIC.step0HelpChooseInvestmentLink);
        verifyLinkNavigation(step0LearningCentreLinkBy, LocaleWeb.PurchaseGIC.step0LearningCentreLink);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-7156
        // verifyLinkNavigation(step0BookAnAppointmentLinkBy, LocaleWeb.PurchaseGIC.step0BookAnAppointmentLink);
    }

    @Override
    public void verifyUpdateContactDetailsNavigation() throws Exception {
        Takeover takeover = this.takeovers.get(1);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), interestRatesLinkBy), LocaleWeb.PurchaseGIC.chooseYourInvestmentLink);

        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), updateContactInfoLinkBy));

        verifyConfirmCancellationComponents(1);
        clickOnTakeoverLeaveButton(1);

        waitForElementToLoadBy(manageProfileTitle, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyFormTooltips() throws Exception {
        Takeover takeover = this.takeovers.get(1);

        findElementBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.termToolTip, false);
        waitForElementToLoadBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconCloseBy)),
                "Terms tool tip must be closed."
        );

        findElementBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.interestFrequencyToolTip, false);
        waitForElementToLoadBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconCloseBy)),
                "Interest frequency tool tip must be closed."
        );

        findElementBy(new ByChained(takeover.getModalWindowLocator(), renewalInstructionsToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.renewalInstructionsToolTip, false);
        waitForElementToLoadBy(new ByChained(takeover.getModalWindowLocator(), renewalInstructionsToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(takeover.getModalWindowLocator(), renewalInstructionsToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(takeover.getModalWindowLocator(), renewalInstructionsToolTipIconCloseBy)),
                "Renewal instructions Tool tip must be closed."
        );
    }

    @Override
    public void verifyProblemWithYourAddressScreen() throws Exception {
        waitForElementToLoadBy(takeoverInvalidAddress.getModalWindowLocator(), AutomationData.WAIT_TIME_5S);

        takeoverInvalidAddress.getElementByInnerText(LocaleWeb.InvestInTFSA.invalidAddressHeader, false);
        takeoverInvalidAddress.getElementByInnerText(LocaleWeb.InvestInTFSA.invalidAddressContent1, false);
        takeoverInvalidAddress.getElementByInnerText(LocaleWeb.InvestInTFSA.invalidAddressContent2, false);
        takeoverInvalidAddress.getElementByInnerText(LocaleWeb.InvestInTFSA.invalidAddressContent3, false);
    }

    /**
     * Verify Initial Step Content
     *
     * @throws Exception
     */
    private void verifyInitialStepContent() throws Exception {
        String takeoverContent = this.takeovers.get(0).getContent();

        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content1);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content2);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content3);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content4);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content5);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content6);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0Content7);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccount);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccountYes);
        verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccountNo);

        if (purchaseGICTransaction.getOnlyOneUsingAccount()) {
            verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccountYesContent);
        } else {
            verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccountNoContentTitle);
            verifyContentContainsExpectedTextWithSpacesRemoved(takeoverContent, LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccountNoContentBody);
        }
    }

    /**
     * Verify Form Data Still Persists
     *
     * @throws Exception
     */
    private void verifyFormDataPersistence() throws Exception {
        Takeover takeover = takeovers.get(1);

        verifyTextBoxData(
                sin.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getSin(),
                false);

        verifyTextBoxData(
                dateOfBirth.getFormFieldLocator(),
                common.getFullDateFormat(common.getDate(purchaseGICTransaction.getPurchaseGICData().getDateOfBirth())),
                false);

        validateDropdownSelectedText(employmentStatus.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getEmploymentStatus());

        validateDropdownSelectedText(jobCategory.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getJobCategory());

        if (purchaseGICTransaction.getPurchaseGICData().getJobTitleRequired())
            validateDropdownSelectedText(jobTitle.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getJobTitle());
        else
            assertFalse(isElementExists(jobTitle.getFormFieldLocator()),
                    String.format("Job title must not exists for (%s) category.",
                            purchaseGICTransaction.getPurchaseGICData().getJobCategory()));

        if (purchaseGICTransaction.getPurchaseGICData().getJobRoleRequired())
            verifyTextBoxData(
                    jobRole.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getJobRole(),
                    false);
        else
            assertFalse(isElementExists(jobRole.getFormFieldLocator()),
                    String.format("Job role/description must not exists for (%s) category.",
                            purchaseGICTransaction.getPurchaseGICData().getJobCategory()));

        // Co-owner information
        if (purchaseGICTransaction.getPurchaseGICData().getHasCoOwner()) {
            assertTrue(checkCheckboxCheckedStatus(findElementByIndex(hasCoOwner.getFormFieldLocator(), 0)),
                    "Has co owner readio button must be selected as true.");

            if (!StringUtils.isEmpty(purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle())) {
                validateDropdownSelectedText(coOwnerTitle.getFormFieldLocator(),
                        purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle());
            } else {
                validateDropdownSelectedText(coOwnerTitle.getFormFieldLocator(),
                        LocaleWeb.PurchaseGIC.coOwnerTitleDefaultText);
            }

            verifyTextBoxData(
                    coOwnerSIN.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getCoOwnerSIN(),
                    false);

            verifyTextBoxData(
                    coOwnerFirstName.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getCoOwnerFirstName(),
                    false);

            verifyTextBoxData(
                    coOwnerLastName.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getCoOwnerLastName(),
                    false);
        } else {
            assertTrue(checkCheckboxCheckedStatus(findElementByIndex(hasCoOwner.getFormFieldLocator(), 1)),
                    "Has co owner readio button must be selected as false.");
        }

        //Choose your investment section
        validateDropdownSelectedText(investmentOption.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getInvestmentOptionName());

        if (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC) {
            verifyTextBoxData(
                    airMilesCollectorNumber.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getAirMilesCollectorNumber(),
                    false);
        } else {
            assertFalse(isElementExistsOnScreenBy(new ByChained(takeover.getModalWindowLocator(),
                            By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", LocaleWeb.PurchaseGIC.airMilesCollectorNumber)))),
                    "Air miles collector number must not appear.");
        }

        //TODO: Currency Input Issue with Extra Space after $
//        verifyCurrencyInputFormat(
//                amountToInvest.getFormFieldLocator(),
//                common.getCurrencyFormat(purchaseGICTransaction.getPurchaseGICData().getAmountToInvest()));

        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0) {
            validateDropdownSelectedText(term.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getTerm());

            // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
            //verifyElementText(maturityDate, common.getFullDateFormat(common.getDate(purchaseGICTransaction.getPurchaseGICData().getMaturityDate())));
        } else {
            assertFalse(isElementExists(term.getFormFieldLocator()),
                    "Term must not appear.");
        }

        validateDropdownSelectedText(interestFrequency.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getInterestFrequency());

        if (purchaseGICTransaction.getPurchaseGICData().getHasRenewalInstructions()) {
            validateDropdownSelectedText(renewalInstructions.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getRenewalInstructions());
        } else {
            assertFalse(isElementExists(renewalInstructions.getFormFieldLocator()),
                    "Renewal instructions must not appear.");
        }

        // Your GIC Contribution details section
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && purchaseGICTransaction.getPurchaseGICData().getCanContributeToExistingGIC()) {
            if (purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
                assertTrue(checkCheckboxCheckedStatus(findElementByIndex(openNewAccount.getFormFieldLocator(), 1)),
                        "Open new account checkbox must be checked");

            } else {
                assertTrue(checkCheckboxCheckedStatus(findElementByIndex(openNewAccount.getFormFieldLocator(), 0)),
                        "Contribute to an existing TFSA account checkbox must be checked");

                validateDropdownSelectedText(contributeToGIC.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getExistingGIC());
            }
        }

        validateDropdownSelectedText(accountToDebit.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getAccountToDebit());
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFieldsOnInitialView() throws Exception {
        takeovers.get(0).getElementByInnerText(LocaleWeb.PurchaseGIC.step0OnlyOneUsingThisAccountRequiredFieldError, false);
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        common.scrollAndClickElement(findElementByIndex(hasCoOwner.getFormFieldInteractiveElementLocator(), 0));
        takeovers.get(1).clickOnPrimaryButton();

        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.sinRequiredFieldError);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.dateOfBirthRequiredFieldError);

        verifyElementText(employmentStatus.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.employmentStatusRequiredFieldError);
        verifyElementText(jobCategory.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.jobCategoryRequiredFieldError);

        // Co-owner information
        verifyElementText(coOwnerFirstName.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.coOwnerFirstNameRequiredFieldError);
        verifyElementText(coOwnerLastName.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.coOwnerLastNameRequiredFieldError);
        verifyElementText(coOwnerSIN.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.coOwnerSinRequiredFieldError);

        //Choose your investment section
        verifyElementText(investmentOption.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.investmentOptionRequiredFieldError);
        verifyElementText(amountToInvest.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.amountToInvestRequiredFieldError);
        verifyElementText(term.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.termRequiredFieldError);
        verifyElementText(interestFrequency.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.interestFrequencyRequiredFieldError);
        verifyElementText(renewalInstructions.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.renewalInstructionsRequiredFieldError);

        // Your GIC Contribution details section
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && !purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
            verifyElementText(contributeToGIC.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.existingGICRequiredFieldError);
        }

        verifyElementText(accountToDebit.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.accountToDebitRequiredFieldError);
    }

    /**
     * Verify Job Related Required Fields
     *
     * @throws Exception
     */
    private void verifyJobRelatedRequiredFields() throws Exception {
        Takeover takeover = takeovers.get(1);

        selectDropdownByIndex(jobCategory.getFormFieldLocator(), 0, true);

        // Verify Job Title Required Field Error
        int randomNumber = getRandomNumber(0, AutomationData.jobCategoriesNeedsJobTitle.size() - 1);
        String jobCategoriesNeedsJobTitle = AutomationData.jobCategoriesNeedsJobTitle.keySet().toArray()[randomNumber].toString();

        Thread.sleep(2000);
        selectDropdownByVisibleText(jobCategory.getFormFieldLocator(),
                jobCategoriesNeedsJobTitle,
                true);

        takeover.clickOnPrimaryButton();
        verifyElementText(jobTitle.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.jobTitleRequiredFieldError);

        // Verify Job Description Required Field Error
        randomNumber = getRandomNumber(0, AutomationData.jobCategoriesNeedsJobDescription.size() - 1);
        String jobCategoriesNeedsJobDescription = AutomationData.jobCategoriesNeedsJobDescription.keySet().toArray()[randomNumber].toString();

        Thread.sleep(2000);
        selectDropdownByVisibleText(jobCategory.getFormFieldLocator(),
                jobCategoriesNeedsJobDescription,
                true);

        takeover.clickOnPrimaryButton();
        verifyElementText(jobRole.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.jobRoleRequiredFieldError);

        validateJobRoleField(jobRole, LocaleWeb.PurchaseGIC.jobRoleFormatFieldError);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        common.scrollAndClickElement(findElementByIndex(hasCoOwner.getFormFieldInteractiveElementLocator(), 0));

        //Verify Sin
        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                "123",
                maxSinLength, true);

        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.sinFormatFieldValidError);

        // Validate Date of Birth
        validateDateField(dateOfBirth,
                LocaleWeb.PurchaseGIC.dateOfBirthFormatFieldError);

        // Validate Less Than 18 Years Date
        Calendar lessThan18YearsDate = Calendar.getInstance();
        lessThan18YearsDate.add(lessThan18YearsDate.YEAR, 1);
        clearAndSendKeysToTextBox(dateOfBirth.getFormFieldLocator(),
                common.getDateString(lessThan18YearsDate.getTime()), maxDateLength);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(),
                LocaleWeb.PurchaseGIC.dateOfBirthFormatMinimum18Years);

        // Validate More Than 100 Years Date
        Calendar moreThan100YearsDate = Calendar.getInstance();
        moreThan100YearsDate.add(moreThan100YearsDate.YEAR, -101);
        clearAndSendKeysToTextBox(dateOfBirth.getFormFieldLocator(),
                common.getDateString(moreThan100YearsDate.getTime()), maxDateLength);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(),
                LocaleWeb.PurchaseGIC.dateOfBirthFormatMaximum100Years);

        // Verify Co Owner First Name
        for (String name : nameValidationData) {
            validateTextFields(name, coOwnerFirstName.getFormFieldLocator(),
                    coOwnerFirstName.getFieldErrorLabelLocator(), maxNameLength,
                    LocaleWeb.PurchaseGIC.coOwnerFirstNameRequiredFieldError,
                    LocaleWeb.PurchaseGIC.coOwnerFirstNameFormatFieldSpecialCharError,
                    LocaleWeb.PurchaseGIC.coOwnerFirstNameFormatFieldError,
                    patternName, true);
        }

        // Verify Co Owner Last Name
        for (String name : nameValidationData) {
            validateTextFields(name, coOwnerLastName.getFormFieldLocator(),
                    coOwnerLastName.getFieldErrorLabelLocator(), maxNameLength,
                    LocaleWeb.PurchaseGIC.coOwnerLastNameRequiredFieldError,
                    LocaleWeb.PurchaseGIC.coOwnerLastNameFormatFieldSpecialCharError,
                    LocaleWeb.PurchaseGIC.coOwnerLastNameFormatFieldError,
                    patternName, true);
        }

        // Verify Co Owner Sin
        clearAndSendKeysToTextBox(coOwnerSIN.getFormFieldLocator(),
                "123",
                maxSinLength, true);

        verifyElementText(coOwnerSIN.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.coOwnerSinFormatFieldValidError);

        // Verify Co Owner Duplicate Sin
        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                coOwnerSin,
                maxSinLength, true);

        clearAndSendKeysToTextBox(coOwnerSIN.getFormFieldLocator(),
                coOwnerSin,
                maxSinLength, true);

        verifyElementText(coOwnerSIN.getFieldErrorLabelLocator(), LocaleWeb.PurchaseGIC.coOwnerSinFormatFieldDuplicateError);
    }

    /**
     * Verify Amount Format Validations
     *
     * @throws Exception
     */
    private void verifyAmountFormatValidations() throws Exception {
        Takeover takeover = takeovers.get(1);

        // For existing GIC
        common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
        Thread.sleep(2000);
        selectDropdownByIndex(contributeToGIC.getFormFieldLocator(), 1, true);
        selectDropdownByIndex(accountToDebit.getFormFieldLocator(), 1, true);

        for (PurchaseGICTransaction.InvestmentOption option : investmentOptionList.keySet()) {
            selectDropdownByVisibleText(investmentOption.getFormFieldLocator(),
                    investmentOptionList.get(option), true);

            selectDropdownByIndex(term.getFormFieldLocator(), 1, true);

            selectDropdownByIndex(interestFrequency.getFormFieldLocator(), 1, true);

//            AmountValidator amountToInvestValidator = new AmountValidator.Builder(
//                    amountToInvest.getFormFieldLocator(),
//                    amountToInvest.getFieldErrorLabelLocator(),
//                    investmentOptionMinMaxValuesListForExistingGIC.get(option).get1st(),
//                    investmentOptionMinMaxValuesListForExistingGIC.get(option).get2nd(),
//                    maxAmountLength)
//                    //.withRequiredValidation(LocaleWeb.PurchaseGIC.amountToInvestRequiredFieldError)
//                    //.withMinimumAmountValidation(LocaleWeb.PurchaseGIC.amountToInvestFormatFieldError)
//                    //.withMaximumAmountValidation(LocaleWeb.PurchaseGIC.amountToInvestFormatFieldLessThanError)
//                    .withValidRangeValidation()
//                    .withNotAllowedCharsValidation()
//                    .withInvalidAmountValidation()
//                    .build();
//
//            amountToInvestValidator.validate();

            clearAndSendKeysToCurrencyInput(amountToInvest.getFormFieldLocator(),
                    new BigDecimal("1.00"),
                    true);

            takeover.clickOnPrimaryButton();

            verifyElementText(new ByChained(takeover.getModalWindowLocator(), notificationBannerBy),
                    String.format(LocaleWeb.PurchaseGIC.amountToInvestForExistingGICFormatFieldError,
                            investmentOptionList.get(option),
                            common.getCurrencyFormat(investmentOptionMinMaxValuesListForExistingGIC.get(option).get1st())));
        }

        // For new GIC
        common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
        Thread.sleep(2000);
        selectDropdownByIndex(accountToDebit.getFormFieldLocator(), 1, true);

        for (PurchaseGICTransaction.InvestmentOption option : investmentOptionList.keySet()) {
            selectDropdownByVisibleText(investmentOption.getFormFieldLocator(),
                    investmentOptionList.get(option), true);

            selectDropdownByIndex(term.getFormFieldLocator(), 1, true);

            selectDropdownByIndex(interestFrequency.getFormFieldLocator(), 1, true);

//            AmountValidator amountToInvestValidator = new AmountValidator.Builder(
//                    amountToInvest.getFormFieldLocator(),
//                    amountToInvest.getFieldErrorLabelLocator(),
//                    investmentOptionMinMaxValuesListForNonExistingGIC.get(option).get1st(),
//                    investmentOptionMinMaxValuesListForNonExistingGIC.get(option).get2nd(),
//                    maxAmountLength)
//                    //.withRequiredValidation(LocaleWeb.PurchaseGIC.amountToInvestRequiredFieldError)
//                    //.withMinimumAmountValidation(LocaleWeb.PurchaseGIC.amountToInvestFormatFieldError)
//                    //.withMaximumAmountValidation(LocaleWeb.PurchaseGIC.amountToInvestFormatFieldLessThanError)
//                    .withValidRangeValidation()
//                    .withNotAllowedCharsValidation()
//                    .withInvalidAmountValidation()
//                    .build();
//
//            amountToInvestValidator.validate();

            clearAndSendKeysToCurrencyInput(amountToInvest.getFormFieldLocator(),
                    new BigDecimal("1.00"),
                    true);

            takeover.clickOnPrimaryButton();

            verifyElementText(new ByChained(takeover.getModalWindowLocator(), notificationBannerBy),
                    String.format(LocaleWeb.PurchaseGIC.amountToInvestForNewRRSPFormatFieldError,
                            investmentOptionList.get(option),
                            common.getCurrencyFormat(investmentOptionMinMaxValuesListForNonExistingGIC.get(option).get1st())));
        }
    }

    /**
     * Verify Important Information And Terms
     *
     * @throws Exception
     */
    private void verifyImportantInformationAndTerms() throws Exception {
        By importantInformationReadMoreBy = new ByChained(takeovers.get(2).getModalWindowLocator(), step2ImportantInformationReadMoreBy);
        common.scrollAndClickElement(importantInformationReadMoreBy);

        waitForElementToLoadBy(importantInformationModalBy, AutomationData.WAIT_TIME_5S);
        Modal importantInformationModal = new Modal(importantInformationModalBy);

        for (String content :
                investmentOptionImportantInformation
                        .get(purchaseGICTransaction.getPurchaseGICData().getInvestmentOption())) {
            importantInformationModal.getElementByInnerText(content, false);
        }

        //Close modal
        common.scrollAndClickElement(importantInformationModalCloseButtonBy);

        Thread.sleep(AutomationData.WAIT_TIME_2_MS);
    }

    /**
     * Verify Important Information And Terms
     *
     * @throws Exception
     */
    private void verifyImportantInformationAndTermLinks() throws Exception {
        Takeover takeover = takeovers.get(2);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), step2PurchaseAgreementLinkBy),
                LocaleWeb.PurchaseGIC.ImportantInformation.purchaseAgreementLink);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), step2CDICLinkBy),
                LocaleWeb.PurchaseGIC.ImportantInformation.cdicInformationLink);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), step2PrivacyDisclosureLinkBy),
                investmentAgreementPrivacyDisclosureLinks.get(purchaseGICTransaction.getPurchaseGICData().getInvestmentOption()));

        Thread.sleep(AutomationData.WAIT_TIME_2_MS);
    }

    /**
     * Verify Initial State
     *
     * @throws Exception
     */
    private void verifyInitialState() throws Exception {
        validateDropdownSelectedText(employmentStatus.getFormFieldLocator(), LocaleWeb.PurchaseGIC.employmentStatusDefaultText);
        validateDropdownSelectedText(jobCategory.getFormFieldLocator(), LocaleWeb.PurchaseGIC.jobCategoryDefaultText);
        validateDropdownSelectedText(investmentOption.getFormFieldLocator(), LocaleWeb.PurchaseGIC.investmentOptionDefaultText);

        assertTrue(checkCheckboxCheckedStatus(
                findElementByIndex(hasCoOwner.getFormFieldLocator(), 1)),
                "Has co-owner must be selected as No.");

        validateDropdownSelectedText(investmentOption.getFormFieldLocator(), LocaleWeb.PurchaseGIC.investmentOptionDefaultText);
        validateDropdownSelectedText(term.getFormFieldLocator(), LocaleWeb.PurchaseGIC.termDefaultText);
        validateDropdownSelectedText(interestFrequency.getFormFieldLocator(), LocaleWeb.PurchaseGIC.interestFrequencyDefaultText);
        validateDropdownSelectedText(renewalInstructions.getFormFieldLocator(), LocaleWeb.PurchaseGIC.renewalInstructionsDefaultText);
    }

    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        Takeover takeover = takeovers.get(1);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.header, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.subHeader, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.somethingNotRight1, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.somethingNotRight2, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.somethingNotRight3, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.allFieldsRequired, false);

        verifyElementText(sin.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.sin);
        verifyElementExist(sin.getFormFieldLocator());

        verifyElementText(dateOfBirth.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.dateOfBirth);
        verifyElementExist(dateOfBirth.getFormFieldLocator());
        verifyElementText(dateOfBirth.getFieldInfoLocator(), LocaleWeb.PurchaseGIC.dateOfBirthInfo);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.employmentInfoHeader, false);

        verifyElementText(employmentStatus.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.employmentStatus);
        verifyElementExist(employmentStatus.getFormFieldLocator());

        verifyElementText(jobCategory.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.jobCategory);
        verifyElementExist(jobCategory.getFormFieldLocator());

        //Choose your investment section
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.chooseYourInvestmentHeader, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.chooseYourInvestmentContent1, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.chooseYourInvestmentContent2, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.chooseYourInvestmentContent3, false);

        verifyElementText(investmentOption.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.investmentOption);
        verifyElementExist(investmentOption.getFormFieldLocator());

        verifyElementText(amountToInvest.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.amountToInvest);
        verifyElementExist(amountToInvest.getFormFieldLocator());
        verifyElementText(amountToInvest.getFieldInfoLocator(), LocaleWeb.PurchaseGIC.amountToInvestInfo);

        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0) {
            verifyElementText(term.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.term);
            verifyElementExist(term.getFormFieldLocator());
        }

        verifyElementText(interestFrequency.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.interestFrequency);
        verifyElementExist(interestFrequency.getFormFieldLocator());

        if (purchaseGICTransaction.getPurchaseGICData().getHasRenewalInstructions()) {
            verifyElementText(renewalInstructions.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.renewalInstructions);
            verifyElementExist(renewalInstructions.getFormFieldLocator());
        }

        // Your GIC Contribution details section
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.gicContributionDetailsHeader, false);

        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && purchaseGICTransaction.getPurchaseGICData().getCanContributeToExistingGIC()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.gicOptionHeader, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.gicOptionExisting, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.gicOptionNew, false);

            findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0);
            findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1);

            if (!purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
                validateDropdownSelectedText(contributeToGIC.getFormFieldLocator(), LocaleWeb.PurchaseGIC.existingGICDefaultText);
                verifyElementText(contributeToGIC.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.existingGIC);
                verifyElementExist(contributeToGIC.getFormFieldLocator());
            }
        }

        verifyElementText(accountToDebit.getFieldLabelLocator(), LocaleWeb.PurchaseGIC.accountToDebit);
        verifyElementExist(accountToDebit.getFormFieldLocator());
        validateDropdownSelectedText(accountToDebit.getFormFieldLocator(), LocaleWeb.PurchaseGIC.accountToDebitDefaultText);
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        Takeover takeover = takeovers.get(3);
        //common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), step3HideShowSin));

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3Header, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3SIN, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3dateOfBirth, false);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
        // takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseGICTransaction.getPurchaseGICData().getDateOfBirth())), false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3employmentStatus, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getEmploymentStatus(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3JobCategory, false);
        for (String str: purchaseGICTransaction.getPurchaseGICData().getJobCategory().split("\\s+")) {
            if (!str.trim().equals(""))
                takeover.verifyContainedText(str, false);
        }

        if (purchaseGICTransaction.getPurchaseGICData().getJobTitleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3JobTitle, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getJobTitle(), false);
        }

        if (purchaseGICTransaction.getPurchaseGICData().getJobRoleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3JobRole, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getJobRole(), false);
        }

        // Co-owner information
        if (purchaseGICTransaction.getPurchaseGICData().getHasCoOwner()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3CoOwnerInformationHeader, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3CoOwnerSin, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3CoOwnerName, false);
            if (!StringUtils.isEmpty(purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle())) {
                takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle(), false);
            }
            takeover.getElementByInnerText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerFirstName(), false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerLastName(), false);
        } else {
            assertFalse(isElementExists(new ByChained(takeover.getModalWindowLocator(),
                            By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", LocaleWeb.PurchaseGIC.step3CoOwnerInformationHeader)))),
                    "Co owner information must not appear.");
        }

        // Choose your investment section
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3InvestmentDetailsHeader, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3InvestmentOption, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getInvestmentOptionName(), false);

        if (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3AirMilesCollectorNumber, false);
            takeover.getElementByInnerText(purchaseGICTransaction.getPurchaseGICData().getAirMilesCollectorNumber(), false);
        } else {
            assertFalse(isElementExists(new ByChained(takeover.getModalWindowLocator(),
                            By.xpath(String.format(".//*[text()='%s']", LocaleWeb.PurchaseGIC.step3AirMilesCollectorNumber)))),
                    "Air miles collector number must not appear.");
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3AmountToInvest, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(purchaseGICTransaction.getPurchaseGICData().getAmountToInvest()), false);

        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3Term, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getTerm(), false);

            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3MaturityDate, false);
            // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
            //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseGICTransaction.getPurchaseGICData().getMaturityDate())), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3InterestFrequency, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getInterestFrequency(), false);

        if (purchaseGICTransaction.getPurchaseGICData().getHasRenewalInstructions()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3RenewalInstructions, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getRenewalInstructions(), false);
        }

        // Your GIC Contribution details section
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && purchaseGICTransaction.getPurchaseGICData().getCanContributeToExistingGIC()
                && !purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3ContributingTo, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getExistingGIC(), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step3AccountToDebit, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getAccountToDebit(), false);
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        Takeover takeover = takeovers.get(2);
        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), step2HideShowSin));

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2Header, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2SIN, false);
        takeover.getElementByInnerText(purchaseGICTransaction.getPurchaseGICData().getSin(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2dateOfBirth, false);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
        //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseGICTransaction.getPurchaseGICData().getDateOfBirth())), false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2employmentStatus, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getEmploymentStatus(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2JobCategory, false);
        for (String str: purchaseGICTransaction.getPurchaseGICData().getJobCategory().split("\\s+")) {
            if (!str.trim().equals(""))
                takeover.verifyContainedText(str, false);
        }

        if (purchaseGICTransaction.getPurchaseGICData().getJobTitleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2JobTitle, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getJobTitle(), false);
        }

        if (purchaseGICTransaction.getPurchaseGICData().getJobRoleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2JobRole, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getJobRole(), false);
        }

        // Co-owner information
        if (purchaseGICTransaction.getPurchaseGICData().getHasCoOwner()) {
            common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), step2HideShowCoOwnerSin));

            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2CoOwnerInformationHeader, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2CoOwnerSin, false);
            takeover.getElementByInnerText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerSIN(), false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2CoOwnerName, false);
            if (!StringUtils.isEmpty(purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle())) {
                takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle(), false);
            }
            takeover.getElementByInnerText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerFirstName(), false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getCoOwnerLastName(), false);
        } else {
            assertFalse(isElementExists(new ByChained(takeover.getModalWindowLocator(),
                            By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", LocaleWeb.PurchaseGIC.step2CoOwnerInformationHeader)))),
                    "Co owner information must not appear.");
        }

        // Choose your investment section
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2InvestmentDetailsHeader, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2InvestmentOption, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getInvestmentOptionName(), false);

        if (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2AirMilesCollectorNumber, false);
            takeover.getElementByInnerText(purchaseGICTransaction.getPurchaseGICData().getAirMilesCollectorNumber(), false);
        } else {
            assertFalse(isElementExists(new ByChained(takeover.getModalWindowLocator(),
                            By.xpath(String.format(".//*[text()='%s']", LocaleWeb.PurchaseGIC.step2AirMilesCollectorNumber)))),
                    "Air miles collector number must not appear.");
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2AmountToInvest, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(purchaseGICTransaction.getPurchaseGICData().getAmountToInvest()), false);

        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2Term, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getTerm(), false);

            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2MaturityDate, false);
            // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
            //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseGICTransaction.getPurchaseGICData().getMaturityDate())), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2InterestFrequency, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getInterestFrequency(), false);

        if (purchaseGICTransaction.getPurchaseGICData().getHasRenewalInstructions()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2RenewalInstructions, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getRenewalInstructions(), false);
        }

        // Your GIC Contribution details section
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && purchaseGICTransaction.getPurchaseGICData().getCanContributeToExistingGIC()
                && !purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2ContributingTo, false);
            takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getExistingGIC(), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2AccountToDebit, false);
        takeover.verifyContainedText(purchaseGICTransaction.getPurchaseGICData().getAccountToDebit(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2ImportantInformationTitle, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2ImportantInformationDescription, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2ImportantInformationReadMore, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2TermsAndConditionsTitle, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2TermsAndConditionsHelp1, false);
        //TODO: uncomment after fix https://jira.bmogc.net/browse/BDBN-13778
//        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2TermsAndConditionsHelp2, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.step2TermsAndConditionsHelp3, false);
    }

    /**
     * Verify Contact Details
     *
     * @param currentStep
     * @throws Exception
     */
    private void verifyContactDetails(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        for (String label : getContactInformation()) {
            scrollToElement(takeover.getElementByInnerText(label, false));
        }
    }

    /**
     * Verify Percentage Details
     *
     * @param currentStep
     * @throws Exception
     */
    private void verifyPercentageDetails(int currentStep) throws Exception {
        // Do not assert for BMOTermDepositReceipt becasue of multiple combinations for interest rates
        if(purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOTermDepositReceipt)
            return;

        Takeover takeover = takeovers.get(currentStep);

        if (purchaseGICTransaction.getPurchaseGICData().getInterestRateDisappears()) {
            if (purchaseGICTransaction.getPurchaseGICData().getAmountToInvest().floatValue() >=
                    investmentOptionInterestRateShowUpMinMaxValuesList.get(purchaseGICTransaction.getPurchaseGICData().getInvestmentOption())
                            .get1st().floatValue()
                    && purchaseGICTransaction.getPurchaseGICData().getAmountToInvest().floatValue() <=
                    investmentOptionInterestRateShowUpMinMaxValuesList.get(purchaseGICTransaction.getPurchaseGICData().getInvestmentOption())
                            .get2nd().floatValue()) {

                takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.interestRateHeader, false);
                By interestRateContainerDivBy = takeover.getModalWindowLocator();

                switch (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption()) {
                    case BMOCashableRateRiserGIC:
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate1stYear, false);
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate2ndYear, false);
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate3rdYear, false);
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRateAnnualCompoundEquivalent, false);
                        break;
                    case BMORateRiserMAXGIC:
                        if (purchaseGICTransaction.getPurchaseGICData().getTermYear() == 3) {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRateAnnualCompoundEquivalent, false);
                        } else {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate4thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate5thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRateAnnualCompoundEquivalent, false);
                        }
                        break;
                    case BMORateRiserPLUSGIC:
                        if (purchaseGICTransaction.getPurchaseGICData().getTermYear() == 2) {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRateAnnualCompoundEquivalent, false);
                        } else if (purchaseGICTransaction.getPurchaseGICData().getTermYear() == 3) {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRateAnnualCompoundEquivalent, false);
                        } else {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate4thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRate5thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseGIC.interestRateAnnualCompoundEquivalent, false);
                        }
                        break;
                    default:
                        break;
                }
            } else {
                // Interest rate must not appear
                assertFalse(isElementExists(new ByChained(takeover.getModalWindowLocator(),
                                By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", LocaleWeb.PurchaseGIC.interestRateHeader)))),
                        String.format("Interest rate must not exist for %s amount", purchaseGICTransaction.getPurchaseGICData().getAmountToInvest()));
            }
        } else {
            takeover.getElementByInnerText(LocaleWeb.PurchaseGIC.interestRateHeader, false);
        }
    }

    /**
     * Fill Data To Form On Step 1
     *
     * @throws Exception
     */
    private void fillData() throws Exception {
        Takeover takeover = takeovers.get(1);

        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), hideShowSin));

        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getSin(),
                maxSinLength, true);

        selectDate(dateOfBirth.getFormFieldLocator(),
                dateOfBirth.getFormFieldInteractiveElementLocator(),
                purchaseGICTransaction.getPurchaseGICData().getDateOfBirth());

        // Employment info section
        selectDropdownByVisibleText(employmentStatus.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getEmploymentStatus(), true);

        Logger.logComment(String.format("The job category to select is (%s)", purchaseGICTransaction.getPurchaseGICData().getJobCategory()));
        selectDropdownByVisibleText(jobCategory.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getJobCategory(), true);

        if (purchaseGICTransaction.getPurchaseGICData().getJobTitleRequired()) {
            //Wait for cascade dropdown to appear
            Thread.sleep(2000);

            List<WebElement> jobTitleList = getDorpdownOptions(jobTitle.getFormFieldLocator());
            int randomIndex = getRandomNumber(1, jobTitleList.size() - 1);
            Logger.logComment(String.format("Job title list count is %s", jobTitleList.size()));
            purchaseGICTransaction.getPurchaseGICData().setJobTitle(jobTitleList.get(randomIndex).getText());

            Thread.sleep(4000);
            Logger.logComment(String.format("The job title to select is (%s)", purchaseGICTransaction.getPurchaseGICData().getJobTitle()));
            common.scrollAndClickElement(jobTitle.getFormFieldLocator());
            selectDropdownByIndex(jobTitle.getFormFieldLocator(), randomIndex, true);
        }

        // Co-owner information
        if (purchaseGICTransaction.getPurchaseGICData().getHasCoOwner()) {
            common.scrollAndClickElement(findElementByIndex(hasCoOwner.getFormFieldInteractiveElementLocator(), 0));
            common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), hideShowCoOwnerSin));

            if (!StringUtils.isEmpty(purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle())) {
                selectDropdownByVisibleText(coOwnerTitle.getFormFieldLocator(),
                        purchaseGICTransaction.getPurchaseGICData().getCoOwnerTitle(), true);
            }

            clearAndSendKeysToTextBox(coOwnerFirstName.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getCoOwnerFirstName(),
                    maxNameLength, true);
            clearAndSendKeysToTextBox(coOwnerLastName.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getCoOwnerLastName(),
                    maxNameLength, true);
            clearAndSendKeysToTextBox(coOwnerSIN.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getCoOwnerSIN(),
                    maxSinLength, true);
        } else {
            common.scrollAndClickElement(findElementByIndex(hasCoOwner.getFormFieldInteractiveElementLocator(), 1));
        }

        // Choose your investment section
        selectDropdownByVisibleText(investmentOption.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getInvestmentOptionName(), true);

        if (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC)
            clearAndSendKeysToCurrencyInput(airMilesCollectorNumber.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getAirMilesCollectorNumber(),
                    true);

        clearAndSendKeysToCurrencyInput(amountToInvest.getFormFieldLocator(),
                purchaseGICTransaction.getPurchaseGICData().getAmountToInvest(),
                true);
        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0)
            selectDropdownByIndex(term.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getTermIndex(), true);
        else
            assertFalse(isElementExistsOnScreenBy(term.getFormFieldLocator()), "Terms dropdown must show not up");

        selectDropdownByIndex(interestFrequency.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getInterestFrequencyIndex(), true);

        if (purchaseGICTransaction.getPurchaseGICData().getHasRenewalInstructions()) {
            selectDropdownByVisibleText(renewalInstructions.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getRenewalInstructions(), true);
        }

        // Your GIC Contribution details section
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && purchaseGICTransaction.getPurchaseGICData().getCanContributeToExistingGIC()) {
            if (purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
            } else {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
                selectDropdownByVisibleText(contributeToGIC.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getExistingGIC(), true);
            }
        }

        selectDropdownByVisibleText(accountToDebit.getFormFieldLocator(), purchaseGICTransaction.getPurchaseGICData().getAccountToDebit(), true);
    }

    /**
     * Initiate The Data Transfer Object
     *
     * @param investmentOpt
     * @param hasAnExistingGIC
     * @throws Exception
     */
    private void initiateData(String investmentOpt, boolean hasAnExistingGIC) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        Calendar calendar = Calendar.getInstance();
        calendar.add(calendar.YEAR, getRandomNumber(-19, -50));

        purchaseGICTransaction.setPurchaseGICData(new PurchaseGICData(investmentOpt, hasAnExistingGIC));

        if (getDorpdownOptions(accountToDebit.getFormFieldLocator()).size() < 2) {
            Logger.logWarning("Data Issue: Account to Debit dropdown must have an existing account to debit from.");
            throw new Exception("Data Issue: Account to Debit dropdown must have an existing account to debit from.");
        }

        // Because of edit flow need to set investment option to default
        selectDropdownByIndex(investmentOption.getFormFieldLocator(), 0, true);
        // Because of edit flow need to set contribution towards to default
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()) {
            common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
        }

        purchaseGICTransaction.getPurchaseGICData().setSin(AutomationData.getBillerAccountNumber());
        purchaseGICTransaction.getPurchaseGICData().setDateOfBirth(common.getLocalDate(calendar.getTime()));

        List<WebElement> employmentStatusList = getDorpdownOptions(employmentStatus.getFormFieldLocator());
        purchaseGICTransaction.getPurchaseGICData().setEmploymentStatus(
                employmentStatusList.get(getRandomNumber(1, employmentStatusList.size() - 1)).getText());

        //Set Category
        if (getRandomTrueOrFalse()) {
            int randomNumber = getRandomNumber(0, AutomationData.jobCategoriesNeedsJobTitle.size() - 1);
            purchaseGICTransaction.getPurchaseGICData().setJobCategory(
                    AutomationData.jobCategoriesNeedsJobTitle.keySet().toArray()[randomNumber].toString());
        } else {
            List<WebElement> jobCategoryList = getDorpdownOptions(jobCategory.getFormFieldLocator());
            WebElement selectedOption = jobCategoryList.get(getRandomNumber(1, jobCategoryList.size() - 1));
            purchaseGICTransaction.getPurchaseGICData().setJobCategory(selectedOption.getText());
        }

        //Set Title
        purchaseGICTransaction.getPurchaseGICData().setJobTitleRequired(
                AutomationData.jobCategoriesNeedsJobTitle.containsKey(purchaseGICTransaction.getPurchaseGICData().getJobCategory()));
        //purchaseGICTransaction.getPurchaseGICData().setJobRoleRequired(AutomationData.jobCategoriesNeedsJobDescription.containsKey(purchaseGICTransaction.getPurchaseGICData().getJobCategory()));

        // Adding a co-owner
        if (getRandomTrueOrFalse()) {
            purchaseGICTransaction.getPurchaseGICData().setHasCoOwner(true);

            if (getRandomTrueOrFalse()) {
                if (getRandomTrueOrFalse())
                    purchaseGICTransaction.getPurchaseGICData().setCoOwnerTitle(LocaleWeb.PurchaseGIC.CoOwnerTitles.Mr);
                else
                    purchaseGICTransaction.getPurchaseGICData().setCoOwnerTitle(LocaleWeb.PurchaseGIC.CoOwnerTitles.Mrs);
            }

            purchaseGICTransaction.getPurchaseGICData().setCoOwnerFirstName(String.format("Co Owner FName %s", getRandomNumber(1, 99999)));
            purchaseGICTransaction.getPurchaseGICData().setCoOwnerLastName(String.format("Co Owner LName %s", getRandomNumber(1, 99999)));
            purchaseGICTransaction.getPurchaseGICData().setCoOwnerSIN(coOwnerSin);
        } else {
            purchaseGICTransaction.getPurchaseGICData().setHasCoOwner(false);
        }

        // Choose your investment Section
        // Selecting the range which covers all of the investment options which is based on
        // https://jira.bmogc.net/browse/BDBN-8469?focusedCommentId=2484421&page=com.atlassian.jira.plugin.system.issuetabpanels%3Acomment-tabpanel#comment-2484421
        purchaseGICTransaction.getPurchaseGICData().setAmountToInvest(
                new BigDecimal(String.format("%s.%s", getRandomNumber(111111, 400000), getRandomNumber(11, 99))));

        if (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOAirMilesGIC)
            purchaseGICTransaction.getPurchaseGICData().setAirMilesCollectorNumber(airMilesNo);

        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0)
            purchaseGICTransaction.getPurchaseGICData().setTermIndex(
                    getRandomNumber(1, purchaseGICTransaction.getPurchaseGICData().getTermCount()));

        if (purchaseGICTransaction.getPurchaseGICData().getInvestmentOption() == PurchaseGICTransaction.InvestmentOption.BMOUSDollarTermDepositReceipt)
            purchaseGICTransaction.getPurchaseGICData().setInterestFrequencyIndex(1);
        else
            purchaseGICTransaction.getPurchaseGICData().setInterestFrequencyIndex(
                    getRandomNumber(1, purchaseGICTransaction.getPurchaseGICData().getInterestFrequencyCount()));

        if (purchaseGICTransaction.getPurchaseGICData().getHasRenewalInstructions()) {
            if (getRandomTrueOrFalse()) {
                purchaseGICTransaction.getPurchaseGICData().setRenewalInstructions(LocaleWeb.PurchaseGIC.RenewalInstructions.autoRolloverToSame);
            } else {
                purchaseGICTransaction.getPurchaseGICData().setRenewalInstructions(LocaleWeb.PurchaseGIC.RenewalInstructions.payToMyAccount);
            }
        }

        //Your GIC Contribution details Section
        if (purchaseGICTransaction.getPurchaseGICData().getHasAnExistingGIC()
                && purchaseGICTransaction.getPurchaseGICData().getCanContributeToExistingGIC()) {
            purchaseGICTransaction.getPurchaseGICData().setOpenNewAccount(getRandomTrueOrFalse());

            // Because of edit flow need to click on the checkbox first
            if (purchaseGICTransaction.getPurchaseGICData().getOpenNewAccount()) {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
            } else {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
                if (getDorpdownOptions(contributeToGIC.getFormFieldLocator()).size() < 2) {
                    Logger.logWarning("Data Issue: Contribute to GIC dropdown must have an existing GIC account to contribute to.");
                    throw new Exception("Data Issue: Contribute to GIC dropdown must have an existing GIC account to contribute to.");
                }

                List<WebElement> contributeToGICAccountList = getDorpdownOptions(contributeToGIC.getFormFieldLocator());
                purchaseGICTransaction.getPurchaseGICData().setExistingGIC(contributeToGICAccountList.get(getRandomNumber(1, contributeToGICAccountList.size() - 1)).getText());
            }
        } else {
            purchaseGICTransaction.getPurchaseGICData().setOpenNewAccount(true);
        }

        List<WebElement> accountToDebitList = getDorpdownOptions(accountToDebit.getFormFieldLocator());
        purchaseGICTransaction.getPurchaseGICData().setAccountToDebit(accountToDebitList.get(getRandomNumber(1, accountToDebitList.size() - 1)).getText());
    }

    /**
     * Update Data
     *
     * @throws Exception
     */
    private void updateData() throws Exception {
        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0)
            purchaseGICTransaction.getPurchaseGICData().setTermYear(Integer.parseInt(getDropdownSelectedOptionText(term.getFormFieldLocator())
                    .replaceAll("[^0-9.]", "")));

        if (purchaseGICTransaction.getPurchaseGICData().getJobTitleRequired() &&
                AutomationData.jobCategoriesNeedsJobTitle.get(purchaseGICTransaction.getPurchaseGICData().getJobCategory()).equals(purchaseGICTransaction.getPurchaseGICData().getJobTitle()))
            purchaseGICTransaction.getPurchaseGICData().setJobRoleRequired(true);
        else if (AutomationData.jobCategoriesNeedsJobDescription.containsKey(purchaseGICTransaction.getPurchaseGICData().getJobCategory()))
            purchaseGICTransaction.getPurchaseGICData().setJobRoleRequired(true);
        else
            purchaseGICTransaction.getPurchaseGICData().setJobRoleRequired(false);

        if (purchaseGICTransaction.getPurchaseGICData().getJobRoleRequired()) {
            //Wait for cascade text box to appear
            Thread.sleep(4000);

            purchaseGICTransaction.getPurchaseGICData().setJobRole(
                    AutomationData
                            .getFakeData()
                            .lorem()
                            .fixedString(getRandomNumber(1, 20)).replaceAll("[^A-Za-z]", ""));

            Logger.logComment(String.format("The job role/description to set as (%s)", purchaseGICTransaction.getPurchaseGICData().getJobRole()));
            clearAndSendKeysToTextBox(jobRole.getFormFieldLocator(),
                    purchaseGICTransaction.getPurchaseGICData().getJobRole(),
                    maxJobRoleLength, true);
        }

        if (purchaseGICTransaction.getPurchaseGICData().getTermCount() > 0) {
            purchaseGICTransaction.getPurchaseGICData().setTerm(getDropdownSelectedOptionText(term.getFormFieldLocator(), true));

            waitForElementToLoadBy(maturityDate, AutomationData.WAIT_TIME_3S);
            purchaseGICTransaction.getPurchaseGICData().setMaturityDate(common.getDateFromFullDateString(getElementText(maturityDate)));
        }

        purchaseGICTransaction.getPurchaseGICData().setInterestFrequency(getDropdownSelectedOptionText(interestFrequency.getFormFieldLocator(), true));
    }

    /**
     * Select Date
     * @param inputBy
     * @param iconBy
     * @param date
     * @throws Exception
     */
    private void selectDate(By inputBy, By iconBy, LocalDate date) throws Exception {
        scrollToElement(inputBy);
        findElementBy(iconBy).click();

        DatePicker dp = new DatePicker(GlobalsWeb.datePickerLongTerm, GlobalsWeb.leftArrowLongTerm,
                GlobalsWeb.rightArrowLongTerm, GlobalsWeb.selectableLongTermDate,
                GlobalsWeb.selectableLongTermAttribute, GlobalsWeb.datePickerCloseBtn,
                AutomationData.WAIT_TIME_1S);

        dp.longTermSelectDate(date);
    }

    /**
     * Validate Dropdown Selected Text
     *
     * @param by
     * @param value
     * @throws Exception
     */
    private void validateDropdownSelectedText(By by, String value) throws Exception {
        assertTrue(getDropdownSelectedOptionText(by).contains(value),
                String.format("Selected value of dropdown by '%s' does not contain expected Text '%s'",
                        getDropdownSelectedOptionText(by), value));
    }

    /**
     * Validate Date Field
     *
     * @param inputDate
     * @param formatErrorMessage
     * @throws Exception
     */
    private void validateDateField(
            InputLocatorProvider inputDate,
            String formatErrorMessage
    ) throws Exception {
        WebElement calenderBox = findElementBy(inputDate.getFormFieldLocator());

        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("ABCDEFGH", "!@#$%^&*"));

        //Verify All possible invalid values
        for (String inputVal : invalidValues) {
            clearAndSendKeysToTextBox(calenderBox, inputVal, 20, true);
            verifyElementText(inputDate.getFieldErrorLabelLocator(), formatErrorMessage);
        }
    }

    /**
     * Validate Job Role Field
     *
     * @param inputDate
     * @param formatErrorMessage
     * @throws Exception
     */
    private void validateJobRoleField(
            InputLocatorProvider inputDate,
            String formatErrorMessage
    ) throws Exception {
        WebElement roleBox = findElementBy(inputDate.getFormFieldLocator());

        ArrayList<String> invalidValues = new ArrayList<>(Arrays.asList("!@#$%^&*", "123456789", "ÆæÄäŒœÖöŸÿ"));

        //Verify All possible invalid values
        for (String inputVal : invalidValues) {
            clearAndSendKeysToTextBox(roleBox, inputVal, maxJobRoleLength, true);
            verifyElementText(inputDate.getFieldErrorLabelLocator(), formatErrorMessage);
        }
    }

    /**
     * Validate Text Fields
     *
     * @param text
     * @param textboxBy
     * @param errorLabelBy
     * @param maxLength
     * @param errorMessage
     * @param specialCharErrorMessage
     * @param formatErrorMessage
     * @param pattern
     * @param showRequiredError
     * @throws Exception
     */
    private void validateTextFields(String text, By textboxBy,
                                    By errorLabelBy, int maxLength,
                                    String errorMessage, String specialCharErrorMessage, String formatErrorMessage,
                                    Pattern pattern, boolean showRequiredError) throws Exception {
        clearAndSendKeysToTextBox(textboxBy, text, maxLength);
        String textBoxValue = replaceNBSP(getDataFromTextBox(textboxBy));

        Logger.logStep(String.format("Validate Text Field by %s and the textbox value is '%s'.", textboxBy.toString(), textBoxValue));
        if (StringUtils.isEmpty(textBoxValue)) {
            if (showRequiredError)
                verifyElementText(errorLabelBy, errorMessage);
        } else if (Arrays.stream(listNotAllowedFrenchCharacters).anyMatch(textBoxValue::contains))
            verifyElementText(errorLabelBy, specialCharErrorMessage);
        else if (!isPatternMatches(textBoxValue, pattern, true))
            verifyElementText(errorLabelBy, formatErrorMessage);
        else if (textBoxValue.length() > maxLength)
            Assert.assertTrue(false,
                    String.format("Provided text length '%s' is more then expected '%s'.", textBoxValue.length(), maxLength));
    }

    /**
     * Get Contact Information
     *
     * @return
     * @throws Exception
     */
    private List<String> getContactInformation() throws Exception {
        List<String> list = new ArrayList<>();

        HashMap gic = BOS_InitPurchaseGIC.getResponseBody();

        HashMap contactInfo = (HashMap) gic.get(BOS_Base.Key.contactInfo);

        Logger.logComment(contactInfo.toString());

        list.add(LocaleWeb.PurchaseGIC.address);
        if (!gic.get(BOS_Base.Key.firstName).equals(""))
            list.add(gic.get(BOS_Base.Key.firstName).toString());
        if (!gic.get(BOS_Base.Key.lastName).equals(""))
            list.add(gic.get(BOS_Base.Key.lastName).toString());

        if (!contactInfo.get(BOS_Base.Key.unitNumber).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.unitNumber).toString());
        if (!contactInfo.get(BOS_Base.Key.unitDesignator).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.unitDesignator).toString());
        if (!contactInfo.get(BOS_Base.Key.streetNumber).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.streetNumber).toString());
        if (!contactInfo.get(BOS_Base.Key.streetName).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.streetName).toString());
        if (!contactInfo.get(BOS_Base.Key.city).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.city).toString());
        if (!contactInfo.get(BOS_Base.Key.province).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.province).toString());
        if (!contactInfo.get(BOS_Base.Key.postalCode).equals(""))
            list.add(contactInfo.get(BOS_Base.Key.postalCode).toString());

        if (!contactInfo.get(BOS_Base.Key.emailAddress).equals("")) {
            list.add(LocaleWeb.PurchaseGIC.email);
            list.add(contactInfo.get(BOS_Base.Key.emailAddress).toString());
        }

        //TODO: Check after phone format issue is confirmed
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.businessTelephoneNumber),
//                LocaleWeb.PurchaseGIC.businessPhone));
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.faxTelephoneNumber),
//                LocaleWeb.PurchaseGIC.fax));
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.homeTelephoneNumber),
//                LocaleWeb.PurchaseGIC.homePhone));
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.mobileTelephoneNumber),
//                LocaleWeb.PurchaseGIC.mobilePhone));

        return list;
    }

    /**
     * Get Phone Number Split Values
     * split a string into segments of 3 characters
     *
     * @param map
     * @param labelTranslation
     * @return
     * @throws Exception
     */
    private List<String> getPhoneNumberSplitValues(HashMap map, String labelTranslation) throws Exception {
        List<String> numberList = new ArrayList<>();
        if (!map.get(BOS_Base.Key.fullPhoneNumber).equals("")) {
            String localNumber = map.get(BOS_Base.Key.localNumber).toString();

            numberList.add(labelTranslation);
            if (!map.get(BOS_Base.Key.countryCode).equals(""))
                numberList.add(map.get(BOS_Base.Key.countryCode).toString());
            if (!map.get(BOS_Base.Key.areaCode).equals(""))
                numberList.add(map.get(BOS_Base.Key.areaCode).toString());
            if (!map.get(BOS_Base.Key.extension).equals(""))
                numberList.add(map.get(BOS_Base.Key.extension).toString());
            if (!map.get(BOS_Base.Key.localNumber).equals("")) {
                numberList.addAll(Splitter.fixedLength(3).splitToList(localNumber));
            }
        }

        return numberList;
    }
}