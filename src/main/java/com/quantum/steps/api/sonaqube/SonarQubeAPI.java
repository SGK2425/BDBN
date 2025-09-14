/*
  Created on Aug 4th - to hit SonarQube API to collect metrics
 */
package com.quantum.steps.api.sonaqube;

import com.google.common.base.Joiner;
import com.qmetry.qaf.automation.core.ConfigurationManager;
import com.qmetry.qaf.automation.step.QAFTestStep;
import com.quantum.steps.Logger;
import com.quantum.steps.api.API_Base;
import com.quantum.utils.DataProvider;
import cucumber.api.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;
import org.json.simple.JSONObject;

import java.awt.Color;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import static io.restassured.RestAssured.given;

public class SonarQubeAPI extends API_Base {

    private static String jwtSession = null;
    private static String xsrfTOKEN = null;
    private static int linkCounter = 0;
    private static XSSFWorkbook metricsWorkbook;
    private static XSSFWorkbook outputWorkBook;
    private static XSSFSheet sheet;
    private static XSSFSheet sheetNew;
    private static String[] links;

    /**
     * Example method to hit SonarQube API for login
     * @param username String
     * @param password String
     * @throws Exception throws error
     */
    private static void loginSonarQube(String username, String password) throws Exception {
        Response response;
        RestAssured.useRelaxedHTTPSValidation();
        RequestSpecification request = given();

        String url = "https://sonarqube.bmogc.net/api/authentication/login";
        Logger.logComment(url);
        JSONObject body = new JSONObject();
        body.put("login",username);
        body.put("password",password);
        request.contentType(ContentType.URLENC);
        request.header("Accept","application/json");
        request.header("Host","sonarqube.bmogc.net");
        request.header("Origin","https://sonarqube.bmogc.net");
        request.header("Accept-Encoding","gzip, deflate, br");
        request.header("Connection","keep-alive");
        request.header("Cache-Control","no-cache");

        request.formParams(body);

        response = sendRequest(request, Method.POST, url, false);
        Logger.logComment("StatusCode: " + response.getStatusCode());
        response.prettyPrint();
        xsrfTOKEN = response.getCookie("XSRF-TOKEN");
        jwtSession = response.getCookie("JWT-SESSION");
    }

    /**
     * Example method to hit project_branches Date APIn and return BuildDate
     * @param componentId the project space
     * @return String BuildDate
     * @throws Exception throws Exception
     */
    private static String getBuildDate(String componentId) throws Exception {

        Response response;

        RequestSpecification request = getRequestHeader();

        // URL for SonarQube getBuildDate
        String url = String.format("https://sonarqube.bmogc.net/api/project_branches/list?project=%s",componentId);
        Logger.logComment(url);

        // Cookies needed to authenticate request
        request.cookies("JWT-SESSION", jwtSession);
        request.cookies("XSRF-TOKEN", xsrfTOKEN);
        request.params("project",componentId);

        response = sendRequest(request, Method.GET, url, false);
        Logger.logComment("StatusCode: " + response.getStatusCode());
        response.prettyPrint();

        Logger.logComment(String.format("Build Date: %s", response.jsonPath().getString("branches[0].analysisDate").split("T")[0]));

        return response.jsonPath().getString("branches[0].analysisDate").split("T")[0];

    }

    /**
     * Example method to hit SonarQube API and get metrics response
     * @param componentId the project space
     * @param metric metric to measure
     * @return response object
     * @throws Exception throws Exception
     */
    private static String getSonarQubeMeasure(String componentId, String metric) throws Exception {

        Response response;

        RequestSpecification request = getRequestHeader();

        // URL for SonarQube API metrics
        String url = String.format("https://sonarqube.bmogc.net/api/measures/component?component=%s&metricKeys=%s", componentId, metric);
        Logger.logComment(url);

        // Cookies needed to authenticate request
        request.cookies("JWT-SESSION", jwtSession);
        request.cookies("XSRF-TOKEN", xsrfTOKEN);

        response = sendRequest(request, Method.GET, url, false);
        Logger.logComment("StatusCode: " + response.getStatusCode());
        response.prettyPrint();

        // Example to get value of metric from response of API
        Logger.logComment(String.format("Metric: %s : %s", metric, response.jsonPath().getString("component.measures[0].value")));

        return response.jsonPath().getString("component.measures[0].value");
    }

    /**
     * Example - to get metrics from SonarQube
     *
     */
    @QAFTestStep
    @When("API - SonarQube : Get Metrics Measure - Example")
    public static void apiGetMetricsMeasure() throws Exception {
            Logger.logStep("API - SonarQube : Get Metrics Measure - Example");
            readExcelFileSonarQube("Unit Testing - SonarQube");
            String[] metrics = {"files", "ncloc", "lines_to_cover", "uncovered_lines", "conditions_to_cover","uncovered_conditions"};
            reportToExcelSonarQube(metrics);
    }

    public static void readExcelFileSonarQube(String sheetName) throws IOException {

        Row row;

        try {
            FileInputStream metricsFile = new FileInputStream(new File(Joiner.on(File.separator).join(DataProvider.getDataPath(), DataProvider.getDataFileName())));
            metricsWorkbook = new XSSFWorkbook(metricsFile);
            sheet = metricsWorkbook.getSheet(sheetName);
            outputWorkBook = new XSSFWorkbook();
            sheetNew = outputWorkBook.createSheet(sheetName);
            int lastRowNum = DataProvider.lastDataRowNumber(sheet);
            links = new String[lastRowNum];

            // parse again to generate json files
            for (int i = 1; i < lastRowNum; i++) {
                try {
                    row = sheet.getRow(i);

                    links[linkCounter] = row.getCell(2).toString().split("id=")[1];
                    Logger.logComment("LINK IS: "+links[linkCounter]);
                } catch (Exception ex) {
                    Logger.logWarning(String.format("Issue with sheet '%s', some rows do not have values or are null", sheet.getSheetName()));
                    links[linkCounter] = "Not available";
                }

                linkCounter += 1;

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void publishCloseWorkbook() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
        String filename = "EDFData"+timeStamp+".xlsx";
        String fileLocation = Joiner.on(File.separator).join(System.getProperty("user.dir"),filename);

        FileOutputStream fileOut = new FileOutputStream(new File(fileLocation));
        outputWorkBook.write(fileOut);
        outputWorkBook.close();
    }

    public static void reportToExcelSonarQube(String[] metrics) throws Exception {

        //setup header
       //formatting
        CellStyle headerStyle = outputWorkBook.createCellStyle();
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setFillForegroundColor(IndexedColors.BLUE_GREY.getIndex());
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);


        XSSFFont font = outputWorkBook.createFont();
        font.setFontName("Arial");
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        headerStyle.setFont(font);


        Row firstRow = sheetNew.createRow(0);
        Cell firstCol = firstRow.createCell(0);
        firstCol.setCellValue("Code Name");
        firstCol.setCellStyle(headerStyle);
        Cell secondCol = firstRow.createCell(1);
        secondCol.setCellValue("SonarQube URL");
        secondCol.setCellStyle(headerStyle);
        Cell thirdCol = firstRow.createCell(2);
        thirdCol.setCellValue("Build Date");
        thirdCol.setCellStyle(headerStyle);

        for (int i = 0; i< metrics.length; i++){
            Cell col = firstRow.createCell(i+3);
            col.setCellValue(metrics[i].toUpperCase());
            col.setCellStyle(headerStyle);
        }
        //header setup done

        //start data setup:

        //formatting
        CellStyle dataStyle = outputWorkBook.createCellStyle();
        dataStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        dataStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        //end formatting
        //data calls:
        loginSonarQube(ConfigurationManager.getBundle().getString("proxyUserName"),ConfigurationManager.getBundle().getString("proxyPassword"));
        for (int j = 0; j < links.length; j++) {
            int k = 0;
            Row row = sheet.getRow(j + 1);
            Row newRow = sheetNew.createRow(j + 1);
            try {

                //Name of component
                Cell cellName = newRow.createCell(0);
                cellName.setCellValue(row.getCell(1).toString());
                cellName.setCellStyle(dataStyle);

                //Component URL
                Cell cellURL = newRow.createCell(1);
                cellURL.setCellValue(row.getCell(2).toString());
                cellURL.setCellStyle(dataStyle);

                //Build Date
                Cell cellBuildDate = newRow.createCell(2);
                cellBuildDate.setCellValue(getBuildDate(links[j]));
                cellBuildDate.setCellStyle(dataStyle);

                //get all metrics data for row
                for (k = 0; k< metrics.length; k++) {
                    Cell celldata = newRow.createCell(k + 3);
                    celldata.setCellValue(Integer.parseInt(getSonarQubeMeasure(links[j], metrics[k])));
                    celldata.setCellStyle(dataStyle);
                }
            } catch (Exception ex){
                ex.printStackTrace();
                Logger.logWarning("ERROR in SonarQube data setup with row j: "+j+" and metric: "+metrics[k]);
            }
        }

        publishCloseWorkbook();
    }
}
