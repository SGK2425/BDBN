package com.quantum.steps.ui.accountTransfers.transfersExperience;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import org.openqa.selenium.By;

public class ExperienceDialogMobile extends ExperienceDialogBase {
    private static final By experienceDialogCloseButton = By.xpath(String.format("//XCUIElementTypeNavigationBar//*[@label=\"%s\"] | //*[@resource-id=\"com.bmo.mobile:id/apptentive_toolbar\"]//android.widget.ImageButton", LocaleMobile.Login.experienceDialogClose));

    @Override
    public boolean verifyExistenceOfDialog() throws Exception {
        try {
            findElementByAndTime(experienceDialogCloseButton, AutomationData.WAIT_TIME_20S);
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
        switchToNativeContext();
        boolean isDialogOpen = verifyExistenceOfDialog();
        if (isDialogOpen) {
            Logger.logComment("Experience Dialog is open. Will attempt to close it");
            findElementBy(experienceDialogCloseButton).click();
        }
        switchToWebViewContext();
    }

}
