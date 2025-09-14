package com.quantum.steps.ui.overviewPage.voidcheque;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.testng.Assert;

import java.util.List;

public class VoidChequeWeb extends VoidChequeBase {

    @Override
    public void verifyVoidChequeIsDownloaded() throws Exception {
        AutomationData.waitForFewSeconds();
        String fileName = "Void_Cheque.pdf";
        PerfectoExecutionDownloader.getPerfectoExecutionFiles(false);
        PerfectoExecutionDownloader.getPerfectoExecutionFile(false, fileName);
        List<String> files = PerfectoExecutionDownloader.getDownloadedFilesListFromPerfecto();
        Boolean isFileFound = false;
        for (String file : files) {
            if(file.equals(fileName)) {
                Assert.assertTrue(file.equals(fileName), "File name doesn't match");
                pdfFileName.set(file);
                Logger.logComment("File is downloaded successfully "+file);
                isFileFound = true;
                break;
            }
        }
        if(!isFileFound)
            Assert.assertTrue(false, "File is not downloaded successfully");
    }

}
