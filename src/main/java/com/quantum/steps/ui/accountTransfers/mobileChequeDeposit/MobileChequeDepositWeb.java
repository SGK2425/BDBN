package com.quantum.steps.ui.accountTransfers.mobileChequeDeposit;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import org.openqa.selenium.By;
import org.testng.Assert;

public class MobileChequeDepositWeb extends MobileChequeDepositBase{
    public static By appSubHeaderDepositCheque = By.xpath(String.format("//*[contains(@class, 'tab-action-sheet')]//span[text() = '%s']", LocaleWeb.SubHeader.labelDepositCheque));
    @Override
    public void verifyDepositCheque() throws Exception {
        Assert.assertFalse(isElementExistsOnScreenBy(appSubHeaderDepositCheque, AutomationData.WAIT_TIME_20S), "Deposit a cheque link exists");
    }

    @Override
    public void clickOnDepositChequeLink() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyStaticTextMobileChequeDepositScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickContinueButtonMobileChequeDepositScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void clickCancelButtonMobileChequeDepositScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }
    @Override
    public void enterAmountOnDepositCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void enterZeroAmountOnDepositCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void selectChooseAnAccount() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void selectFrontPhotoButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyStaticTextStepsScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void selectBackPhotoButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void uploadBackPhotoCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void uploadFrontPhotoCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyStaticTextSubmitCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickDepositChequeButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void verifyErrorConfirmationScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyFullPageBannerInlineErrorDepositCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyBannerErrorDepositChequeAmountEntered() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyFullPageErrorIneligibleCard() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void clickEditDepositCheque() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyBannerErrorDepositChequeAccountSelected() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyBannerErrorDepositChequeImageUploaded() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void verifyFullPageErrorCameraAccess() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickDontShowScreen() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");
    }

    @Override
    public void clickCancelCapture() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void clickRetakeFrontButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

    @Override
    public void clickRetakeBackButton() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }
    @Override
    public void verifyInlineBannerErrorChequeDeposit() throws Exception {
        throw new Exception("Not yet implemented for Web!!!");

    }

}
