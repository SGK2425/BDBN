package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleBase;
import com.quantum.steps.PageObject_Base;
import org.apache.commons.lang.StringUtils;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class AmountValidator extends PageObject_Base {
    private AmountType amountType;

    private By fieldLocator;
    private By fieldErrorLabelLocator;

    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private int maxLength;
    private BigDecimal amountToSubtractFromMinAmount;
    private BigDecimal amountToAddToMaxAmount;

    private String requiredAmountMessage;
    private String lessThanMinAmountMessage;
    private String greaterThanMaxAmountMessage;
    private String validFormatMessage;

    private boolean validateValidRange;

    /**
     * AmountValidator Constructor
     * @param builder
     */
    public AmountValidator(Builder builder) {
        this.amountType = builder.amountType;
        this.fieldLocator = builder.fieldLocator;
        this.fieldErrorLabelLocator = builder.fieldErrorLabelLocator;
        this.minAmount = builder.minAmount;
        this.maxAmount = builder.maxAmount;
        this.maxLength = builder.maxLength;
        this.amountToSubtractFromMinAmount = builder.amountToSubtractFromMinAmount;
        this.amountToAddToMaxAmount = builder.amountToAddToMaxAmount;
        this.requiredAmountMessage = builder.requiredAmountMessage;
        this.lessThanMinAmountMessage = builder.lessThanMinAmountMessage;
        this.greaterThanMaxAmountMessage = builder.greaterThanMaxAmountMessage;
        this.validateValidRange = builder.validateValidRange;
        this.validFormatMessage = builder.validFormatMessage;
    }

    /**
     * Amount type enum which has DecimalAmount/IntegerAmount
     */
    public enum AmountType {
        DecimalAmount("DecimalAmount"),
        IntegerAmount("IntegerAmount");

        private final String name;

        private AmountType(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    /**
     * Get Expected Decimal Value
     *
     * @param str
     * @return Always return . as decimal separator even in French
     * @throws Exception
     */
    private String getExpectedDecimalValue(String str) throws Exception {
        BigDecimal returnValue = null;
        String[] strings = str.replaceAll("[^0-9.]", "").split("\\.");

        if (LocaleBase.isFrench())
            strings = str.replaceAll("[^0-9,]", "").split(",");

        if (!StringUtils.isEmpty(str)) {
            if (strings.length == 1)
                returnValue = new BigDecimal(String.format("%s.00", strings[0])).setScale(2, RoundingMode.DOWN);
            else
                returnValue = new BigDecimal(String.format("%s.%s", strings[0], strings[1])).setScale(2, RoundingMode.DOWN);

            return returnValue.toString();
        }

        return "";
    }

    /**
     * Get Expected Integer Value
     *
     * @param str
     * @param maxLength
     * @return
     * @throws Exception
     */
    public String getExpectedIntegerValue(String str, int maxLength) throws Exception {
        str = str.replaceAll("[^0-9.]", "");

        if (str.length() > maxLength)
            str = str.substring(0, maxLength);

        return new BigDecimal(str).setScale(0, RoundingMode.DOWN).toString();
    }

    /**
     * Decimal Amount Verification Data English
     */
    private String[] decimalAmountInvalidDataForEN = {
            "500,42",
            "99,99,9.999.99",
//            "12,34.56,78.90",
            "A1B2C3.D4E59", //R2
            "ÆæÄä99Ëë88ÎîŒœÖöÙù.42Ÿÿ",
            "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3"
    };

    /**
     * Decimal Amount Verification Data French
     */
    private String[] decimalAmountInvalidDataForFR = {
            //TODO: Uncomment if https://jira.bmogc.net/browse/BDBN-13740?focusedCommentId=2923600&page=com.atlassian.jira.plugin.system.issuetabpanels%3Acomment-tabpanel#comment-2923600 will be fixed
//            "500.42",
//            "99,99,9.999.99",
//            "12,34.56,78.90",
            "A1B2C3.D4E59", //R2
            "ÆæÄä99Ëë88ÎîŒœÖöÙù.42Ÿÿ",
            "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3"
    };

    /**
     * Integer Amount Verification Data
     */
    private String[] integerAmountVerificationData = {
            //TODO: Uncomment if https://jira.bmogc.net/browse/BDBN-13740?focusedCommentId=2923600&page=com.atlassian.jira.plugin.system.issuetabpanels%3Acomment-tabpanel#comment-2923600 will be fixed
//            "500.42",
//            "99999999.99",
//            "99999999,99",
//            "99,99,9.999.99",
//            "12,34.56,78.90",
            "A1B2C3.D4E59", //R2
            "ÆæÄä99Ëë88ÎîŒœÖöÙù.42Ÿÿ",
            "A1#ÆæÄäËëÎîŒœÖöÙùŸÿB2!@#$%^&*()<>?/{}[]`~<>?|C3"
    };

    /**
     * Using builder pattern for DecimalAmountValidator
     * as each form may need to validate it differently.
     * Some of the forms may just check for required field validation
     * Other form may only validate min and max amount values
     */
    public static class Builder {
        private By fieldLocator;
        private By fieldErrorLabelLocator;

        private BigDecimal minAmount;
        private BigDecimal maxAmount;
        private int maxLength;
        private BigDecimal amountToSubtractFromMinAmount;
        private BigDecimal amountToAddToMaxAmount;

        private String requiredAmountMessage;
        private String lessThanMinAmountMessage;
        private String greaterThanMaxAmountMessage;
        private String validFormatMessage;

        private boolean validateValidRange;
        private boolean validateInvalidAmount;

        private AmountType amountType;

        /**
         * Builder for DecimalAmountValidator
         *
         * @param fieldLocator
         * @param fieldErrorLabelLocator
         * @param minAmount
         * @param maxAmount
         */
        public Builder(By fieldLocator,
                       By fieldErrorLabelLocator,
                       BigDecimal minAmount,
                       BigDecimal maxAmount,
                       int maxLength
        ) {

            this(AmountType.DecimalAmount,
                    fieldLocator,
                    fieldErrorLabelLocator,
                    minAmount,
                    maxAmount,
                    maxLength);
        }

        /**
         * Builder for DecimalAmountValidator
         *
         * @param amountType
         * @param fieldLocator
         * @param fieldErrorLabelLocator
         * @param minAmount
         * @param maxAmount
         */
        public Builder(AmountType amountType,
                       By fieldLocator,
                       By fieldErrorLabelLocator,
                       BigDecimal minAmount,
                       BigDecimal maxAmount,
                       int maxLength) {
            this.amountType = amountType;
            this.fieldLocator = fieldLocator;
            this.fieldErrorLabelLocator = fieldErrorLabelLocator;
            this.minAmount = minAmount.setScale(2, RoundingMode.DOWN);
            this.maxAmount = maxAmount.setScale(2, RoundingMode.DOWN);
            this.maxLength = maxLength;

            if (amountType == AmountType.DecimalAmount) {
                this.amountToSubtractFromMinAmount = new BigDecimal("0.01").setScale(2, RoundingMode.DOWN);
                this.amountToAddToMaxAmount = new BigDecimal("1.00").setScale(2, RoundingMode.DOWN);
            } else {
                this.amountToSubtractFromMinAmount = new BigDecimal("1.00").setScale(2, RoundingMode.DOWN);
                this.amountToAddToMaxAmount = new BigDecimal("1.00").setScale(2, RoundingMode.DOWN);
            }
        }

        /**
         * Add this while building if need to do required field validation
         *
         * @param requiredAmountMessage
         * @return
         * @throws Exception
         */
        public AmountValidator.Builder withRequiredValidation(String requiredAmountMessage) throws Exception {
            this.requiredAmountMessage = requiredAmountMessage;
            return this;
        }

        /**
         * Add this while building if need to do min amount validation
         *
         * @param lessThanMinAmountMessage
         * @return
         * @throws Exception
         */
        public AmountValidator.Builder withMinimumAmountValidation(
                String lessThanMinAmountMessage)
                throws Exception {
            this.lessThanMinAmountMessage = lessThanMinAmountMessage;
            return this;
        }

        /**
         * Add this while building if need to do max amount validation
         *
         * @param greaterThanMaxAmountMessage
         * @return
         * @throws Exception
         */
        public AmountValidator.Builder withMaximumAmountValidation(
                String greaterThanMaxAmountMessage)
                throws Exception {
            this.greaterThanMaxAmountMessage = greaterThanMaxAmountMessage;
            return this;
        }

        /**
         * Add this while building if need to do valid range amount validation
         *
         * @return
         * @throws Exception
         */
        public AmountValidator.Builder withValidRangeValidation()
                throws Exception {
            this.validateValidRange = true;
            return this;
        }

        /**
         * Add this while building if need to do not allowed chars validation
         *
         * @return
         * @throws Exception
         */
        public AmountValidator.Builder withNotAllowedCharsValidation(
                String validFormatMessage)
                throws Exception {
            this.validFormatMessage = validFormatMessage;
            return this;
        }

        public AmountValidator build() throws Exception {
            return new AmountValidator(this);
        }
    }

    /**
     * Validate amount field based on the way it was build
     *
     * @throws Exception
     */
    public void validate() throws Exception {
        if (this.amountType == AmountType.DecimalAmount)
            validateDecimalAmount();
        else
            validateIntegerAmount();
    }

    /**
     * Validate decimal amount field based on the way it was build
     *
     * @throws Exception
     */
    public void validateDecimalAmount() throws Exception {
        if (!StringUtils.isEmpty(this.requiredAmountMessage)) {
            clearCurrencyInput(this.fieldLocator, true);
            verifyElementText(this.fieldErrorLabelLocator, this.requiredAmountMessage);
        }

        if (!StringUtils.isEmpty(this.lessThanMinAmountMessage)) {
            BigDecimal lesserValue = this.minAmount.subtract(this.amountToSubtractFromMinAmount).setScale(2, RoundingMode.DOWN);
            clearAndSendKeysToCurrencyInput(this.fieldLocator, lesserValue, true);
            verifyElementText(this.fieldErrorLabelLocator, this.lessThanMinAmountMessage);
        }

        if (!StringUtils.isEmpty(this.greaterThanMaxAmountMessage)) {
            BigDecimal biggerValue = this.maxAmount.add(this.amountToAddToMaxAmount).setScale(2, RoundingMode.DOWN);
            clearAndSendKeysToCurrencyInput(this.fieldLocator, biggerValue, true);
            verifyElementText(this.fieldErrorLabelLocator, this.greaterThanMaxAmountMessage);
        }

        if (this.validateValidRange) {
            int min = this.minAmount.intValue() + 1;
            int max = this.maxAmount.intValue() - 1;

            for (int i = 0; i < 2; i++) {
                BigDecimal random =
                        new BigDecimal(
                                String.format("%s.%s", getRandomNumber(min, max), getRandomNumber(11, 99))
                        ).setScale(2, RoundingMode.DOWN);

                clearAndSendKeysToCurrencyInput(this.fieldLocator, random, true);

                Assert.assertFalse(isElementExistsOnScreenBy(this.fieldErrorLabelLocator),
                        String.format("The error must not appear for amount %s.", random));
            }
        }

        if (!StringUtils.isEmpty(this.validFormatMessage)) {
            String[] decimalAmountInvalidData = this.decimalAmountInvalidDataForEN;

            if (LocaleBase.isFrench())
                decimalAmountInvalidData = this.decimalAmountInvalidDataForFR;

            for (String amountString : decimalAmountInvalidData) {
                clearAndSendKeysToCurrencyInput(this.fieldLocator, amountString, true);
                verifyElementText(this.fieldErrorLabelLocator, this.validFormatMessage);
            }
        }
    }

    /**
     * Validate integer amount field based on the way it was build
     *
     * @throws Exception
     */
    public void validateIntegerAmount() throws Exception {
        if (!StringUtils.isEmpty(this.requiredAmountMessage)) {
            clearCurrencyInput(this.fieldLocator, true);
            verifyElementText(this.fieldErrorLabelLocator, this.requiredAmountMessage);
        }

        if (!StringUtils.isEmpty(this.lessThanMinAmountMessage)) {
            BigDecimal lesserValue = this.minAmount.subtract(this.amountToSubtractFromMinAmount).setScale(0, RoundingMode.DOWN);
            clearAndSendKeysToCurrencyInput(this.fieldLocator, lesserValue, true);
            verifyElementText(this.fieldErrorLabelLocator, this.lessThanMinAmountMessage);
        }

        if (!StringUtils.isEmpty(this.greaterThanMaxAmountMessage)) {
            BigDecimal biggerValue = this.maxAmount.add(this.amountToAddToMaxAmount).setScale(0, RoundingMode.DOWN);
            clearAndSendKeysToCurrencyInput(this.fieldLocator, biggerValue, true);
            verifyElementText(this.fieldErrorLabelLocator, this.greaterThanMaxAmountMessage);
        }

        if (this.validateValidRange) {
            int min = this.minAmount.intValue() + 1;
            int max = this.maxAmount.intValue() - 1;

            for (int i = 0; i < 5; i++) {
                String random = Integer.toString(getRandomNumber(min, max));
                clearAndSendKeysToCurrencyInput(this.fieldLocator, random, true);

                Assert.assertFalse(isElementExistsOnScreenBy(this.fieldErrorLabelLocator),
                        String.format("The error must not appear for amount %s.", random));
            }
        }

        if (!StringUtils.isEmpty(this.validFormatMessage)) {
            for (String amountString : this.integerAmountVerificationData) {
                clearAndSendKeysToCurrencyInput(this.fieldLocator, amountString, true);
                verifyElementText(this.fieldErrorLabelLocator, this.validFormatMessage);
            }
        }
    }
}