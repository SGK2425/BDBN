package com.quantum.steps.ui.bankServices.viewStatements;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class ViewStatementsWeb extends ViewStatementsBase {
    private By statementsLink = By.xpath("//a[contains(@href,'DownloadEStatementInPDF')]");
    @Override
    public void verifyYearIsShownByDefault() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(showingYear, AutomationData.WAIT_TIME_30S);
        String yearOnTbl = findElementBy(showingYear).getText();
        Logger.logComment("Year displayed on table : " + yearOnTbl);
        Assert.assertTrue(yearOnTbl.matches("^\\d{4}"));
        Assert.assertFalse(yearOnTbl.isEmpty());

    }

    @Override
    public void verifyStatementDownload() throws Exception {
        String fileName = "eStatement_";
        List<String> files = PerfectoExecutionDownloader.getDownloadedFilesListFromPerfecto();
        Boolean isFileFound = false;
        for (String file : files) {
            if(file.startsWith(fileName) && file.endsWith(".pdf")) {
                Assert.assertTrue(file.startsWith(fileName), "File name doesn't match");
                Logger.logComment("File is downloaded successfully " + file);
                isFileFound = true;
                break;
            }
        }
        if(!isFileFound)
            Assert.assertTrue(false, "File is not downloaded successfully");
    }

    @Override
    public void downloadStatement() throws Exception {
        WebElement statement = findElementsBy(statementsLink).get(0);
        Logger.logComment("Verify Statement contains year selected from Filter " + statementYear.get());
        statementName.set(statement.getText().trim());
        statement.click();
    }

}
