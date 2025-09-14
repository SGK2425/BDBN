package com.quantum.steps.ui.emt.autoDeposit.list;

import com.quantum.interfaces.AutoDepositListInterface;
import com.quantum.locale.LocaleMobile;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.common.CommonFunctionsMWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class AutoDepositListMWeb extends PageObject_Base implements AutoDepositListInterface {

    private static String titleLocator = String.format("//*[contains(@class, '%s') and contains(text(), '%s')]", CommonFunctionsMWeb.classTitle, LocaleMobile.AutoDeposit.manageAutoDeposit);
    private static String helperTextLocator = String.format("//*[contains(text(), '%s')]/following-sibling::*", LocaleMobile.AutoDeposit.adRegistrationTextOne);
    private static String registerNowButtonLocator = String.format("//*[contains(text(), '%s')]/..", LocaleMobile.AutoDeposit.registerNowBtnCaps);
    private static String listLocator = String.format("//*[contains(@aria-label, '%s')]/*", LocaleMobile.AutoDeposit.listAutoDepositLabel);
    private static String deleteHelperLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.AutoDeposit.wantToDeleteThisEmailLabel);
    private static String confirmDeleteButtonLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.AutoDeposit.confirmDeleteButtonLabelCaps);
    private static String pendingLocator = String.format("//*[contains(text(), '%s')]", LocaleMobile.AutoDeposit.pendingLabel1);

    @Override
    public void waitForManageAutoDepositListScreen() throws Exception {
        waitForElementToLoadByLocator(titleLocator, AutomationData.WAIT_TIME_30_MS);
        common.waitForLoadingIndicatorToDisappear(AutomationData.WAIT_TIME_30S);
    }

    @Override
    public void verifyEmptyAutoDepositList() throws Exception {
        waitForManageAutoDepositListScreen();
        deleteAllAutoDepositRegistration();

        Logger.logComment("No AD Registrations found, so verifying empty of Manage AD list screen");
        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.adRegistrationTextOne), "Line 1 of helper text NOT available");
//        Assert.assertEquals(getElementTextByXPath(helperTextLocator).trim(), LocaleMobile.AutoDeposit.adRegistrationTextTwo, "Line 2 of helper text does NOT match");
        Assert.assertNotNull(findElementByXpath(CommonFunctionsMWeb.addIconLocator, AutomationData.WAIT_TIME_5_MS), "+ Plus Button to Add registration not found");
        Assert.assertNotNull(findElementByXpath(CommonFunctionsMWeb.backButtonLocator, AutomationData.WAIT_TIME_5_MS), "+ Back Button not found");

    }

    @Override
    public void verifyEmptyADRegistrationScreenAndInteraction() throws Exception {
        throw new Exception("Not yet implemented for MWeb !!!");
    }

    @Override
    public void selectRegisterADButton() throws Exception {
        clickElementByXPath(registerNowButtonLocator);
        autoDepositForm.waitForAutoDepositRegistrationForm();
    }

    @Override
    public void selectPlusButtonToRegister() throws Exception {
        clickElementByXPath(CommonFunctionsMWeb.addIconLocator);
        autoDepositForm.waitForAutoDepositRegistrationForm();
    }

    @Override
    public void selectPlusButtonAndTriggerMaxRegistrationsError() throws Exception {
        // check existing registrations is reached max value or not
        Assert.assertTrue(getAllAutoDepositRegistrations().size() == AutomationData.MAX_AUTODEPOSIT_REGISTRATIONS, "The Auto Deposit Registrations not reach the max value");
        // click + icon and trigger max registrations error
        clickElementByXPath(CommonFunctionsMWeb.addIconLocator);
        Assert.assertNotNull(findElementByText(LocaleMobile.AutoDeposit.maxRegistrationsError), "The max registrations banner error not triggered");
    }

    @Override
    public boolean isAutoDepositRegistrationListEmpty() throws Exception {
        common.waitForLoadingIndicatorToDisappear(AutomationData.WAIT_TIME_30S);
        return isElementExistsByXpath(registerNowButtonLocator, AutomationData.WAIT_TIME_1_MS);
    }

    @Override
    public void verifyPendingAutoDepositRegistrationAvailableInList() throws Exception {
        waitForManageAutoDepositListScreen();
        Assert.assertTrue((findElementsBy(By.xpath(pendingLocator)).size() > 0), "There are NO pending Auto Deposit Registrations in Manage Auto Deposit List");
    }

    @Override
    public void deleteAllAutoDepositRegistration() throws Exception {

        //TODO: This deletes ONLY Pending AD registrations. Add support to delete all AD registrations later with PS-4104
        Logger.logAction("Delete all pending auto deposit registrations");
        // counter to break the loop
        int adDeleteCount = 0;

        // Loop to check if Auto Deposit Registrations are available in list before we proceed to delete them
        while (!isAutoDepositRegistrationListEmpty()) {
            List<WebElement> pendingElements = getAllAutoDepositRegistrations();
            Logger.logComment(String.format("Deleting the Pending AD Registration: %s", pendingElements.get(0).getText()));
            deletePendingAutoDepositRegistration(pendingElements.get(0));
            adDeleteCount++;

            if (adDeleteCount >= 5) {
                throw new Exception("Found more than 5 pending registrations to delete, hence breaking the loop and failing here.");
            }
        }

        if (adDeleteCount == 0) {
            Logger.logWarning("There were NO Pending Auto Deposit Registrations found to delete");
        }

    }

    @Override
    public List<WebElement> getAllAutoDepositRegistrations() throws Exception {
        return findElementsBy(By.xpath(listLocator));
    }

    @Override
    public void verifyColumnsManageAutoDepositTable() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyDefaultSortingForManageAutoDepositTable() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void searchAutoDepositRowDataAndClickOnDetails(String email, String accountName, String accountNumber, String status) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAutoDepositDetails(String email, String accountName, String accountNumber, String status) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void searchAndVerifyAllAutoDepositDetails() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void searchAndVerifyAutoDepositDetails(Map autoDepositRegistration) throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnAddEmailButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyPendingADForSessionOnAutoDepositList() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnDeleteButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAutoDepositDeleteBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnDeleteButtonOnBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyDeletedADNotSeenOnAutoDepositList() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void searchRegisteredAutoDepositClickOnDetails() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnEDITButton() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnManageADBreadCrumb() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyEditedADForSessionOnAutoDepositList() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void clickOnKeepButtonOnBanner() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyNoAccountEmptyStateAutoDepositTable() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyNoAccountToCreditErrorBannerOnManageAD() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    @Override
    public void verifyAutoDepositAlreadyRemovedErr() throws Exception {
        throw new Exception("Not yet implemented for MWeb");
    }

    /**
     * Delete an individual pending Auto Deposit registration
     * @param adRegistrationElement - Element of Pending AD registration
     * @throws Exception
     */
    private void deletePendingAutoDepositRegistration(WebElement adRegistrationElement) throws Exception {
        Logger.logAction("Delete the AD registration");
        // Select the AD registration
        adRegistrationElement.click();

        // Select the Delete option
        waitForElementToLoadByLocator(deleteHelperLocator);
        findElementAndClickByText(LocaleMobile.AutoDeposit.deleteEmailBtnCaps);

        // Confirm Delete
        waitForElementToLoadByLocator(confirmDeleteButtonLocator);
        findElementAndClickByText(LocaleMobile.AutoDeposit.confirmDeleteButtonLabelCaps);

        // Wait for Manage AD List to load
        waitForManageAutoDepositListScreen();
    }
}
