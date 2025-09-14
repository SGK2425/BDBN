package com.quantum.steps.ui.onGuard;

import com.quantum.interfaces.OnGuardInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Modal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.pagefactory.ByChained;

import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.testng.AssertJUnit.assertTrue;

public abstract class OnGuardBase extends PageObject_Base implements OnGuardInterface {


    private static By acctDetailPage = By.xpath("//app-bank-account-details");
    private static By onGuardCardLocator = By.xpath("//*[contains(@id,'manage-account-on-guard-card-content')]//ancestor::div[@class='account-service__card ng-star-inserted']");
    //modal
    private static By onGuardGardModal = By.id("on-guard-modal");
    private static By onGuardGardModalTitle = By.id("on-guard-modal-modal-title");
    private static By onGuardGardModalSafeguard = By.xpath(".//*[@class='mb-24p fdc-body1']");
    private static By onGuardGardModalAvailable = By.xpath(".//*[@class='fdc-title2 mb-16p']");
    private static By onGuardGardModalYouShouldKnow = By.xpath(".//*[@class='mb-24p fdc-caption1']");
    private static By onGuardGardModalHereIsHow = By.xpath(".//*[@class='mb-8p fdc-body1']");
    private static By onGuardGardModalItemsProtected = By.xpath(".//*[@class='mb-16p']");
    private static By onGuardGardModalIcons = By.xpath(".//fdc-icon");
    private static By onGuardGardModalBottomInfo = By.xpath(".//*[@class='fdc-caption1 mb-16p']");
    private static By onGuardGardModalBottomInfo1 = By.xpath(".//*[@class='fdc-caption1']");

    private static By onGuardGardModalCloseBtn = By.xpath(".//fdc-button//*[@class='icon medium granite close']");
    private static By onGuardGardModalGetOnGuardBtn = By.xpath(".//button[@class='mercury no-print primary medium center']");

    // not available card
    private static By onGuardCardNotAvailable = By.xpath("//*[contains(@id,'manage-account-on-guard-card')]");
    private static By onGuardCardNotAvailableTitle = By.xpath("//*[contains(@id,'manage-account-on-guard-card-header')]");
    private static By onGuardCardNotAvailableContent = By.xpath("//*[contains(@id,'manage-account-on-guard-card-content')]");
    private static By onGuardCardNotAvailableBadge = By.xpath(".//fdc-badge");


    @Override
    public void clickOnOnGuardCard() throws Exception {
        WebElement onGuardCard = getElementChainedByAndTime(acctDetailPage, onGuardCardLocator, AutomationData.WAIT_TIME_3S);
        verifyInnerText(onGuardCard, LocaleWeb.OnGuard.onGuardCardTitleTXT);
        verifyInnerText(onGuardCard, LocaleWeb.OnGuard.onGuardCardBodyTXT);
        onGuardCard.click();
    }

    @Override
    public void verifyOnGuardModal() throws Exception {

        Modal onGuardModal = new Modal(onGuardGardModal);
        assertTrue(onGuardModal.isModalOpen(AutomationData.WAIT_TIME_3S));

        String modalTitle = onGuardModal.getModalTileOrBodyText(onGuardGardModalTitle, AutomationData.WAIT_TIME_3S);
        assertThat("Verify modal title", modalTitle.replaceAll("\\n", ""), is(equalTo(LocaleWeb.OnGuard.onGuardCardTitleTXT)));

        String modalSafeGuard = onGuardModal.getModalTileOrBodyText(onGuardGardModalSafeguard, AutomationData.WAIT_TIME_3S);
        assertThat("Verify modal safeguard message", modalSafeGuard, is(equalTo(LocaleWeb.OnGuard.onGuardCardBodyTXT)));

        String modalAvailable = onGuardModal.getModalTileOrBodyText(onGuardGardModalAvailable, AutomationData.WAIT_TIME_3S);
        assertThat("Verify modal available message", modalAvailable, is(equalTo(LocaleWeb.OnGuard.onGuardAvailableTXT)));

        String modalYouShouldKnow = onGuardModal.getModalTileOrBodyText(onGuardGardModalYouShouldKnow, AutomationData.WAIT_TIME_3S);
        assertThat("Verify modal you should know message", modalYouShouldKnow, is(equalTo(LocaleWeb.OnGuard.onGuardYouShouldKnowTXT)));

        String modalHereIsHow = onGuardModal.getModalTileOrBodyText(onGuardGardModalHereIsHow, AutomationData.WAIT_TIME_3S);
        assertThat("Verify modal here is how message", modalHereIsHow, is(equalTo(LocaleWeb.OnGuard.onGuardHereIsHowTXT)));

        WebElement modalItemsProtectedElement = onGuardModal.getElementFromModal(onGuardGardModalItemsProtected, AutomationData.WAIT_TIME_3S);
        verifyInnerText(modalItemsProtectedElement, LocaleWeb.OnGuard.onGuardIdentityCredit1TXT);
        verifyInnerText(modalItemsProtectedElement, LocaleWeb.OnGuard.onGuardIdentityCredit2TXT);
        verifyInnerText(modalItemsProtectedElement, LocaleWeb.OnGuard.onGuardIdentityRestoration1TXT);
        verifyInnerText(modalItemsProtectedElement, LocaleWeb.OnGuard.onGuardIdentityRestoration2TXT);
        verifyInnerText(modalItemsProtectedElement, LocaleWeb.OnGuard.onGuardIdentityLostWallet1TXT);
        verifyInnerText(modalItemsProtectedElement, LocaleWeb.OnGuard.onGuardIdentityLostWallet2TXT);

        List<WebElement> icons = getElementsChainedByAndTime(new ByChained(onGuardGardModal, onGuardGardModalItemsProtected),
                onGuardGardModalIcons, AutomationData.WAIT_TIME_3S);
        assertThat("Verify numbers of modal icons", icons.size(), is(equalTo(3)));

        WebElement getOnGuardBtn = getElementChainedByAndTime(onGuardGardModal, onGuardGardModalGetOnGuardBtn, AutomationData.WAIT_TIME_3S);
        verifyInnerText(getOnGuardBtn, LocaleWeb.OnGuard.onGuardBtnTXT);

        List<WebElement> bottomIfoElements = getElementsChainedByAndTime(onGuardGardModal, onGuardGardModalBottomInfo, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bottomIfoElements.get(0), LocaleWeb.OnGuard.onGuardImportantInfoTXT);
        verifyInnerText(bottomIfoElements.get(1), LocaleWeb.OnGuard.onGuardNeitherTXT);

        WebElement bottomIfoElement1 = getElementChainedByAndTime(onGuardGardModal, onGuardGardModalBottomInfo1, AutomationData.WAIT_TIME_3S);
        verifyInnerText(bottomIfoElement1, LocaleWeb.OnGuard.onGuardIfYouHaveAnyQTXT);

        WebElement closeModal = onGuardModal.getElementFromModal(onGuardGardModalCloseBtn, AutomationData.WAIT_TIME_3S);
        closeModal.click();
    }

    @Override
    public void verifyOnGuardCardIsGreyedOut() throws Exception {
        WebElement onGuardCardGreyedOutTitle = getElementChainedByAndTime(onGuardCardNotAvailable, onGuardCardNotAvailableTitle, AutomationData.WAIT_TIME_3S);
        WebElement onGuardCardGreyedOutContent = getElementChainedByAndTime(onGuardCardNotAvailable, onGuardCardNotAvailableContent, AutomationData.WAIT_TIME_3S);
        WebElement onGuardCardGreyedOutBadge = getElementChainedByAndTime(onGuardCardNotAvailable, onGuardCardNotAvailableBadge, AutomationData.WAIT_TIME_3S);
        verifyInnerText(onGuardCardGreyedOutTitle, LocaleWeb.OnGuard.onGuardCardTitleTXT);
        verifyInnerText(onGuardCardGreyedOutContent, LocaleWeb.OnGuard.onGuardCardGreyedOutBodyTXT);
        verifyInnerText(onGuardCardGreyedOutBadge, LocaleWeb.OnGuard.onGuardCardGreyedOutBadgeTXT);
    }
}
