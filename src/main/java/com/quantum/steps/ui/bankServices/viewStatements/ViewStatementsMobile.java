package com.quantum.steps.ui.bankServices.viewStatements;

import com.quantum.steps.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertTrue;

public class ViewStatementsMobile extends ViewStatementsBase {
    private By statementsLink = By.xpath(String.format("//fdc-list-item//span[contains(@class,'v-align-middle')]"));
    private final By showingDate = By.xpath("(//span[@class='primary-text'])[1]");

    public static String estatementYear;
    @Override
    public void verifyYearIsShownByDefault() throws Exception {
        throw new Exception("verifyYearIsShownByDefault() is not applicable for mobile");
    }

    @Override
    public void verifyStatementDownload() throws Exception {

        switchToNativeContext();
        String pdfContent=refreshDOM();
        if (isIOS()) {
            assertTrue(pdfContent.contains("file"), "Validation of eStatement content");
            findElementByXpath("//*[@label='close']").click();
            switchToNativeContext();
        } else{
            assertTrue(pdfContent.contains(estatementYear), "Validation of eStatement content");
            findElementByXpath("//*[@class='android.widget.ImageButton']").click();
            switchToNativeContext();
        }
    }

    @Override
    public void downloadStatement() throws Exception {
        WebElement statement = findElementsBy(statementsLink).get(0);
        estatementYear = statement.getText().trim();
        Logger.logComment(String.format("Verify Statement contains year selected from Filter '%s' ",estatementYear));
        statementName.set(estatementYear);
        statement.click();
    }

}
