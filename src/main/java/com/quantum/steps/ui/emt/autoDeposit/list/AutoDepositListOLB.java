package com.quantum.steps.ui.emt.autoDeposit.list;

import com.quantum.interfaces.AutoDepositListInterface;
import com.quantum.locale.LocaleOLB;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AutoDepositListOLB extends PageObject_Base implements AutoDepositListInterface {

    public final String mainHeaderID = "mainHeader";
    public final String registerBtnID = "btnAddAutoDepositRegistration";
    public final String listAutoDepositID = "add_1";
    public final String autoDepositEmptyListID = "autoDepositNoData";
    public final String autoDepositRegisterNewEmailXpath = "//*[@id='manage_autodeposit']/fieldset/h3/span";
    public final String yesDeleteBtnXpath = "//*[@class='yesDelete']";
    public final String AD_Registration_Text_1 = LocaleOLB.AutoDeposit.autoDepositNoRegistrationText;
    public final String AD_Registration_Text_2 = LocaleOLB.AutoDeposit.registerNewEmailText;

    protected final String emtHistoryTableClass = "ptHistoryTableContentBlock";
    protected final String autoDepositRegistrationRow = LocaleOLB.AutoDeposit.autoDepositRegistrationRow;
    protected final String htmlTagTd = "td";
    protected final String htmlTagTr = "tr";
    protected final String deleteBtnText = LocaleOLB.AutoDeposit.deleteText;



    @Override
    public void waitForManageAutoDepositListScreen() throws Exception {
        waitForElementToLoadByID(mainHeaderID);
        waitForElementToLoadByID(registerBtnID);
    }

    @Override
    public void verifyEmptyAutoDepositList() throws Exception {
        Logger.logAction("Verify empty Auto Deposit registration form");
        waitForManageAutoDepositListScreen();
        deleteAllAutoDepositRegistration();

        //Verify static text present on the AD registration form
        verifyElementIDHasText(autoDepositEmptyListID, AD_Registration_Text_1);
        verifyElementXpathHasText(autoDepositRegisterNewEmailXpath, AD_Registration_Text_2);

        //Verify "Register" button is present on the AD registration form
        Assert.assertTrue(isElementExistsOnScreenByID(registerBtnID), "'Register' Button to Add registration not found");
    }


    @Override
    public void verifyEmptyADRegistrationScreenAndInteraction() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectRegisterADButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectPlusButtonToRegister() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void selectPlusButtonAndTriggerMaxRegistrationsError() throws Exception {
        throw new Exception("selectPlusButtonAndTriggerMaxRegistrationsError() is NOT implemented for OLB yet !!!");
    }

    @Override
    public boolean isAutoDepositRegistrationListEmpty() throws Exception {
        Logger.logAction("Checking if Empty Auto Deposit Registration screen");
        try {
            return !(isElementExistsByID(listAutoDepositID, AutomationData.WAIT_TIME_10S));
        } catch (Exception ex) {
            Logger.logComment("List of Auto Deposit registrations not found");
            return false;
        }
    }

    @Override
    public void verifyPendingAutoDepositRegistrationAvailableInList() throws Exception {
        Assert.assertTrue(getAllAutoDepositRegistrations().size() > 0, "There are NO Auto Deposit Registrations in Manage Auto Deposit List");
    }

    @Override
    public void deleteAllAutoDepositRegistration() throws Exception {
        Logger.logAction("Delete all pending auto deposit registrations");
        // Loop to check if Auto Deposit Registrations are available in list before we proceed to delete them
        while (!isAutoDepositRegistrationListEmpty()) {
            List<WebElement> pendingElements = getAllAutoDepositRegistrations();
            if (pendingElements.size() == 0) {
                Logger.logWarning("Auto Deposit list shows there are registrations, but we still got no registration elements");
                throw new Exception("Auto Deposit list shows there are registrations, but we still got no registration elements");
            }
            Logger.logComment(String.format("Deleting the Pending AD Registration: %s", pendingElements.get(0).getText()));
            deletePendingAutoDepositRegistration(pendingElements.get(0));
        }
    }

    @Override
    public List<WebElement> getAllAutoDepositRegistrations() throws Exception {
        Logger.logAction("Get all Auto Deposit registrations");
         WebElement autoDepositRegistrationTable = findElementsByClassName(emtHistoryTableClass).get(0);
            List<WebElement> allTableRows = autoDepositRegistrationTable.findElements(By.tagName(htmlTagTr));
            ArrayList<WebElement> autoDepositRegistrationElements = new ArrayList<>();

            // get only pending row elements
            for(WebElement element : allTableRows) {
                if (element.getAttribute("id").contains(autoDepositRegistrationRow)) {
                    autoDepositRegistrationElements.add(element);
                }
                if (autoDepositRegistrationElements.size() >= 5) {
                    throw new Exception("Found more than 5 pending registrations, hence failing here.");
                }
            }
            return autoDepositRegistrationElements;
        }

    @Override
    public void verifyColumnsManageAutoDepositTable() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyDefaultSortingForManageAutoDepositTable() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void searchAutoDepositRowDataAndClickOnDetails(String email, String accountName, String accountNumber, String status) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAutoDepositDetails(String email, String accountName, String accountNumber, String status) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void searchAndVerifyAllAutoDepositDetails() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void searchAndVerifyAutoDepositDetails(Map autoDepositRegistration) throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnAddEmailButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyPendingADForSessionOnAutoDepositList() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnDeleteButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAutoDepositDeleteBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnDeleteButtonOnBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyDeletedADNotSeenOnAutoDepositList() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void searchRegisteredAutoDepositClickOnDetails() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnEDITButton() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnManageADBreadCrumb() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyEditedADForSessionOnAutoDepositList() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void clickOnKeepButtonOnBanner() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyNoAccountEmptyStateAutoDepositTable() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyNoAccountToCreditErrorBannerOnManageAD() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    @Override
    public void verifyAutoDepositAlreadyRemovedErr() throws Exception {
        throw new Exception("Not yet implemented for OLB");
    }

    /**
     * Delete an individual pending Auto Deposit registration
     * @param adRegistrationElement - Element of Pending AD registration
     * @throws Exception
     */
    private void deletePendingAutoDepositRegistration(WebElement adRegistrationElement) throws Exception {
        Logger.logAction("Delete the AD registration");
        WebElement deleteButtonElement = adRegistrationElement.findElements(By.tagName(htmlTagTd)).get(3).findElement(By.linkText(deleteBtnText));
        deleteButtonElement.click();
        findElementByXpath(yesDeleteBtnXpath).click();
    }
}

