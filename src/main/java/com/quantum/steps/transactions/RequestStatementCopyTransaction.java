package com.quantum.steps.transactions;

import org.apache.commons.lang.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Request Statement Copy Object Class
 */
public class RequestStatementCopyTransaction {

    protected ThreadLocal<RequestStatementCopyData> requestStatementCopyData = new ThreadLocal<>();

    /**
     * Get the Request Statement Copy Data Object
     */
    public RequestStatementCopyData getRequestStatementCopyData() {
        return requestStatementCopyData.get();
    }

    /**
     * Set the Request Statement Copy Data Object
     */
    public void setRequestStatementCopyData(RequestStatementCopyData requestStatementCopyData) {
        this.requestStatementCopyData.set(requestStatementCopyData);
    }

    // Data start

    /**
     * Request Statement Copy Data
     */
    public static class RequestStatementCopyData {
        private boolean isIndividual = true;
        private List<String> listIndividualStatements = new ArrayList<String>();
        private String seriesFromDate = "";
        private String seriesToDate = "";
        private boolean isHomeAddress = true;
        private String homeAddress1 = "";
        private String homeAddress2 = "";
        private AlternateAddressData alternateAddress = new AlternateAddressData();
        private int costPerStatement = 5;

        public boolean getIsIndividual() {
            return isIndividual;
        }

        public void setIsIndividual(boolean individual) {
            isIndividual = individual;
        }

        public List<String> getListIndividualStatements() {
            return listIndividualStatements;
        }

        public void setListIndividualStatements(List<String> listIndividualStatements) {
            this.listIndividualStatements = listIndividualStatements;
        }

        public String getSeriesFromDate() {
            return seriesFromDate;
        }

        public void setSeriesFromDate(String seriesFromDate) {
            this.seriesFromDate = seriesFromDate;
        }

        public String getSeriesToDate() {
            return seriesToDate;
        }

        public void setSeriesToDate(String seriesToDate) {
            this.seriesToDate = seriesToDate;
        }

        public boolean getIsHomeAddress() {
            return isHomeAddress;
        }

        public void setIsHomeAddress(boolean homeAddress) {
            isHomeAddress = homeAddress;
        }

        public String getHomeAddress1() {
            return homeAddress1;
        }

        public void setHomeAddress1(String homeAddress1) {
            this.homeAddress1 = homeAddress1;
        }

        public String getHomeAddress2() {
            return homeAddress2;
        }

        public void setHomeAddress2(String homeAddress2) {
            this.homeAddress2 = homeAddress2;
        }

        public AlternateAddressData getAlternateAddress() {
            return alternateAddress;
        }

        public void setAlternateAddress(AlternateAddressData alternateAddress) {
            this.alternateAddress = alternateAddress;
        }

        public int getCostPerStatement() {
            return costPerStatement;
        }

        public void setCostPerStatement(int costPerStatement) {
            this.costPerStatement = costPerStatement;
        }
    }

    /**
     * Alternate Address Data
     */
    public static class AlternateAddressData {
        private String streetNumber = "";
        private String streetName = "";
        private String apartmentNumber = "";
        private String city = "";
        private String provinceCode = "";
        private String provinceName = "";
        private String postalCode = "";

        public String getAddress1() {
            if (StringUtils.isEmpty(this.getApartmentNumber()))
                return String.format("%s %s", this.getStreetNumber(), this.getStreetName());
            else
                return String.format("%s %s, %s", this.getStreetNumber(), this.getStreetName(), this.getApartmentNumber());
        }

        public String getAddress2() {
            return String.format("%s, %s %s", this.getCity(), this.getProvinceCode(), this.getPostalCode());
        }

        public String getStreetNumber() {
            return streetNumber;
        }

        public void setStreetNumber(String streetNumber) {
            this.streetNumber = streetNumber;
        }

        public String getStreetName() {
            return streetName;
        }

        public void setStreetName(String streetName) {
            this.streetName = streetName;
        }

        public String getApartmentNumber() {
            return apartmentNumber;
        }

        public void setApartmentNumber(String apartmentNumber) {
            this.apartmentNumber = apartmentNumber;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(String provinceCode) {
            this.provinceCode = provinceCode;
        }

        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }
    }

    // Data end
}
