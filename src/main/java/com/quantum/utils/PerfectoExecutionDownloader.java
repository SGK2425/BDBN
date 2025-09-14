package com.quantum.utils;

import com.google.common.base.Joiner;
import com.opencsv.CSVReader;
import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import org.apache.commons.io.FileUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.PDFTextStripperByArea;
import org.openqa.selenium.Capabilities;
import org.testng.Assert;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PerfectoExecutionDownloader extends BaseTest {

    private static final String modulePath = System.getProperty("user.dir");
    private static final String executionFolder = "perfectoExecution";
    private static final String osVersion = System.getProperty("osVersion");
    private static final String tag = System.getProperty("tags");
    private static String language = System.getProperty("language");
    public static ThreadLocal<String> saveExecutionFolder = new ThreadLocal<>();

    /**
     * return local execution folder after file is saved locally from Perfecto
     *
     * @return
     */
    public static String getSaveExecutionFolder() {
        return saveExecutionFolder.get();
    }

    /**
     * save local execution folder when file is downloaded from Perfecto
     *
     * @param filename
     */
    public static void setSaveExecutionFolder(String filename) {
        saveExecutionFolder.set(filename);
    }

    /**
     * Find all files from execution and download them in perfectoExecution folder
     *
     * @param deleteOldExecutions - is indicating if old execution needs to be deleted or not
     */
    public static void getPerfectoExecutionFiles(Boolean deleteOldExecutions) {

        Map<String, Object> params = new HashMap<>();
        List<String> files = (List<String>) getDriver().executeScript("perfecto:file:list");

        if (files.size() == 0) {
            Logger.logWarning("NO FILES TO BE DOWNLOADED");
        }
        setSaveExecutionFolder(getPath(deleteOldExecutions));
        files.forEach(file -> {
            try {
                params.put("filename", file);
                Logger.logAction("FILENAME TO BE DOWNLOADED: " + file);
                Map<String, Object> fileInfo = (Map<String, Object>) getDriver().executeScript("perfecto:file:info", params);
                fileInfo.entrySet().forEach(info -> {
                    Logger.logComment(info.getKey() + ":" + info.getValue());
                });
                String link = (String) getDriver().executeScript("perfecto:file:download", params);
                Logger.logComment(link);

                //download file
                String fileName = Joiner.on(File.separator).join(getSaveExecutionFolder(), file);
                FileUtils.copyURLToFile(new URL(link), new File(fileName), 10000, 10000);
                Logger.logAction("filename " + file + " downloaded to : " + fileName);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }


    /**
     * download file provided from Perfecto into locally folder
     *
     * @param deleteOldExecutions
     * @param fileName
     */
    public static void getPerfectoExecutionFile(Boolean deleteOldExecutions, String fileName)  throws Exception{
        //get a link to download the file
        String filename = fileName;
        Map<String, Object> params = new HashMap<>();
        params.put("filename", filename);
        String link = (String) getDriver().executeScript("perfecto:file:download", params);
        Logger.logComment("FILE TO BE DOWNLOADED: " + link);

        //download the file
        try {
            setSaveExecutionFolder(getPath(deleteOldExecutions));
            BaseTest.saveDownloadedFile(link, new File(getSaveExecutionFolder(), fileName), 10000, 10000);
            Logger.logComment("FILE saved to : " + getSaveExecutionFolder() + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Build folder structure for files to be saved based on execution capabilities
     *
     * @param deleteOldExecutions - to delete or not old execution folder structure wih all execution files
     * @return
     */
    private static String getPath(Boolean deleteOldExecutions) {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("YYYYMMMdd_hh_mm_ss");
        Capabilities capabilities = getDriver().getCapabilities();
        String platform = capabilities.getPlatform().toString();
        String browser = capabilities.getBrowserName();
        String version = capabilities.getVersion();
        String ldt = java.time.LocalDateTime.now().format(dtf);
        if (language == null) {
            language = "EN";
        }

        // delete old path including all executions
        try {
            if (deleteOldExecutions) {
                String path = Joiner.on(File.separator).join(modulePath, executionFolder, platform, osVersion, browser, version, language);
                File directory = new File(path);
                if (directory.exists()) {
                    FileUtils.deleteDirectory(directory);
                } else {
                    Logger.logWarning("Previous executions for :" + path + " doesn't exist");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        String path = Joiner.on(File.separator).join(modulePath, executionFolder, platform, osVersion, browser, version, language, ldt);
        return path;
    }

    /**
     * get Header transactions file as List<String> from csv downloaded file
     *
     * @param headerString - first value of transactions header
     * @param fileName     - csv transaction file name
     * @return List<String> with header values
     */
    public static List<String> getTransactionsHeader(String headerString, String fileName) {
        List<String> headerList = null;

        String csvFile = Joiner.on(File.separator).join(getSaveExecutionFolder(), fileName);
        try (CSVReader reader = new CSVReader(new FileReader(csvFile))) {
            String[] lineInArray;
            while ((lineInArray = reader.readNext()) != null) {
                if (lineInArray[0].equals(headerString))
                    return Arrays.asList(lineInArray);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return headerList;
        }
        return headerList;
    }

    /**
     * Get list of downloaded files from Perfecto
     * @return
     */
    public static List<String> getDownloadedFilesListFromPerfecto() {
        List<String> files = (List<String>) getDriver().executeScript("perfecto:file:list");
        return files;
    }

    /**
     * Read PDF file and return content
     * @param fileName
     * @return
     * @throws Exception
     */
    public static String getContentFromPDFFile(String fileName) throws Exception {
        String pdfContent = "";
        try(PDDocument document = PDDocument.load(new File(fileName))) {
            document.getClass();
            if(!document.isEncrypted()) {
                PDFTextStripperByArea stripper = new PDFTextStripperByArea();
                stripper.setSortByPosition(true);

                PDFTextStripper textStripper = new PDFTextStripper();
                pdfContent = textStripper.getText(document);
                Logger.logComment("PDF Content -> "+pdfContent);
                document.close();
            }

        } catch (Exception e ) {
            e.printStackTrace();
            throw new Exception("Error reading PDF File");
        }
        return pdfContent;
    }

}
