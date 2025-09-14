package com.quantum.steps.ui.overviewPage.voidcheque;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.utils.PerfectoExecutionDownloader;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.List;

import static org.testng.Assert.assertTrue;

public class VoidChequeMobile extends VoidChequeBase {
    public static final By closeLabelIOS = By.xpath("//*[@label='close']");
    public static final By closeLabelAndroid = By.xpath("//*[@class='android.widget.ImageButton']");

    @Override
    public void verifyVoidChequeIsDownloaded() throws Exception {
        switchToNativeContext();
        printDOMtoLog();
        String pdfContent=refreshDOM();
        if (isIOS()) {
            assertTrue(pdfContent.contains("BMO"), "Validation of eStatement content");
            clickElementBy(closeLabelIOS, AutomationData.WAIT_TIME_3S);
            switchToNativeContext();
        } else{
            assertTrue(pdfContent.contains(LocaleWeb.SubHeader.labelBankServices), "Validation of eStatement content");
            clickElementBy(closeLabelAndroid, AutomationData.WAIT_TIME_3S);
            switchToNativeContext();
        }
    }

}
