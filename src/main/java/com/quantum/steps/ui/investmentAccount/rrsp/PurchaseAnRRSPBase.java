package com.quantum.steps.ui.investmentAccount.rrsp;

import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableMap;
import com.quantum.interfaces.PurchaseAnRRSPInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.api.bos.BOS_Base;
import com.quantum.steps.api.bos.purchaseSecureForms.BOS_InitPurchaseRRSP;
import com.quantum.steps.transactions.PurchaseAnRRSPTransaction;
import com.quantum.steps.transactions.PurchaseAnRRSPTransaction.PurchaseAnRRSPData;
import com.quantum.steps.ui.globals.freddy.*;
import oracle.ucp.util.Pair;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public abstract class PurchaseAnRRSPBase extends PageObject_Base implements PurchaseAnRRSPInterface {
    private static int maxDateLength = 20;
    private static int maxAmountLength = 20;
    private static int maxSinLength = 9;
    private static int maxJobRoleLength = 27;

    private static Pattern patternJobRole = Pattern.compile("^[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyzéèêëàâîïôùûüçìòáíóúÉÈÊËÀÂÎÏÔÙÛÜÇÌÒÁÍÓÚ]+$");

    /**
     * Investment option list having Key and corresponding translation value
     */
    private static Map<PurchaseAnRRSPTransaction.InvestmentOption, String> investmentOptionList =
            ImmutableMap.<PurchaseAnRRSPTransaction.InvestmentOption, String>builder()
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            LocaleWeb.InvestmentOptions.BMOCashableRateRiserGIC)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            LocaleWeb.InvestmentOptions.BMOGuaranteedInvestmentCertificateGIC)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            LocaleWeb.InvestmentOptions.BMORateOptimizerMaxGIC)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            LocaleWeb.InvestmentOptions.BMORateOptimizerPlusGIC)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            LocaleWeb.InvestmentOptions.BMORateRiserMAXGIC)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            LocaleWeb.InvestmentOptions.BMORateRiserPLUSGIC)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORRSPPremiumRateSavingsAccount,
                            LocaleWeb.InvestmentOptions.BMORRSPPremiumRateSavingsAccount)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOTermDepositReceipt,
                            LocaleWeb.InvestmentOptions.BMOTermDepositReceipt)
                    .build();

    /**
     * Investment option min and max amount to invest value pair if contributing towards an existing RRSP
     */
    private static Map<PurchaseAnRRSPTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>> investmentOptionMinMaxValuesListForExistingRRSP =
            ImmutableMap.<PurchaseAnRRSPTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>>builder()
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            new Pair<>(new BigDecimal("500.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            new Pair<>(new BigDecimal("500.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            new Pair<>(new BigDecimal("500.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            new Pair<>(new BigDecimal("500.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORRSPPremiumRateSavingsAccount,
                            new Pair<>(new BigDecimal("25.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOTermDepositReceipt,
                            new Pair<>(new BigDecimal("500.00"), new BigDecimal("9999999999.99")))
                    .build();

    /**
     * Investment option min and max amount to invest value pair if contributing towards new RRSP
     */
    private static Map<PurchaseAnRRSPTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>> investmentOptionMinMaxValuesListForNonExistingRRSP =
            ImmutableMap.<PurchaseAnRRSPTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>>builder()
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORRSPPremiumRateSavingsAccount,
                            new Pair<>(new BigDecimal("50.00"), new BigDecimal("9999999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOTermDepositReceipt,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999999.99")))
                    .build();

    /**
     * Investment option interest rate shows up based on min and max amount to invest
     */
    private static Map<PurchaseAnRRSPTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>> investmentOptionInterestRateShowUpMinMaxValuesList =
            ImmutableMap.<PurchaseAnRRSPTransaction.InvestmentOption, Pair<BigDecimal, BigDecimal>>builder()
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORRSPPremiumRateSavingsAccount,
                            new Pair<>(new BigDecimal("1000.00"), new BigDecimal("9999999.99")))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOTermDepositReceipt,
                            new Pair<>(new BigDecimal("0.00"), new BigDecimal("999999.99")))
                    .build();

    /**
     * Investment option list having Key and corresponding important information content
     */
    private static Map<PurchaseAnRRSPTransaction.InvestmentOption, List<String>> investmentOptionImportantInformation =
            ImmutableMap.<PurchaseAnRRSPTransaction.InvestmentOption, List<String>>builder()
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_Content11
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_Content11
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_Content11
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_Content11
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_Content11
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_Content11
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORRSPPremiumRateSavingsAccount,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_Content9
                            ))
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOTermDepositReceipt,
                            List.of(
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content1,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content2,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content3,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content4,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content5,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content6,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content7,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content8,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content9,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content10,
                                    LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_Content11
                            ))
                    .build();

    /**
     * Investment option list having Key and corresponding translation value
     */
    private static Map<PurchaseAnRRSPTransaction.InvestmentOption, String> investmentAgreementPrivacyDisclosureLinks =
            ImmutableMap.<PurchaseAnRRSPTransaction.InvestmentOption, String>builder()
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOCashableRateRiserGIC,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoCashableRateRiserGIC_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOGuaranteedInvestmentCertificateGIC,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoGuaranteedInvestmentCertificateGIC_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerMaxGIC,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerMaxGIC_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateOptimizerPlusGIC,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateOptimizerPlusGIC_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserMAXGIC,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserMAXGIC_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORateRiserPLUSGIC,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRateRiserPLUSGIC_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMORRSPPremiumRateSavingsAccount,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoRRSPPremiumRateSavingsAccount_PrivacyDisclosureLink)
                    .put(PurchaseAnRRSPTransaction.InvestmentOption.BMOTermDepositReceipt,
                            LocaleWeb.PurchaseAnRRSP.ImportantInformation.bmoTermDepositReceipt_PrivacyDisclosureLink)
                    .build();

    // Global Locators Start

    private Takeover takeoverInvalidAddress = new Takeover(By.xpath("//app-inline-takeover-error//div[contains(@class,'inline-takeover')]"), 3);

    private List<Takeover> takeovers = List.of(
            new Takeover(By.xpath("//app-rrsp-purchase-step0//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-rrsp-purchase-step1//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-rrsp-purchase-step2//div[contains(@class,'inline-takeover')]"), 3),
            new Takeover(By.xpath("//app-rrsp-purchase-step3//div[contains(@class,'inline-takeover')]"), 3));

    private static List<By> titleBys = List.of(
            By.id("rrsp-purchaase-step-0-takeover-takeover-title"),
            By.id("rrsp-purchaase-step-1-takeover-title"),
            By.id("rrsp-purchase-step2-takeover-title"),
            By.id("rrsp-purchase-step-3-takeover-takeover-title"));

    private static List<By> exitButtonBys = List.of(
            By.xpath(".//*[@id='rrsp-purchaase-step-0-takeover-takeover-bottom-link']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='rrsp-purchaase-step-1-takeover-bottom-link']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='rrsp-purchase-step2-takeover-bottom-link']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='rrsp-purchase-step3-takeover-bottom-link']//span[contains(@class, 'content-span')]"));

    private static List<By> primaryButtonBys = List.of(
            By.xpath(".//*[@id='rrsp-purchaase-step-0-takeover-takeover-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='rrsp-purchaase-step-1-takeover-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='rrsp-purchase-step2-takeover-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath(".//*[@id='rrsp-purchase-step-3-takeover-takeover-primary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> confirmCancellationHeaderBys = List.of(
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-message')]//h2"));

    private static List<By> confirmCancellationInstructionsBys = List.of(
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"),
            By.xpath("//*[@id='overlay-container']//*[contains(@class, 'dismiss-body')]"));

    private static List<By> confirmCancellationLeaveButtonBys = List.of(
            By.xpath("//*[@id='rrsp-purchaase-step-0-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='overlay-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='rrsp-purchase-step2-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='rrsp-purchase-step3-takeover-banner-primary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> confirmCancellationStayButtonBys = List.of(
            By.xpath("//*[@id='rrsp-purchaase-step-0-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='overlay-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='rrsp-purchase-step2-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"),
            By.xpath("//*[@id='rrsp-purchase-step3-takeover-banner-secondary-button']//span[contains(@class, 'content-span')]"));

    private static List<By> stepperProgressBarTextBys = List.of(
            By.id("rrsp-purchaase-step-0-takeover-stepper-step-label"),
            By.id("rrsp-purchaase-step-1-takeover-stepper-step-label"),
            By.id("rrsp-purchase-step2-takeover-stepper-step-label"),
            By.id("rrsp-purchase-step-3-takeover-takeover-stepper-step-label"));

    private static List<By> stepperTitleBys = List.of(
            By.id("rrsp-purchaase-step-0-takeover-stepper-step-name"),
            By.id("rrsp-purchaase-step-1-takeover-stepper-step-name"),
            By.id("rrsp-purchase-step2-takeover-stepper-step-name"),
            By.id("rrsp-purchase-step-3-takeover-takeover-stepper-step-name"));

    private static By interestRateContainerBy = By.xpath(String.format(".//*[text()[contains(., '%s')]]//parent::div[contains(@class, 'fdc-row')]",
            LocaleWeb.PurchaseAnRRSP.interestRateHeader));

    private static By importantInformationModalBy = By.xpath("//app-rrsp-purchase-step2//*[@id='rrsp-purchase-step-2-modal']//div[contains(@class, 'modal-body')]");
    private static By importantInformationModalCloseButtonBy = By.xpath("//app-rrsp-purchase-step2//*[@id='rrsp-purchase-step-2-modal-cta']//span[contains(@class, 'content-span')]");

    private static By notificationBannerBy = By.xpath(".//fdc-notification-banner//div[contains(@class,'alert-notification') and contains(@class,'alert-danger')]");
    private static By step2EditButtonBy = By.xpath(".//*[@id='rrsp-purchase-step2-takeover-secondary-button']//span[contains(@class, 'content-span')]");
    private static By step2ImportantInformationReadMoreBy = By.xpath("//*[@id='stopPayment-info-bar']//a");

    private static By step2PurchaseAgreementLinkBy = By.xpath("//fdc-link[@id='rrsp-purchase-step-2-bmo-purchase-agreements-link']//a");
    private static By step2CDICLinkBy = By.xpath("//fdc-link[@id='rrsp-purchase-step-2-CDIC-link']//a");
    private static By step2PrivacyDisclosureLinkBy = By.xpath("//fdc-link[@id='rrsp-purchase-step-2-privacy-disclosure-link']//a");

    private static By step3HeaderBy = By.id("rrsp-purchase-step-3-title");
    private static By step3SubHeaderBy = By.id("rrsp-purchase-step-3-description");
    private static By step3PrintButtonBy = By.id("rrsp-purchase-step-3-print-button");
    private static By step3ReferenceNumberLabelBy = By.id("rrsp-purchase-step-3-reference");

    // Global Locators End

    // Step 0 Locators

    private static By step0ProductDetailsAndFeaturesLinkBy = By.xpath("//fdc-link[@id='rrsp-purchaase-step-0-gic-products-link']//a");
    private static By step0HelpChooseInvestmentLinkBy = By.xpath("//fdc-link[@id='rrsp-purchaase-step-0-help-choose-investment-link']//a");
    private static By step0LearningCentreLinkBy = By.xpath("//fdc-link[@id='rrsp-purchaase-step-0-learning-centre-link']//a");
    private static By step0BookAnAppointmentLinkBy = By.xpath("//fdc-link[@id='rrsp-purchaase-step-0-book-appointment-link']//a");

    private InputLocatorProvider step0ConfirmsHeWillThisAccountAlone =
            new InputLocatorProvider("rrsp-purchaase-step-0-personal-transaction-button",
                    InputLocatorProvider.ControlType.RadioGroup,
                    this.takeovers.get(0).getModalWindowLocator());

    // Step 0 Locators

    // Step 1 Locators

    private static By hideShowSin = By.xpath(".//fdc-input[@id='rrsp-purchaase-step-1-sin']//span[contains(@class, 'icon-button')]");
    private static By updateContactInfoLinkBy = By.xpath("(.//a[contains(@class, 'link')])[1]");
    private static By interestRatesLinkBy = By.xpath("(.//a[contains(@class, 'link')])[2]");

    private static By termToolTipIconOpenBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'information')])[1]");
    private static By termToolTipIconCloseBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'close')])[1]");
    private static By interestFrequencyToolTipIconOpenBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'information')])[2]");
    private static By interestFrequencyToolTipIconCloseBy = By.xpath("(.//fdc-popover//span[contains(@class, 'icon') and contains(@class, 'close')])[2]");

    private InputLocatorProvider sin = new InputLocatorProvider("rrsp-purchaase-step-1-sin",
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider dateOfBirth = new InputLocatorProvider("rrsp-purchaase-step-1-dob",
            InputLocatorProvider.ControlType.DatePicker,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider employmentStatus = new InputLocatorProvider("rrsp-purchaase-step-1-employment-status",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobCategory = new InputLocatorProvider("rrsp-purchaase-step-1-employment-category",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobTitle = new InputLocatorProvider("rrsp-purchaase-step-1-employment-title",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider jobRole = new InputLocatorProvider("rrsp-purchaase-step-1-employment-description",
            this.takeovers.get(1).getModalWindowLocator());

    private InputLocatorProvider investmentOption = new InputLocatorProvider("rrsp-purchaase-step-1-investment-info",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider amountToInvest = new InputLocatorProvider("rrsp-purchaase-step-1-investment-amount",
            InputLocatorProvider.ControlType.CurrencyInput,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider term = new InputLocatorProvider("rrsp-purchaase-step-1-investment-term",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider interestFrequency = new InputLocatorProvider("rrsp-purchaase-step-1-investment-frequency",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());

    private InputLocatorProvider openNewAccount = new InputLocatorProvider("rrsp-purchaase-step-1-existing",
            InputLocatorProvider.ControlType.RadioGroup,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider contributeToRRSP = new InputLocatorProvider("rrsp-purchaase-step-1-contribute-to",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());
    private InputLocatorProvider accountToDebit = new InputLocatorProvider("rrsp-purchaase-step-1-account-to-debit",
            InputLocatorProvider.ControlType.Dropdown,
            this.takeovers.get(1).getModalWindowLocator());

    private By maturityDate = new ByChained(this.takeovers.get(1).getModalWindowLocator(),
            By.xpath(String.format(".//*[text()[contains(., \"%s\")]]//following-sibling::div",
                    LocaleWeb.PurchaseAnRRSP.maturityDate)));

    private By manageProfileTitle = By.xpath(String.format("//app-landing//*[text()[contains(., \"%s\")]]",
            LocaleWeb.ManageProfile.myProfileTitleText));

    // Step 2 Locators
    private static By step2HideShowSin = By.xpath("(.//fdc-input//span)[2]");

    @Override
    public void verifyTakeoverOnStepX(int currentStep) throws Exception {
        Takeover takeover = takeovers.get(currentStep);

        //Verify TakeOver Header
        takeover.verifyTakeoverHeader(titleBys.get(currentStep), LocaleWeb.PurchaseAnRRSP.header);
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
                        LocaleWeb.PurchaseAnRRSP.exitButton,
                        LocaleWeb.PurchaseAnRRSP.exitButton,
                        LocaleWeb.PurchaseAnRRSP.exitButton,
                        LocaleWeb.PurchaseAnRRSP.exitButton
                },
                true);
        //Verify Primary Button is present
        takeover.verifyPrimaryButtonOnStepX(currentStep,
                primaryButtonBys.toArray(new By[primaryButtonBys.size()]),
                new String[]{
                        LocaleWeb.PurchaseAnRRSP.step0PrimaryButton,
                        LocaleWeb.PurchaseAnRRSP.primaryButton,
                        LocaleWeb.PurchaseAnRRSP.step2PrimaryButton,
                        LocaleWeb.PurchaseAnRRSP.step3PrimaryButton
                },
                true);
        //Verify Print Button is present
        takeover.verifyPrintOnStepX(currentStep, step3PrintButtonBy);
        //Verify Reference Number is present
        takeover.verifyReferenceNumberOnStepX(currentStep,
                step3ReferenceNumberLabelBy,
                LocaleWeb.PurchaseAnRRSP.step3RefNumberHeader);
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
    public void initiate(String investmentOption, boolean hasAnExistingRRSP) throws Exception {
        initiateData(investmentOption, hasAnExistingRRSP);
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
        purchaseAnRRSPTransaction.setOnlyOneUsingAccount(onlyOneUsingAccount);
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
    }

    @Override
    public void verifyInvalidSin() throws Exception {
        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.sinFormatFieldError);
        scrollToElement(sin.getFieldErrorLabelLocator());
    }

    @Override
    public void verifyContentOnInitialStep() throws Exception {
        verifyInitialStepContent();
    }

    @Override
    public void verifyNavigationLinks() throws Exception {
        verifyLinkNavigation(step0ProductDetailsAndFeaturesLinkBy, LocaleWeb.PurchaseAnRRSP.step0ProductDetailsAndFeaturesLink);
        verifyLinkNavigation(step0HelpChooseInvestmentLinkBy, LocaleWeb.PurchaseAnRRSP.step0HelpChooseInvestmentLink);
        verifyLinkNavigation(step0LearningCentreLinkBy, LocaleWeb.PurchaseAnRRSP.step0LearningCentreLink);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-7156
        // verifyLinkNavigation(step0BookAnAppointmentLinkBy, LocaleWeb.PurchaseAnRRSP.step0BookAnAppointmentLink);
    }

    @Override
    public void verifyUpdateContactDetailsNavigation() throws Exception {
        Takeover takeover = this.takeovers.get(1);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), interestRatesLinkBy), LocaleWeb.PurchaseAnRRSP.chooseYourInvestmentLink);

        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), updateContactInfoLinkBy));

        verifyConfirmCancellationComponents(1);
        clickOnTakeoverLeaveButton(1);

        waitForElementToLoadBy(manageProfileTitle, AutomationData.WAIT_TIME_5S);
    }

    @Override
    public void verifyFormTooltips() throws Exception {
        Takeover takeover = this.takeovers.get(1);

        findElementBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.termToolTip, false);
        waitForElementToLoadBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(takeover.getModalWindowLocator(), termToolTipIconCloseBy)),
                "Terms tool tip must be closed."
        );

        findElementBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconOpenBy)).click();
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.interestFrequencyToolTip, false);
        waitForElementToLoadBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconCloseBy), AutomationData.WAIT_TIME_5S);
        findElementBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconCloseBy)).click();
        assertFalse(
                isElementExistsOnScreenBy(new ByChained(takeover.getModalWindowLocator(), interestFrequencyToolTipIconCloseBy)),
                "Interest frequency tool tip must be closed."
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
        Takeover takeover = this.takeovers.get(0);

        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content1);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content2);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content3);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content4);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content5);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content6);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content7);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content8);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content9);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content10);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0Content11);
        //TODO: Uncomment after the fix
        //takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccount);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccountYes);
        takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccountNo);

        if (purchaseAnRRSPTransaction.getOnlyOneUsingAccount()) {
            takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccountYesContent);
        } else {
            takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccountNoContentTitle);
            takeover.verifyContainedText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccountNoContentBody);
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
                purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getSin(),
                false);

        verifyTextBoxData(
                dateOfBirth.getFormFieldLocator(),
                common.getFullDateFormat(common.getDate(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getDateOfBirth())),
                false);

        validateDropdownSelectedText(employmentStatus.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getEmploymentStatus());

        validateDropdownSelectedText(jobCategory.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory());

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitleRequired())
            validateDropdownSelectedText(jobTitle.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitle());
        else
            assertFalse(isElementExists(jobTitle.getFormFieldLocator()),
                    String.format("Job title must not exists for (%s) category.", purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()));

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRoleRequired())
            verifyTextBoxData(
                    jobRole.getFormFieldLocator(),
                    purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRole(),
                    false);
        //TODO: Uncomment in R2
//        else
//            assertFalse(isElementExists(jobRole.getFormFieldLocator()),
//                    String.format("Job role/description must not exists for (%s) category.", purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()));

        //Choose your investment section
        validateDropdownSelectedText(investmentOption.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOptionName());
        //TODO: Currency Input Issue with Extra Space after $
//        verifyCurrencyInputFormat(
//                amountToInvest.getFormFieldLocator(),
//                common.getCurrencyFormat(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest()));

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0) {
            validateDropdownSelectedText(term.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTerm());
            // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
            //verifyElementText(maturityDate, common.getFullDateFormat(common.getDate(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getMaturityDate())));
            validateDropdownSelectedText(interestFrequency.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestFrequency());
        }

        // Your RRSP Contribution details section
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()) {
            if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
                assertTrue(checkCheckboxCheckedStatus(findElementByIndex(openNewAccount.getFormFieldLocator(), 1)),
                        "Open new account checkbox must be checked");

            } else {
                assertTrue(checkCheckboxCheckedStatus(findElementByIndex(openNewAccount.getFormFieldLocator(), 0)),
                        "Contribute to an existing TFSA account checkbox must be checked");

                validateDropdownSelectedText(contributeToRRSP.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getExistingRRSP());
            }
        }

        validateDropdownSelectedText(accountToDebit.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAccountToDebit());
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFieldsOnInitialView() throws Exception {
        takeovers.get(0).getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step0OnlyOneUsingThisAccountRequiredFieldError, false);
    }

    /**
     * Verify Required Fields
     *
     * @throws Exception
     */
    private void verifyRequiredFields() throws Exception {
        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.sinRequiredFieldError);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.dateOfBirthRequiredFieldError);
        verifyElementText(employmentStatus.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.employmentStatusRequiredFieldError);
        verifyElementText(jobCategory.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.jobCategoryRequiredFieldError);

        //Choose your investment section
        verifyElementText(investmentOption.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.investmentOptionRequiredFieldError);
        verifyElementText(amountToInvest.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.amountToInvestRequiredFieldError);
        verifyElementText(term.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.termRequiredFieldError);
        verifyElementText(interestFrequency.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.interestFrequencyRequiredFieldError);

        // Your RRSP Contribution details section
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()
                && !purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
            verifyElementText(contributeToRRSP.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.existingRRSPRequiredFieldError);
        }

        verifyElementText(accountToDebit.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.accountToDebitRequiredFieldError);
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
        verifyElementText(jobTitle.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.jobTitleRequiredFieldError);

        // Verify Job Description Required Field Error
        randomNumber = getRandomNumber(0, AutomationData.jobCategoriesNeedsJobDescription.size() - 1);
        String jobCategoriesNeedsJobDescription = AutomationData.jobCategoriesNeedsJobDescription.keySet().toArray()[randomNumber].toString();

        Thread.sleep(2000);
        selectDropdownByVisibleText(jobCategory.getFormFieldLocator(),
                jobCategoriesNeedsJobDescription,
                true);

        takeover.clickOnPrimaryButton();
        verifyElementText(jobRole.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.jobRoleRequiredFieldError);

        validateJobRoleField(jobRole, LocaleWeb.PurchaseAnRRSP.jobRoleFormatFieldError);
    }

    /**
     * Verify Format Validations
     *
     * @throws Exception
     */
    private void verifyFormatValidations() throws Exception {
        //Verify Sin
        clearAndSendKeysToTextBox(sin.getFormFieldLocator(),
                "123",
                maxSinLength, true);

        verifyElementText(sin.getFieldErrorLabelLocator(), LocaleWeb.PurchaseAnRRSP.sinFormatFieldValidError);

        // Validate Date of Birth
        validateDateField(dateOfBirth,
                LocaleWeb.PurchaseAnRRSP.dateOfBirthFormatFieldError);

        // Validate Less Than 18 Years Date
        Calendar lessThan18YearsDate = Calendar.getInstance();
        lessThan18YearsDate.add(lessThan18YearsDate.YEAR, 1);
        clearAndSendKeysToTextBox(dateOfBirth.getFormFieldLocator(),
                common.getDateString(lessThan18YearsDate.getTime()), maxDateLength);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(),
                LocaleWeb.PurchaseAnRRSP.dateOfBirthFormatMinimum18Years);

        // Validate More Than 100 Years Date
        Calendar moreThan100YearsDate = Calendar.getInstance();
        moreThan100YearsDate.add(moreThan100YearsDate.YEAR, -101);
        clearAndSendKeysToTextBox(dateOfBirth.getFormFieldLocator(),
                common.getDateString(moreThan100YearsDate.getTime()), maxDateLength);
        verifyElementText(dateOfBirth.getFieldErrorLabelLocator(),
                LocaleWeb.PurchaseAnRRSP.dateOfBirthFormatMaximum100Years);
    }

    /**
     * Verify Amount Format Validations
     *
     * @throws Exception
     */
    private void verifyAmountFormatValidations() throws Exception {
        Takeover takeover = takeovers.get(1);
        PurchaseAnRRSPTransaction.InvestmentOption option = purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOption();

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
            AmountValidator amountToInvestValidator = new AmountValidator.Builder(
                    amountToInvest.getFormFieldLocator(),
                    amountToInvest.getFieldErrorLabelLocator(),
                    investmentOptionMinMaxValuesListForNonExistingRRSP.get(option).get1st(),
                    investmentOptionMinMaxValuesListForNonExistingRRSP.get(option).get2nd(),
                    maxAmountLength)
                    .withRequiredValidation(LocaleWeb.PurchaseAnRRSP.amountToInvestRequiredFieldError)
                    .withNotAllowedCharsValidation(LocaleWeb.PurchaseAnRRSP.amountToInvestFormatFieldAcceptedFormatError)
                    .withValidRangeValidation()
                    .build();

            amountToInvestValidator.validate();
        }
        else
        {
            AmountValidator amountToInvestValidator = new AmountValidator.Builder(
                    amountToInvest.getFormFieldLocator(),
                    amountToInvest.getFieldErrorLabelLocator(),
                    investmentOptionMinMaxValuesListForExistingRRSP.get(option).get1st(),
                    investmentOptionMinMaxValuesListForExistingRRSP.get(option).get2nd(),
                    maxAmountLength)
                    .withRequiredValidation(LocaleWeb.PurchaseAnRRSP.amountToInvestRequiredFieldError)
                    .withNotAllowedCharsValidation(LocaleWeb.PurchaseAnRRSP.amountToInvestFormatFieldAcceptedFormatError)
                    .withValidRangeValidation()
                    .build();

            amountToInvestValidator.validate();
        }

        clearAndSendKeysToCurrencyInput(amountToInvest.getFormFieldLocator(),
                new BigDecimal("1.00"),
                true);

        takeover.clickOnPrimaryButton();

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
            verifyElementText(new ByChained(takeover.getModalWindowLocator(), notificationBannerBy),
                    String.format(LocaleWeb.PurchaseAnRRSP.amountToInvestForNewRRSPFormatFieldError,
                            investmentOptionList.get(option),
                            common.getCurrencyFormat(investmentOptionMinMaxValuesListForNonExistingRRSP.get(option).get1st())));
        } else {
            verifyElementText(new ByChained(takeover.getModalWindowLocator(), notificationBannerBy),
                    String.format(LocaleWeb.PurchaseAnRRSP.amountToInvestForExistingRRSPFormatFieldError,
                            investmentOptionList.get(option),
                            common.getCurrencyFormat(investmentOptionMinMaxValuesListForExistingRRSP.get(option).get1st())),
                    true,
                    true);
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

        for (String content : investmentOptionImportantInformation
                .get(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOption())) {
            importantInformationModal.getElementByInnerText(content, false);
        }

        //Close modal
        common.scrollAndClickElement(importantInformationModalCloseButtonBy);

        Thread.sleep(AutomationData.WAIT_TIME_2_MS);
    }

    /**
     * Verify Important Information And Term Links
     *
     * @throws Exception
     */
    private void verifyImportantInformationAndTermLinks() throws Exception {
        Takeover takeover = takeovers.get(2);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), step2PurchaseAgreementLinkBy),
                LocaleWeb.PurchaseAnRRSP.ImportantInformation.purchaseAgreementLink);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), step2CDICLinkBy),
                LocaleWeb.PurchaseAnRRSP.ImportantInformation.cdicInformationLink);

        verifyLinkNavigation(new ByChained(takeover.getModalWindowLocator(), step2PrivacyDisclosureLinkBy),
                investmentAgreementPrivacyDisclosureLinks
                        .get(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOption()));

        Thread.sleep(AutomationData.WAIT_TIME_2_MS);
    }

    /**
     * Verify Initial State
     *
     * @throws Exception
     */
    private void verifyInitialState() throws Exception {
        validateDropdownSelectedText(employmentStatus.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.employmentStatusDefaultText);
        validateDropdownSelectedText(jobCategory.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.jobCategoryDefaultText);
        validateDropdownSelectedText(investmentOption.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.investmentOptionDefaultText);
        validateDropdownSelectedText(term.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.termDefaultText);
        validateDropdownSelectedText(investmentOption.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.investmentOptionDefaultText);
    }

    /**
     * Verify All Form Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyComponents() throws Exception {
        Takeover takeover = takeovers.get(1);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.header, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.subHeader, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.somethingNotRight1, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.somethingNotRight2, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.somethingNotRight3, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.allFieldsRequired, false);

        verifyElementText(sin.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.sin);
        verifyElementExist(sin.getFormFieldLocator());

        verifyElementText(dateOfBirth.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.dateOfBirth);
        verifyElementExist(dateOfBirth.getFormFieldLocator());
        verifyElementText(dateOfBirth.getFieldInfoLocator(), LocaleWeb.PurchaseAnRRSP.dateOfBirthInfo);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.employmentInfoHeader, false);

        verifyElementText(employmentStatus.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.employmentStatus);
        verifyElementExist(employmentStatus.getFormFieldLocator());

        verifyElementText(jobCategory.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.jobCategory);
        verifyElementExist(jobCategory.getFormFieldLocator());

        //TODO: Check again and move to another location
//        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitleRequired()) {
//            verifyElementText(jobTitle.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.jobTitle);
//            verifyElementExist(jobTitle.getFormFieldLocator());
//        }
//
//        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRoleRequired()) {
//            verifyElementText(jobRole.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.jobRole);
//            verifyElementExist(jobRole.getFormFieldLocator());
//        }

        // TODO: Uncomment after fix
        //takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.spousalRRSPTitle, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.spousalRRSPDescription, false);

        //Choose your investment section
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.chooseYourInvestmentHeader, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.chooseYourInvestmentContent1, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.chooseYourInvestmentContent2, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.chooseYourInvestmentContent3, false);

        verifyElementText(investmentOption.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.investmentOption);
        verifyElementExist(investmentOption.getFormFieldLocator());

        verifyElementText(amountToInvest.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.amountToInvest);
        verifyElementExist(amountToInvest.getFormFieldLocator());
        verifyElementText(amountToInvest.getFieldInfoLocator(), LocaleWeb.PurchaseAnRRSP.amountToInvestInfo);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0) {
            verifyElementText(term.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.term);
            verifyElementExist(term.getFormFieldLocator());
        }

        verifyElementText(interestFrequency.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.interestFrequency);
        verifyElementExist(interestFrequency.getFormFieldLocator());

        // Your RRSP Contribution details section
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.rrspContributionDetailsHeader, false);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.rrspOptionHeader, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.rrspOptionExisting, false);
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.rrspOptionNew, false);

            findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0);
            findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1);

            if (!purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
                validateDropdownSelectedText(contributeToRRSP.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.existingRRSPDefaultText);
                verifyElementText(contributeToRRSP.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.existingRRSP);
                verifyElementExist(contributeToRRSP.getFormFieldLocator());
            }
        }

        verifyElementText(accountToDebit.getFieldLabelLocator(), LocaleWeb.PurchaseAnRRSP.accountToDebit);
        verifyElementExist(accountToDebit.getFormFieldLocator());
        validateDropdownSelectedText(accountToDebit.getFormFieldLocator(), LocaleWeb.PurchaseAnRRSP.accountToDebitDefaultText);
    }

    /**
     * Verify Step 3 Confirmation Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyConfirmation() throws Exception {
        Takeover takeover = takeovers.get(3);
        //common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), step3HideShowSin));

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3Header, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3SIN, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3dateOfBirth, false);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
        //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getDateOfBirth())), false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3employmentStatus, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getEmploymentStatus(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3JobCategory, false);
        for (String str: purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory().split("\\s+")) {
            if (!str.trim().equals(""))
                takeover.verifyContainedText(str, false);
        }

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3JobTitle, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitle(), false);
        }

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRoleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3JobRole, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRole(), false);
        }

        // Choose your investment section
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3RRSPInvestmentDetailsHeader, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3InvestmentOption, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOptionName(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3AmountToInvest, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest()), false);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3Term, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTerm(), false);

            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3MaturityDate, false);
            // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
            //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getMaturityDate())), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3InterestFrequency, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestFrequency(), false);

        // Your RRSP Contribution details section
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP() && !purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3ContributingTo, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getExistingRRSP(), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step3AccountToDebit, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAccountToDebit(), false);
    }

    /**
     * Verify Step 2 Details Components Are Present Based On Payment Type Selected
     *
     * @throws Exception
     */
    private void verifyDetails() throws Exception {
        Takeover takeover = takeovers.get(2);
        common.scrollAndClickElement(new ByChained(takeover.getModalWindowLocator(), step2HideShowSin));

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2Header, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2SIN, false);
        takeover.getElementByInnerText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getSin(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2dateOfBirth, false);
        // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
        //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getDateOfBirth())), false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2employmentStatus, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getEmploymentStatus());

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2JobCategory, false);
        for (String str: purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory().trim().split("\\s+")) {
            if (!str.trim().equals(""))
                takeover.verifyContainedText(str, false);
        }

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2JobTitle, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitle(), false);
        }

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRoleRequired()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2JobRole, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRole(), false);
        }

        // Choose your investment section
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2RRSPInvestmentDetailsHeader, false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2InvestmentOption, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOptionName(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2AmountToInvest, false);
        takeover.getElementByInnerText(common.getCurrencyFormat(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest()), false);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2Term, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTerm(), false);

            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2MaturityDate, false);
            // TODO: Uncomment after https://jira.bmogc.net/browse/BDBN-6961
            //takeover.getElementByInnerText(common.getFullDateFormat(common.getDate(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getMaturityDate())), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2InterestFrequency, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestFrequency(), false);

        // Your RRSP Contribution details section
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()
                && !purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2ContributingTo, false);
            takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getExistingRRSP(), false);
        }

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2AccountToDebit, false);
        takeover.verifyContainedText(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAccountToDebit(), false);

        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2ImportantInformationTitle, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2ImportantInformationDescription, false);
        //TODO: must not all capital
        //takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2ImportantInformationReadMore, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2TermsAndConditionsTitle, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2TermsAndConditionsHelp1, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2TermsAndConditionsHelp2, false);
        takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.step2TermsAndConditionsHelp3, false);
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
        Takeover takeover = takeovers.get(currentStep);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestRateDisappears()) {
            if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest().floatValue() >=
                    investmentOptionInterestRateShowUpMinMaxValuesList.get(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOption()).get1st().floatValue()
                    && purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest().floatValue() <=
                    investmentOptionInterestRateShowUpMinMaxValuesList.get(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOption()).get2nd().floatValue()) {
                takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.interestRateHeader, false);
                By interestRateContainerDivBy = new ByChained(takeover.getModalWindowLocator(), interestRateContainerBy);

                switch (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOption()) {
                    case BMOCashableRateRiserGIC:
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate1stYear, false);
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate2ndYear, false);
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate3rdYear, false);
                        verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRateAnnualCompoundEquivalent, false);
                        break;
                    case BMORateRiserMAXGIC:
                        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermYear() == 3) {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRateAnnualCompoundEquivalent, false);
                        } else {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate4thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate5thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRateAnnualCompoundEquivalent, false);
                        }
                        break;
                    case BMORateRiserPLUSGIC:
                        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermYear() == 2) {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRateAnnualCompoundEquivalent, false);
                        } else if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermYear() == 3) {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRateAnnualCompoundEquivalent, false);
                        } else {
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate1stYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate2ndYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate3rdYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate4thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRate5thYear, false);
                            verifyElementText(interestRateContainerDivBy, LocaleWeb.PurchaseAnRRSP.interestRateAnnualCompoundEquivalent, false);
                        }
                        break;
                    default:
                        break;
                }
            } else {
                // Interest rate must not appear
                assertFalse(isElementExists(new ByChained(takeover.getModalWindowLocator(),
                                By.xpath(String.format(".//*[text()[contains(., \"%s\")]]", LocaleWeb.PurchaseAnRRSP.interestRateHeader)))),
                        String.format("Interest rate must not exist for %s amount", purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest()));
            }
        } else {
            takeover.getElementByInnerText(LocaleWeb.PurchaseAnRRSP.interestRateHeader, false);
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
                purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getSin(),
                this.maxSinLength, true);

        selectDate(dateOfBirth.getFormFieldLocator(),
                dateOfBirth.getFormFieldInteractiveElementLocator(),
                purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getDateOfBirth());

        // Employment info section
        selectDropdownByVisibleText(employmentStatus.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getEmploymentStatus(), true);

        Logger.logComment(String.format("The job category to select is (%s)", purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()));
        selectDropdownByVisibleText(jobCategory.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory(), true);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitleRequired()) {
            //Wait for cascade dropdown to appear
            Thread.sleep(2000);

            List<WebElement> jobTitleList = getDorpdownOptions(jobTitle.getFormFieldLocator());
            int randomIndex = getRandomNumber(1, jobTitleList.size() - 1);
            Logger.logComment(String.format("Job title list count is %s", jobTitleList.size()));
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobTitle(jobTitleList.get(randomIndex).getText());

            Thread.sleep(4000);
            Logger.logComment(String.format("The job title to select is (%s)", purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitle()));
            common.scrollAndClickElement(jobTitle.getFormFieldLocator());
            selectDropdownByIndex(jobTitle.getFormFieldLocator(), randomIndex, true);
        }

        // Choose your investment section
        selectDropdownByVisibleText(investmentOption.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInvestmentOptionName(), true);
        clearAndSendKeysToCurrencyInput(amountToInvest.getFormFieldLocator(),
                purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAmountToInvest(),
                true);
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0)
            selectDropdownByIndex(term.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermIndex(), true);
        else
            assertFalse(isElementExistsOnScreenBy(term.getFormFieldLocator()), "Terms dropdown must show not up");

        try {
            selectDropdownByIndex(interestFrequency.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestFrequencyIndex(), true);
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setInterestFrequencyIndex(1);
            selectDropdownByIndex(interestFrequency.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestFrequencyIndex(), true);
        }

        // Your RRSP Contribution details section
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()) {
            if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
            } else {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
                selectDropdownByVisibleText(contributeToRRSP.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getExistingRRSP(), true);
            }
        }

        selectDropdownByVisibleText(accountToDebit.getFormFieldLocator(), purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getAccountToDebit(), true);
    }

    /**
     * Initiate The Data Transfer Object
     *
     * @param investmentOpt
     * @param hasAnExistingRRSP
     * @throws Exception
     */
    private void initiateData(String investmentOpt, boolean hasAnExistingRRSP) throws Exception {
        TimeZone.setDefault(AutomationData.DefaultTimeZone);

        Calendar calendar = Calendar.getInstance();
        calendar.add(calendar.YEAR, getRandomNumber(-19, -50));

        purchaseAnRRSPTransaction.setPurchaseAnRRSPData(new PurchaseAnRRSPData(investmentOpt, hasAnExistingRRSP));

        if (getDorpdownOptions(accountToDebit.getFormFieldLocator()).size() < 2) {
            Logger.logWarning("Data Issue: Account to Debit dropdown must have an existing account to debit from.");
            throw new Exception("Data Issue: Account to Debit dropdown must have an existing account to debit from.");
        }

        // Because of edit flow need to set investment option to default
        selectDropdownByIndex(investmentOption.getFormFieldLocator(), 0, true);
        // Because of edit flow need to set contribution towards to default
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()) {
            common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
        }

        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setSin(AutomationData.getBillerAccountNumber());
        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setDateOfBirth(common.getLocalDate(calendar.getTime()));

        List<WebElement> employmentStatusList = getDorpdownOptions(employmentStatus.getFormFieldLocator());
        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setEmploymentStatus(employmentStatusList.get(getRandomNumber(1, employmentStatusList.size() - 1)).getText());

        //Set Category
        if (getRandomTrueOrFalse()) {
            int randomNumber = getRandomNumber(0, AutomationData.jobCategoriesNeedsJobTitle.size() - 1);
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobCategory(AutomationData.jobCategoriesNeedsJobTitle.keySet().toArray()[randomNumber].toString());
        } else {
            List<WebElement> jobCategoryList = getDorpdownOptions(jobCategory.getFormFieldLocator());
            WebElement selectedOption = jobCategoryList.get(getRandomNumber(1, jobCategoryList.size() - 1));
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobCategory(selectedOption.getText());
        }

        //Set Title
        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobTitleRequired(AutomationData.jobCategoriesNeedsJobTitle.containsKey(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()));
        //purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobRoleRequired(AutomationData.jobCategoriesNeedsJobDescription.containsKey(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()));

        //Choose your investment Section
        if (getRandomNumber(1, 10) == 1)
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setAmountToInvest(new BigDecimal(String.format("%s.%s", getRandomNumber(111111, 9999999), getRandomNumber(11, 99))));
        else
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setAmountToInvest(new BigDecimal(String.format("%s.%s", getRandomNumber(11111, 99999), getRandomNumber(11, 99))));

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0)
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setTermIndex(getRandomNumber(1, purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount()));

        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setInterestFrequencyIndex(getRandomNumber(1, purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getInterestFrequencyCount()));

        //Your RRSP Contribution details Section
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getHasAnExistingRRSP()) {
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setOpenNewAccount(getRandomTrueOrFalse());

            // Because of edit flow need to click on the checkbox first
            if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getOpenNewAccount()) {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 1));
            } else {
                common.scrollAndClickElement(findElementByIndex(openNewAccount.getFormFieldInteractiveElementLocator(), 0));
                if (getDorpdownOptions(contributeToRRSP.getFormFieldLocator()).size() < 2) {
                    Logger.logWarning("Data Issue: Contribute to RRSP dropdown must have an existing RRSP account to contribute to.");
                    throw new Exception("Data Issue: Contribute to RRSP dropdown must have an existing RRSP account to contribute to.");
                }

                List<WebElement> contributeToRRSPAccountList = getDorpdownOptions(contributeToRRSP.getFormFieldLocator());
                purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setExistingRRSP(contributeToRRSPAccountList.get(getRandomNumber(1, contributeToRRSPAccountList.size() - 1)).getText());
            }
        } else {
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setOpenNewAccount(true);
        }

        List<WebElement> accountToDebitList = getDorpdownOptions(accountToDebit.getFormFieldLocator());
        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setAccountToDebit(accountToDebitList.get(getRandomNumber(1, accountToDebitList.size() - 1)).getText());
    }

    /**
     * Update Data
     *
     * @throws Exception
     */
    private void updateData() throws Exception {
        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0)
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setTermYear(Integer.parseInt(getDropdownSelectedOptionText(term.getFormFieldLocator())
                    .replaceAll("[^0-9.]", "")));

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitleRequired() &&
                AutomationData.jobCategoriesNeedsJobTitle.get(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()).equals(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobTitle()))
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobRoleRequired(true);
        else if (AutomationData.jobCategoriesNeedsJobDescription.containsKey(purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobCategory()))
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobRoleRequired(true);
        else
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobRoleRequired(false);

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRoleRequired()) {
            //Wait for cascade text box to appear
            Thread.sleep(4000);

            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setJobRole(
                    AutomationData
                            .getFakeData()
                            .lorem()
                            .fixedString(getRandomNumber(1, 20)).replaceAll("[^A-Za-z]", ""));

            Logger.logComment(String.format("The job role/description to set as (%s)", purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRole()));
            clearAndSendKeysToTextBox(jobRole.getFormFieldLocator(),
                    purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getJobRole(),
                    maxJobRoleLength, true);
        }

        if (purchaseAnRRSPTransaction.getPurchaseAnRRSPData().getTermCount() > 0) {
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setTerm(getDropdownSelectedOptionText(term.getFormFieldLocator(), true));

            waitForElementToLoadBy(maturityDate, AutomationData.WAIT_TIME_3S);
            purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setMaturityDate(common.getDateFromFullDateString(getElementText(maturityDate)));
        }

        purchaseAnRRSPTransaction.getPurchaseAnRRSPData().setInterestFrequency(getDropdownSelectedOptionText(interestFrequency.getFormFieldLocator(), true));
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
                        by, value));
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
     * Get Contact Information
     * @return
     * @throws Exception
     */
    private List<String> getContactInformation() throws Exception {
        List<String> list = new ArrayList<>();

        HashMap rrsp = BOS_InitPurchaseRRSP.getResponseBody();

        HashMap contactInfo = (HashMap) rrsp.get(BOS_Base.Key.contactInfo);

        Logger.logComment(contactInfo.toString());

        list.add(LocaleWeb.PurchaseAnRRSP.address);
        if (!rrsp.get(BOS_Base.Key.firstName).equals(""))
            list.add(rrsp.get(BOS_Base.Key.firstName).toString());
        if (!rrsp.get(BOS_Base.Key.lastName).equals(""))
            list.add(rrsp.get(BOS_Base.Key.lastName).toString());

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
            list.add(LocaleWeb.PurchaseAnRRSP.email);
            list.add(contactInfo.get(BOS_Base.Key.emailAddress).toString());
        }

        //TODO: Check after phone format issue is confirmed
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.businessTelephoneNumber),
//                LocaleWeb.PurchaseAnRRSP.businessPhone));
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.faxTelephoneNumber),
//                LocaleWeb.PurchaseAnRRSP.fax));
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.homeTelephoneNumber),
//                LocaleWeb.PurchaseAnRRSP.homePhone));
//        list.addAll(getPhoneNumberSplitValues((HashMap) contactInfo.get(BOS_Base.Key.mobileTelephoneNumber),
//                LocaleWeb.PurchaseAnRRSP.mobilePhone));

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