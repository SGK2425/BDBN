package com.quantum.steps.ui.accountTransfers.transfersExperience;

import com.quantum.interfaces.ExperienceDialogInterface;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.testng.Assert;

public class ExperienceDialogBase extends PageObject_Base implements ExperienceDialogInterface {

    @Override
    public boolean verifyExistenceOfDialog() throws Exception {
        try {
            findElementByAndTime(By.xpath("//*[@class='QSIWebResponsive-creative-container-fade']"), AutomationData.WAIT_TIME_20S);
            Logger.logComment("Experience Dialog appeared!");
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            Logger.logComment("Experience Dialog did NOT appear");
            return false;
        }
    }

    @Override
    public void closeExperienceDialog() throws Exception {
        boolean isDialogOpen = verifyExistenceOfDialog();
        if (isDialogOpen) {
            Logger.logComment("Experience Dialog is open. Will attempt to close it");
            findElementBy(By.xpath("//button[starts-with(@class,'QSIWebResponsiveDialog') and contains(@class,'close-btn')]")).click();
        }
    }
}
