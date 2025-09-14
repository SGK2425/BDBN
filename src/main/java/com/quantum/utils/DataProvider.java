package com.quantum.utils;

import com.google.common.base.Joiner;
import com.jayway.jsonpath.JsonPath;
import com.quantum.listeners.ProxyListener;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import okhttp3.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.Assert;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.testng.Assert.assertNotEquals;

public class DataProvider {

    private static final String folderName = "data";
    //private static final String dataPath = "/data/"; // should work for both unix and win
    private static String dataFileName = "";
    private static final String modulePath = System.getProperty("user.dir");
    private static final String PERFECTO_BASE = "https://bmo-qaed.app.perfectomobile.com";
    private static final String PERFECTO_ENDPOINT = "/repository/api/v1/artifacts/artifact?artifactLocator=";
    private static String PERFECTO_ARTIFACT = "PUBLIC:BDBN/AutomationData/" + dataFileName;
    private static final int BUFFER_SIZE = 4096;
    private static final List<String> excludedFromUserData; // sheets excluded from user data generation
    private static String dataLoad = "";
    private static String statsData = "";
    private static final String chatBot = "chatBot";
    private static final String env = AutomationData.Environments.getSITEnv();
    private static final String[] sheetsToExclude = {"config", "CI-Tags", chatBot};


    static {
        List<String> tempList = Arrays.asList(sheetsToExclude);
        excludedFromUserData = Collections.unmodifiableList(tempList);
    }

    private ConcurrentHashMap jsonData;
    private List<List<String>> userGroupsForSameUser; //synchronized


    public static void main(String[] args) throws Exception {
        DataProvider dp = new DataProvider();
        dp.generateData();
    }

    public static int lastDataRowNumber(Sheet sheet) {
        int lastRowIndex = -1;
        int trueLastRow = 0;
        if (sheet.getPhysicalNumberOfRows() > 0) {
            lastRowIndex = sheet.getLastRowNum();

            // start from end of spreadsheet until a row is having data
            for (trueLastRow = lastRowIndex; trueLastRow >= 0; trueLastRow--) {
                Row row = sheet.getRow(trueLastRow);
                if (row != null) {
                    break;
                }
            }
        }
        return trueLastRow + 1;
    }

    public void generateData() throws Exception {
        Logger.logAction(" ------> DATA PROVIDER CLEANUP PROCESS AND NEW DATA CREATION was initiated ! ");
        File directory = new File(getDataPath());
        if (!directory.exists()) {
            directory.mkdir();
        } else {
            this.cleanUp();
        }
        try {
            setPerfectoArtifactFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.downloadFile();
        String statsDataParam = System.getProperty("statsData");
        statsData = !((statsDataParam == null) || statsDataParam.isBlank()) ? "true" : "false";

        // determine if it is a data load or not by checking config sheet in excel file abd setup this value
        dataLoad = isSheetPresent(sheetsToExclude[0]) ? "true" : "false";
        System.setProperty("dataLoad", dataLoad);
        String message = dataLoad.equals("true")
                ? " ------> DATA PROVIDER Determined that this is a DATA LOAD process ! "
                : " ------> DATA PROVIDER Determined that this is a TEST process ! ";
        Logger.logAction(String.format("%s", message));

        if (statsData.equals("true")) {
            //SonarQubeAPI sonarQubeAPI = new SonarQubeAPI();
            //sonarQubeAPI.readExcelFileSonarQube("Unit Testing - SonarQube");
        } else {
            this.readExcelFile();
        }
        if (dataLoad.equals("true") && !statsData.equals("true")) {
            jsonData = this.jsonFactoryDataLoad();
        } else {
            jsonData = this.jsonFactory();
            userGroupsForSameUser = this.getSameUserGroups();
        }
    }

    public static String getDataFileName() {
        return dataFileName;
    }

    // ************************************* CleanUp section**************************************************************
    private void cleanUp() {

        String deletionPath = getDataPath();
        File folder = new File(deletionPath);

        // get files in Folder
        try {
            for (File f : folder.listFiles()) {
                if (f.getName().endsWith("json") || f.getName().endsWith("xlsx")) {
                    String fileName = f.getName();
                    boolean success = f.delete();
                    if (success) {
                        Logger.logWarning(String.format("File  %s/%s  was deleted", deletionPath, fileName));
                    }
                }
            }
        } catch (Exception e) {
            Logger.logWarning("Error when deleting files" + e.getMessage());
        }
    }

    // ************************************* Processing Excel File section**************************************************************
    private void readExcelFile() {

        JSONObject jsonObj = null;
        JSONObject data = null;
        JSONObject dataCollection = null;
        Row row = null;
        Cell cell = null;

        try {
            FileInputStream file = new FileInputStream(new File(Joiner.on(File.separator).join(getDataPath(), dataFileName)));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet loginSheet = workbook.getSheetAt(0); // login sheet
            Map<String, Integer> headerLogin = this.getHeaderNameMap(loginSheet);
            int lastRowNum = this.lastDataRowNumber(loginSheet);
            int numberOfSheets = workbook.getNumberOfSheets();

            // generate config file
            if (!dataLoad.equals("true")) {
                for (int configIndex = 0; configIndex < numberOfSheets; configIndex++) {
                    XSSFSheet currentSheet = workbook.getSheetAt(configIndex);
                    // Generating JSON only for 'config' sheet
                    if (currentSheet.getSheetName().equals(sheetsToExclude[0])) {
//                    generateJsonConfig(currentSheet);
                        generateJsonConfigENV(currentSheet);
                    }
                }
            }

            // parse again to generate json files
            for (int i = 1; i < lastRowNum; i++) {
                row = loginSheet.getRow(i);
                data = new JSONObject();
                dataCollection = new JSONObject();
                jsonObj = new JSONObject();
                String id;
                try {
                    id = row.getCell(0).getStringCellValue(); // save id for each row in login
                } catch (Exception ex) {
                    Logger.logWarning(String.format("Issue with sheet '%s', some rows do not have values or are null", loginSheet.getSheetName()));
                    break;
                }

                //Map columnNames and indexes for it
                for (Map.Entry<String, Integer> colMap : headerLogin.entrySet()) {
                    cell = row.getCell(colMap.getValue());//index of column from headerLogin Map by passing column name
                    if (cell != null) {
                        if (cellToString(cell) != null) {
                            data.put(colMap.getKey(), cellToString(cell));//add data for header into json
                        }
                    }
                }
                dataCollection.put(loginSheet.getSheetName(), data); // collect login info

                //parse rest of sheets for same id
                for (int shtIndex = 1; shtIndex < numberOfSheets; shtIndex++) {
                    // get header for new sheet
                    XSSFSheet currentSheet = workbook.getSheetAt(shtIndex);
                    if (!excludedFromUserData.contains(currentSheet.getSheetName())) {
                        // re-init data collectors
                        data = new JSONObject();
                        Map<String, Integer> sheetHeader = this.getHeaderNameMap(currentSheet);
                        for (Map.Entry<String, Integer> currentSheetColMap : sheetHeader.entrySet()) {
                            if (!currentSheetColMap.getKey().equalsIgnoreCase("id")) {
                                List<String> valuesForId = this.getStringValuesForId(id, currentSheet, currentSheetColMap.getValue());
                                valuesForId = filterOutNulls(valuesForId);
                                if (valuesForId.size() == 1) {
                                    data.put(currentSheetColMap.getKey(), valuesForId.get(0));
                                } else {
                                    if (valuesForId.size() > 1) {
                                        data.put(currentSheetColMap.getKey(), valuesForId);
                                    }
                                }
                            }
                        }
                        dataCollection.put(currentSheet.getSheetName(), data);
                    } // end if
                } // end for
                // add all data collected in final json
                jsonObj.put(id, dataCollection);
                // write json file to disk
                FileWriter fileJson = new FileWriter(Joiner.on(File.separator).join(getDataPath(), id + ".json"));
                fileJson.write(jsonObj.toJSONString());
                fileJson.flush();
                Logger.logComment(String.format("File  %s  was created ", Joiner.on(File.separator).join(getDataPath(), id + ".json")));
            }
            file.close();
            this.generateChatBotJson();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Generate Custom json file from the Automation Data sheet
     * Excel sheet has some merged Cells so Logic to add the data of merged cell once has been implemented
     * First column for each row is Key to Json
     */
    public void generateChatBotJson() {
        try {
            FileInputStream file = new FileInputStream(Joiner.on(File.separator).join(getDataPath(), dataFileName));
            XSSFWorkbook workbook = new XSSFWorkbook(file);
            XSSFSheet chatBotSheet = workbook.getSheet(chatBot);
            int lastRowNum = chatBotSheet.getLastRowNum();
            JSONObject jsonObj = new JSONObject();
            JSONObject data;
            int rowNum = 1;
            //Iterate over all the rows to check if they have merged regions
            HashMap<Integer, String> regionMap = getMapMergedCells(chatBotSheet);
            while (rowNum < lastRowNum + 1) {
                Row row = chatBotSheet.getRow(rowNum);
                int lastColumn = row.getLastCellNum();
                int rowInRegion = 1;
                String header = "";
                data = new JSONObject();
                Integer mergedCellIndexForRow = getIndexIfCellIsInMergedCells(chatBotSheet, rowNum, 0, regionMap);
                //These are rows that have no merged content or single rows
                if (mergedCellIndexForRow == null) {
                    for (int columnNum = 0; columnNum < lastColumn; columnNum++) {
                        if (columnNum == 0) {
                            //Intent of the json is created at this line
                            header = chatBotSheet.getRow(rowNum).getCell(columnNum).getStringCellValue();
                        } else if (columnNum == lastColumn - 1 || columnNum == lastColumn - 2) {
                            data.put((chatBotSheet.getRow(0).getCell(columnNum).getStringCellValue() + "-" + "0"), chatBotSheet.getRow(rowNum).getCell(columnNum).getStringCellValue());
                        } else {
                            data.put(chatBotSheet.getRow(0).getCell(columnNum).getStringCellValue(), chatBotSheet.getRow(rowNum).getCell(columnNum).getStringCellValue());
                        }
                    }
                } else {
                    //These are rows that have merged content
                    //Iterate over all the columns in the row to check for merged region
                    for (int columnNum = 0; columnNum < lastColumn; columnNum++) {
                        //Index of the merged Region is found out based on current row and column we are at
                        Integer mergedCellIndex = getIndexIfCellIsInMergedCells(chatBotSheet, rowNum, columnNum, regionMap);
                        if (mergedCellIndex != null) {
                            rowInRegion = getRowsInRegion(chatBotSheet, rowNum, columnNum, mergedCellIndex);
                            if (columnNum == 0) {
                                //Intent of the json is created at this line
                                header = readContentFromMergedCells(chatBotSheet, chatBotSheet.getMergedRegion(mergedCellIndex));
                            } else {
                                //Read the content of the merged Region
                                data.put(chatBotSheet.getRow(0).getCell(columnNum).getStringCellValue(), readContentFromMergedCells(chatBotSheet, chatBotSheet.getMergedRegion(mergedCellIndex)));
                            }
                        } else {
                            int nameIndex = 0;
                            for (int j = rowNum; j < (rowNum + rowInRegion); j++) {
                                data.put((chatBotSheet.getRow(0).getCell(columnNum).getStringCellValue() + "-" + nameIndex), chatBotSheet.getRow(j).getCell(columnNum).getStringCellValue());
                                nameIndex++;
                            }
                        }
                    }
                }
                //Adding values to the json Object
                jsonObj.put(header, data);
                rowNum = rowNum + rowInRegion;
            }
            Logger.logComment(String.format("Number of Intents added as Json Node : '%s'",jsonObj.size()));
            // Write json file to disk
            FileWriter fileJson = new FileWriter(Joiner.on(File.separator).join(getDataPath(), "chatBot.json"), StandardCharsets.UTF_8);
            fileJson.write(jsonObj.toJSONString());
            fileJson.flush();
            Logger.logComment(String.format("File  %s  was created", Joiner.on(File.separator).join(getDataPath(), "chatBot.json")));
        } catch (Exception e) {
            Logger.logWarning(e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Parse the Custom json file for chatBot
     *
     * @param jsonKey - Key for which json File needs to be read
     * @return Map - of all the values for the Key
     */
    public static Map<String, String> getChatBotJsonValMap(String jsonKey) throws IOException {
        String json;
        File file = new File(Joiner.on(File.separator).join(getDataPath(), "chatBot.json"));
        json = new String(Files.readAllBytes(file.toPath()));
        return JsonPath.read(json, "$." + jsonKey);
    }

    private List<String> getStringValuesForId(String searchedId, Sheet sheet, int colIndex) {
        List<String> colValForId = new ArrayList<String>();
        int firstRowNum = sheet.getFirstRowNum();
        int lastRowNum = this.lastDataRowNumber(sheet);

        try {
            if (lastRowNum >= 2) {
                for (int i = firstRowNum; i < lastRowNum; i++) {
                    Row row = sheet.getRow(i);
                    if (row != null) {
                        Cell cell = row.getCell(0, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
                        if (cell != null) {
                            if (!isCellEmpty((XSSFCell) cell)) {
                                String id = cellToString(cell);
                                if (searchedId.equals(id)) {
                                    if (sheet.getRow(i).getCell(colIndex) != null) {
                                        colValForId.add(cellToString(sheet.getRow(i).getCell(colIndex)));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.logWarning("Exception in getStringValuesForId " + e);
        }
        return colValForId;
    }

    public static boolean isCellEmpty(final XSSFCell cell) {
        if (cell == null) {
            return true;
        }

        if (cell.getCellType() == CellType.BLANK) {
            return true;
        }

        if (cell.getCellType() == CellType.STRING && cell.getStringCellValue().trim().isEmpty()) {
            return true;
        }

        return false;
    }

    public static Map<String, Integer> getHeaderNameMap(Sheet sheet) {

        int colNum = lastDataColNumber(sheet);
        Map<String, Integer> headerMapByName = null;

        try {
            /* header data for column names and index */
            headerMapByName = new HashMap<String, Integer>();
            if (sheet.getRow(0).cellIterator().hasNext()) {
                for (int j = 0; j < colNum; j++) {
                    headerMapByName.put(sheet.getRow(0).getCell(j).getStringCellValue(), j);
                }
            }
        } catch (Exception e) {
            Logger.logWarning("Exception in getHeaderNameMap" + e.getMessage());
        }
        return headerMapByName;
    }

    private static String cellToString(Cell cell) {
        String cellString = null;
        if (cell != null) {
            switch (cell.getCellType()) {
                case STRING:
                    cellString = cell.getStringCellValue();
                    break;
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(cell)) {
                        cellString = String.valueOf(cell.getDateCellValue());
                    } else {
                        cellString = String.valueOf(cell.getNumericCellValue());
                    }
                    break;
                case BOOLEAN:
                    cellString = String.valueOf(cell.getBooleanCellValue());
                    break;
                case FORMULA:
                    cellString = String.valueOf(cell.getCellFormula());
                    break;
            }
        }

        return cellString;
    }


    private static int lastDataColNumber(Sheet sheet) {
        int lastColIndex = -1;
        int trueLastCol = 0;
        if (sheet.getPhysicalNumberOfRows() > 0) {
            lastColIndex = sheet.getRow(0).getLastCellNum();

            // start from end of spreadsheet in right side until a cell/coll is having data
            for (trueLastCol = lastColIndex; trueLastCol >= 0; trueLastCol--) {
                Cell cell = sheet.getRow(0).getCell(trueLastCol);
                if (cell != null) {
                    break;
                }
            }
        }
        return trueLastCol + 1;
    }

    private void parseJSON(File file) {
        //JSON parser object to parse read file
        JSONParser jsonParser = new JSONParser();

        try {
            FileReader reader = new FileReader(file);
            //Read JSON file
            Object obj = jsonParser.parse(reader);
            JSONObject userJson = (JSONObject) obj;
            String str = userJson.toJSONString();
            Logger.logComment(str);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    private static List<String> filterOutNulls(List<String> listString) {
        List<String> filteredList = listString
                .stream()
                .filter(s -> s != null)
                .collect(Collectors.toList());
        return filteredList;
    }

    private void generateJsonConfig(Sheet sheet) {
        JSONObject jsonObj = null;
        JSONObject data = new JSONObject();
        Row row = null;
        Cell cell = null;
        FileWriter fileJson = null;
        String sheetName = sheet.getSheetName();

        try {
            int lastRowNum = this.lastDataRowNumber(sheet);
            for (int i = 1; i < lastRowNum; i++) {
                row = sheet.getRow(i);
                jsonObj = new JSONObject();
                int keyColIndex = 0;
                int valueColIndex = 1;
                if (row.getCell(keyColIndex) != null && row.getCell(valueColIndex) != null) {
                    data.put(cellToString(row.getCell(keyColIndex)), cellToString(row.getCell(valueColIndex)));//add data for header into json
                }
            }
            // add all data collected in final json
            jsonObj.put(sheetName, data);
            // write json file to disk
            fileJson = new FileWriter(Joiner.on(File.separator).join(getDataPath(), sheetName + ".json"));
            fileJson.write(jsonObj.toJSONString());
            fileJson.flush();
            Logger.logAction(String.format("File  %s  was created ", Joiner.on(File.separator).join(getDataPath(), sheetName + ".json")));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void generateJsonConfigENV(Sheet sheet) {
        JSONObject jsonObj = null;
        JSONObject data = null;
        Row row = null;
        FileWriter fileJson = null;
        String sheetName = sheet.getSheetName();
        int lastRowNum = this.lastDataRowNumber(sheet);
        HashMap<String, JSONObject> envData = new HashMap<>();
        int keyEnvIndex = 2;
        int keyColIndex = 0;
        int valueColIndex = 1;

        for (int i = 1; i < lastRowNum; i++) {
            row = sheet.getRow(i);
            if (!envData.containsKey(cellToString(row.getCell(keyEnvIndex)))) {
                envData.put(cellToString(row.getCell(keyEnvIndex)), new JSONObject());
            }
        }

        try {
            for (int i = 1; i < lastRowNum; i++) {
                row = sheet.getRow(i);
                if (row.getCell(keyColIndex) != null && row.getCell(valueColIndex) != null && row.getCell(keyEnvIndex) != null) {
                    data = envData.get(cellToString(row.getCell(keyEnvIndex)));
                    data.put(cellToString(row.getCell(keyColIndex)), cellToString(row.getCell(valueColIndex)));//add data for header into json
                    envData.replace(cellToString(row.getCell(keyEnvIndex)), data);
                }
            }
            // add all data collected in final json
            for (Map.Entry<String, JSONObject> env : envData.entrySet()) {
                jsonObj = new JSONObject();
                jsonObj.put(sheetName, env.getValue());
                // write json file to disk
                fileJson = new FileWriter(Joiner.on(File.separator).join(getDataPath(), env.getKey() + ".json"));
                fileJson.write(jsonObj.toJSONString());
                fileJson.flush();
                Logger.logComment(String.format("File  %s  was created ", Joiner.on(File.separator).join(getDataPath(), env.getKey() + ".json")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setPerfectoArtifactFile() throws Exception {
        String scope = "";
        if (getCustomDataProvider().length == 2) {
            //Custom data is in form <datafolder>/<datasheet> and omitting scope. Default scope is "PUBLIC"
            scope = "PUBLIC";
        } else if (getCustomDataProvider().length == 3) {
            //Custom data is in form <datafolder>/<datasheet>/<scope>
            scope = getCustomDataProvider()[2];  //PUBLIC, PRIVATE, etc.
        } else {
            //Custom data was not provided, so do not update PERFECTO_ARTIFACT (use default)
            return;
        }
        String perfectoFolder = getCustomDataProvider()[0];
        dataFileName = getCustomDataProvider()[1];

        if (perfectoFolder.length() == 0) {
            //Perfecto folder was provided but is empty so only set scope an data file name
            PERFECTO_ARTIFACT = scope + ":" + dataFileName;
        } else {
            //perfecto folder, data filename was provided (and optionally scope) so change URL considering those.
            PERFECTO_ARTIFACT = scope + ":" + perfectoFolder + "/" + dataFileName;
        }
        Logger.logComment(String.format("Perfecto Artifact URL is CUSTOM: %s", PERFECTO_ARTIFACT));
    }

    /**
     * Returns perfectoFolder,dataFileName parameters for retrieving a custom data sheet
     *
     * @return String array of length 2: perfectoFolder,dataFileName; if perfectFolder is empty, returns /datafilename
     */
    public static String[] getCustomDataProvider() throws Exception {
        String customDataSheet = System.getProperty("customDataSheet");
        String[] dataParams = {};
        if (customDataSheet == null || customDataSheet.equals("")) {
            //this customDataSheet parameter was either not mentioned in mvn params or is empty so return empty params
            // default data sheet will be chosen
            return dataParams;
        } else {
            //get each parameter values from customDataSheet - split by /
            String[] data = customDataSheet.split("/");
            if (data.length == 1) {
                //only datafile was provided, set a default empty value for data folder
                String[] retData = new String[2];
                retData[0] = "";
                retData[1] = data[0];
                return retData;
            }
            if (data.length == 2 || data.length == 3) {
                //if data length is 2 means both data folder and data file name were provided (return both)
                //if data length is 3 means both data folder, data file name and scope were provided (return 3)
                return data;
            } else {
                throw new Exception("Usage: -DcustomDataSheet=<foldername>/<data sheet name.xlsx> OR -DcustomDataSheet=<data sheet name.xlsx> OR -DcustomDataSheet=<foldername>/<data sheet name.xlsx>/<scope>, scope: PUBLIC,PRIVATE,GROUP");
            }
        }
    }

    /**
     * Setups up QA proxy and connects to a urlPath.
     *
     * @param urlPath URL to connected to via proxy
     * @return Response object.
     */
    public static Response connectToPerfectoWithQAProxy(String urlPath) {
        // Proxy details in ProxyListener
        Authenticator proxyAuthenticator = new Authenticator() {
            public Request authenticate(Route route, Response response) throws IOException {
                String credential = Credentials.basic(ProxyListener.proxyDomain + "\\" + ProxyListener.proxyUser, ProxyListener.proxyPassword);
                return response.request().newBuilder().header("Proxy-Authorization", credential).build();
            }
        };
        okhttp3.OkHttpClient.Builder client = new okhttp3.OkHttpClient.Builder()
                .connectTimeout(60, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(ProxyListener.proxyHostProd, ProxyListener.proxyPortProd)))
                .proxyAuthenticator(proxyAuthenticator);
        okhttp3.OkHttpClient okHttpClient = client.build();
        URL url = null;
        try {
            url = new URL(urlPath);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            Logger.logWarning("URL was not correct or could not be initialized in Proxy connection.");
            Assert.fail();
        }

        String token = System.getProperty("token");
        Request request = new Request.Builder()
                .url(url)
                .addHeader("accept", "application/json, text/plain, */*")
                .addHeader("Perfecto-Authorization", token)
                .get()
                .build();

        Response response = null;

        try {
            response = okHttpClient.newCall(request).execute();
        } catch (IOException e) {
            e.printStackTrace();
            Logger.logWarning(String.format("Request failed to url: %s", urlPath));
            Assert.fail();
        }
        return response;
    }

    // ************************************* Perfecto Downloader section**************************************************************
    private void downloadFile() {
        String token = System.getProperty("token");
        try {
            Response response = connectToPerfectoWithQAProxy(PERFECTO_BASE + PERFECTO_ENDPOINT + PERFECTO_ARTIFACT);
            if (response.isSuccessful()) {
                Logger.logAction(String.format("Downloading File %s from %s locally to path %s", dataFileName, PERFECTO_BASE, getDataPath()));

                InputStream in = response.body().byteStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                String dataFile = Joiner.on(File.separator).join(getDataPath(), dataFileName);
                final FileOutputStream outputStream = new FileOutputStream(dataFile);

                int bytesRead = -1;
                byte[] buffer = new byte[BUFFER_SIZE];
                while ((bytesRead = in.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
                reader.readLine();
                outputStream.close();
                in.close();
            } else {
                Logger.logWarning(String.format("Response code is not the one expected. Received %s", response.code()));
            }
        } catch (Exception e) {
            Logger.logWarning(String.format("Error when connection to %s", PERFECTO_BASE));
            e.printStackTrace();
        }
        Logger.logAction(String.format("Download Completed"));
    }

    // *************************************  JSON factory section**************************************************************

    private ConcurrentHashMap<String, JSONObject> jsonFactory() {

        ConcurrentHashMap<String, JSONObject> jsonFactory = new ConcurrentHashMap<>();
        File jsonConfigFile = new File(Joiner.on(File.separator).join(getDataPath(), env + ".json"));
        //File jsonConfigFile = new File(modulePath + dataPath + env + ".json");
        JSONObject config = (JSONObject) (this.getJsonFromFile(jsonConfigFile)).get("config");
        Set<String> setConfig = config.keySet();

        for (String key : setConfig) {
            String fileUser = (String) config.get(key);
            try {
                File jsonUser = new File(Joiner.on(File.separator).join(getDataPath(), fileUser + ".json"));
                jsonFactory.put(key, (JSONObject) (this.getJsonFromFile(jsonUser)).get(fileUser));
                assertNotEquals((JSONObject) (this.getJsonFromFile(jsonUser)).get(fileUser), null, "json object doesn't match");
            } catch (Exception e) {
                Logger.logWarning(String.format("ERROR --> Unable to find user '%s'. PLEASE ENSURE DATASHEET HAS THIS USER. \n Scripts needing this user will fail or skipped.", fileUser));
                e.printStackTrace();
            }

        }
        return jsonFactory;
    }

    private ConcurrentHashMap<String, JSONObject> jsonFactoryDataLoad() {

        JSONObject jsonFactory = new JSONObject();
        ConcurrentHashMap<String, JSONObject> jsonFactoryForTag = new ConcurrentHashMap<>();
        String loadTag = System.getProperty("tags");
        List<Path> fileList = getJsonFilesFromDataFolder();

        for (Path key : fileList) {
            String[] brokenPath = key.toString().split(Pattern.quote(File.separator));
            String fileUser = brokenPath[brokenPath.length - 1];
            String jsonUser = fileUser.split("\\.")[0];
            try {
                File jsonUserFile = new File(key.toString());
                jsonFactory.put(jsonUser, (JSONObject) (this.getJsonFromFile(jsonUserFile)).get(jsonUser));
                assertNotEquals((JSONObject) (this.getJsonFromFile(jsonUserFile)).get(jsonUser), null, "json object doesn't match");
            } catch (Exception e) {
                Logger.logWarning(String.format("ERROR --> Unable to find user '%s'. PLEASE ENSURE DATASHEET HAS THIS USER. \n Scripts needing this user will fail or skipped.", fileUser));
                e.printStackTrace();
            }
        }
        jsonFactoryForTag.put(loadTag, jsonFactory);
        return jsonFactoryForTag;
    }

    private JSONObject getJsonFromFile(File file) {
        JSONParser jsonParser = new JSONParser();
        JSONObject userJson = null;
        try {
            FileReader reader = new FileReader(file);
            //Read JSON file
            Object obj = jsonParser.parse(reader);
            userJson = (JSONObject) obj;

        } catch (FileNotFoundException e) {
            Logger.logWarning(String.format("Cannot find file : %s", file));
            e.printStackTrace();
        } catch (IOException e) {
            Logger.logWarning(String.format("Error when reading file : %s", file));
            e.printStackTrace();
        } catch (ParseException e) {
            Logger.logWarning(String.format("Error when parsing file : %s", file));
            e.printStackTrace();
        }
        return (userJson);
    }

    private List<List<String>> getSameUserGroups() {

        List<List<String>> sameUserGroups = Collections.synchronizedList(new ArrayList<>());
        HashMap<String, List<String>> userGroupsMapping = new HashMap<String, List<String>>();

        File jsonConfigFile = new File(Joiner.on(File.separator).join(getDataPath(), env + ".json"));
        JSONObject config = (JSONObject) (this.getJsonFromFile(jsonConfigFile)).get("config");
        Set<String> setConfig = config.keySet();
        Iterator<String> configIterator = setConfig.iterator();

        while (configIterator.hasNext()) {
            String key = configIterator.next();
            //swap value to key and build groups/tags for same user where user become key for userGroupsMapping
            if (!userGroupsMapping.containsKey(config.get(key))) {
                List<String> sameUser = Collections.synchronizedList(new ArrayList<>());
                sameUser.add(key);
                userGroupsMapping.put((String) config.get(key), sameUser);
            } else {
                List<String> existingGroups = userGroupsMapping.get(config.get(key));
                existingGroups.add(key);
                userGroupsMapping.put((String) config.get(key), existingGroups);
            }
        }
        Set<String> setUsersGroups = userGroupsMapping.keySet();
        Iterator<String> usersGroupsIterator = setUsersGroups.iterator();

        while (usersGroupsIterator.hasNext()) {
            sameUserGroups.add(userGroupsMapping.get(usersGroupsIterator.next()));
        }
        return sameUserGroups;
    }

    public ConcurrentHashMap getJsonData() {
        return jsonData;
    }

    public List<List<String>> getUserGroupsForSameUser() {
        return userGroupsForSameUser;
    }

    public static String getDataPath() {
        return Joiner.on(File.separator).join(modulePath, folderName);
    }

    /**
     * To get the instance of the entire Datasheet
     *
     * @return XSSFWorkbook
     * @throws Exception
     */
    public static XSSFWorkbook getDataWorkbook() throws Exception {
        FileInputStream file = new FileInputStream(Joiner.on(File.separator).join(getDataPath(), dataFileName));
        return new XSSFWorkbook(file);
    }

    /**
     * Method to get all login cards from sheet
     *
     * @return
     * @throws Exception
     * @paramter takes Integer as column index.
     */
    public HashMap<String, String> getAllLoginCardsFromSheet(int column) throws Exception {
        Logger.logAction("GET LIST OF ALL CARDS from " + dataFileName);
        HashMap<String, String> cardsList = new HashMap<>();

        XSSFWorkbook workbook = getDataWorkbook();
        XSSFSheet loginSheet = workbook.getSheetAt(0);
        Logger.logComment(loginSheet.getSheetName());
        int totalRows = loginSheet.getLastRowNum();
        for (int i = 1; i <= totalRows; i++) {
            XSSFRow row = loginSheet.getRow(i);
            Boolean flag = true;
            try {
                String ignore = row.getCell(column).toString();
                flag = false;
            } catch (NullPointerException e) {
                Logger.logWarning("Card is ignored with flag Y");
            }

            String card = row.getCell(1).toString();
            String pass = row.getCell(2).toString();
            if (flag && card != "") {
                if (card.trim().length() == 16)
                    cardsList.put(card, pass);
                else
                    throw new Exception(String.format("Card length is more than 16 '%s'", card));
            } else {
                Logger.logComment(String.format("%s ignored with flag %s", card, flag));
            }
        }
        return cardsList;
    }

    private static List<Path> getJsonFilesFromDataFolder() {
        List<Path> result = null;
        try (Stream<Path> walk = Files.walk(Paths.get(getDataPath()))) {
            result = walk
                    .filter(Files::isRegularFile)   // is a file
                    .filter(p -> p.getFileName().toString().endsWith(".json"))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }

    private Boolean isSheetPresent(String searchedSheet) throws Exception {

        try {
            XSSFWorkbook workbook = getDataWorkbook();
            int numberOfSheets = workbook.getNumberOfSheets();
            for (int configIndex = 0; configIndex < numberOfSheets; configIndex++) {
                XSSFSheet currentSheet = workbook.getSheetAt(configIndex);
                if (currentSheet.getSheetName().equals(searchedSheet)) {
                    return false;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return true;
    }

    /**
     * export 2D Array list to excel
     *
     * @param Data
     * @param sheetName
     * @param fileLocation
     * @throws IOException
     */
    public void export2DArrayListToExcel(List<List<String>> Data, String sheetName, String fileLocation) throws IOException {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet(sheetName);
        int rowNum = 0;
        for (List<String> rowData : Data) {
            Row row = sheet.createRow(rowNum++);
            int colNum = 0;
            for (String data : rowData) {
                Cell cell = row.createCell(colNum++);
                cell.setCellValue(data);
            }
        }
        FileOutputStream outputStream = new FileOutputStream(fileLocation);
        workbook.write(outputStream);
        workbook.close();

    }

    /**
     * get Index if Cell in the Merged Region
     *
     * @param sheet - Sheet
     * @param row - Row
     * @param column - Column
     */
    private static Integer getIndexIfCellIsInMergedCells(Sheet sheet, int row, int column, HashMap<Integer, String> regionMap) {
        if (regionMap.containsKey(row)) {
            String[] regionArr = regionMap.get(row).split(";");
            for (int i = 0; i < regionArr.length; i++) {
                CellRangeAddress mergedCell = sheet.getMergedRegion(Integer.parseInt(regionArr[i]));
                if (mergedCell.isInRange(row, column)) {
                    return Integer.parseInt(regionArr[i]);
                }
            }
        }
        return null;
    }

    /**
     * get Rows in the Merged Region
     *
     * @param sheet - Sheet
     * @param row - Row
     * @param column - Column
     */
    private static Integer getRowsInRegion(Sheet sheet, int row, int column, int mergedRegionIndex) {
        CellRangeAddress mergedCell = sheet.getMergedRegion(mergedRegionIndex);
        if (mergedCell.isInRange(row, column)) {
            return (sheet.getMergedRegion(mergedRegionIndex).getLastRow() - sheet.getMergedRegion(mergedRegionIndex).getFirstRow()) + 1;
        }
        return null;
    }

    /**
     * get Content from Merged Cell
     *
     * @param sheet - Current Sheet
     * @param mergedCells - Merged Cell Address
     */
    private static String readContentFromMergedCells(Sheet sheet, CellRangeAddress mergedCells) {
        return sheet.getRow(mergedCells.getFirstRow()).getCell(mergedCells.getFirstColumn()).getStringCellValue();
    }

    /**
     * get Map of Merged Cell for each row
     *
     * @param sheet - Current Sheet to iterate over
     */
    private static HashMap<Integer, String> getMapMergedCells(Sheet sheet) {
        HashMap<Integer, String> testMap = new HashMap<>();
        List<CellRangeAddress> mergedRegionList = sheet.getMergedRegions();
        for (int row = 1; row < sheet.getLastRowNum(); row++) {
            int count = 0;
            for (CellRangeAddress mergedCell : mergedRegionList) {
                if (mergedCell.containsRow(row)) {
                    if (testMap.containsKey(row)) {
                        testMap.put(row, testMap.get(row) + ";" + count);
                    } else {
                        testMap.put(row, String.valueOf(count));
                    }
                }
                count++;
            }
        }
        return testMap;
    }
}
