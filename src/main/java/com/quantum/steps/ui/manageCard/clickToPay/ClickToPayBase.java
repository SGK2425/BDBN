package com.quantum.steps.ui.manageCard.clickToPay;

import com.quantum.interfaces.ClickToPayInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Set;

public abstract class ClickToPayBase extends PageObject_Base implements ClickToPayInterface {

    public static By backToManageCardArrowLink = By.cssSelector("[aria-label='Go back to manage card']");

    public static By setUpClickToPayPageHeader = By.xpath("//h1[@class='fdc-heading1 bold']");

    public static By image = By.cssSelector("[src='assets/Header_Image_CTP.svg']");

    public static By setUpNowBtn = By.cssSelector("button[class='mercury no-print primary medium']");

    public static By continueBtn = By.xpath("//button[contains(@aria-label,'Continue to')]");

    public static By acceptAllCookies = By.xpath("//*[@id='onetrust-accept-btn-handler']");

    public static By confirmModalBodyText = By.xpath("//*[contains(@class,'fdc-body2 mb')]");

    public static By confirmModalCrossIcon = By.xpath("//*[@id='global-modal-close-button']");

    public static By confirmModalCancelBtn = By.xpath("//*[@id='click-to-pay-modal-exit-button']");

    public static By section2Info = By.cssSelector("[class=section-2-info]");

    public static By footer = By.cssSelector("[class='footer fdc-caption1 mt-24p']");

    public static By allFAQQuestions = By.xpath("//*[@class='border-bottom']//button");

    public static By hyperlinkInFAQ = By.xpath("//fdc-link[@icon='external-link' and @iconcolor='blue']//a[contains(@class,'link')]");

    private String currentHandle;


    @Override
    public void clickOnManageCardBackArrowLink() throws Exception {
        waitForPageToLoad();
        Logger.logComment(String.format("Clicking on %s Tile", backToManageCardArrowLink));
        findElementBy(backToManageCardArrowLink).click();
    }

    @Override
    public void backToPreviousPage() throws Exception {
        driver.executeScript("window.history.go(-1)");
    }

    @Override
    public void checkTheTitleC2P() throws Exception {
        waitForPageToLoad();
        Thread.sleep(4000);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.title);
    }

    @Override
    public void checkImageSize() throws Exception {
        Assert.assertEquals(findElementBy(image).getSize().getWidth(), 300);
        Assert.assertEquals(findElementBy(image).getSize().getHeight(), 176);
    }

    @Override
    public void checkTheContentOfBodyOnC2P() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ClickToPay.subTitle);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.mainBodyText1);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.mainBodyText2);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.mainBodyText3);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.mainBodyText4);
    }

    @Override
    public void verifySetUpBtnDisplayed() throws Exception {
        Assert.assertTrue(findElementBy(setUpNowBtn)
                .isDisplayed(), String.format("'%s' Button is not displayed", setUpNowBtn));
    }

    @Override
    public void clickSetUpNowAndContinueBtn() throws Exception {
        scrollToElement(setUpNowBtn);
        Logger.logComment(String.format("Clicking on %s Btn", setUpNowBtn));
        findElementBy(setUpNowBtn).click();
        waitForElementToPresentAndDisplayed(continueBtn, AutomationData.WAIT_TIME_60S);

        Logger.logComment(String.format("Clicking on %s Btn", continueBtn));
        findElementBy(continueBtn).click();
    }

    @Override
    public void clickSetUpNowBtn() throws Exception {
        scrollToElement(setUpNowBtn);
        Logger.logComment(String.format("Clicking on %s Btn", setUpNowBtn));
        findElementBy(setUpNowBtn).click();
        waitForElementToPresentAndDisplayed(continueBtn, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void clickContinueBtn() throws Exception {
        Logger.logComment(String.format("Clicking on %s Btn", continueBtn));
        findElementBy(continueBtn).click();
    }

    @Override
    public void verifyTheContentOfConfirmationModalScreen() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ClickToPay.confirmationModalBodyText1);

        Assert.assertTrue(getElementText(confirmModalBodyText).contains(LocaleWeb.ClickToPay.confirmationModalBodyText2));


    }

    @Override
    public void verifyNavigateToExternalPage() throws Exception {

        currentHandle = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String actual : handles) {
            if (!actual.equalsIgnoreCase(currentHandle)) {
                driver.switchTo().window(actual);
            }
        }

        waitForPageToLoad();

        try{
            //Accept cookies display occasionally
            findElementBy(acceptAllCookies).click();
        }catch (NoSuchElementException e){
            System.out.println(e.getMessage());
        }
        common.verifyTextByContainText(LocaleWeb.ClickToPay.mastercardPageSubHeading);
        driver.close();

    }

    @Override
    public void verifyCrossBtnFunctionality() throws Exception {
        findElementBy(confirmModalCrossIcon).click();
    }

    @Override
    public void navigateBackToClickToPayScreen() throws Exception {
        driver.switchTo().window(currentHandle);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.subTitle);
    }

    @Override
    public void verifyCLickToPayInformationPageSection2Header() throws Exception {
        scrollToElement(section2Info);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Header);

    }

    @Override
    public void verifySubHeadingsAndBody() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Subheading1);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Subheading2);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Subheading3);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Subheading1Body);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Subheading2Body);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.section2Subheading3Body);

    }

    @Override
    public void scrollDownToFAQQuestions() throws Exception {
        scrollToElement(footer);
    }

    @Override
    public void validateAllFAQChevronsAreInCollapseStateByDefault() throws Exception {

        findElementsBy(allFAQQuestions).forEach(
                each -> Assert.assertTrue(
                        each.getAttribute("aria-expanded").equalsIgnoreCase("false"))
        );
    }

    @Override
    public void verifyAllTheFAQQuestion() throws Exception {

        common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ1);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ2);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ3);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ4);
        common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5);

    }

    @Override
    public void clickOnTheNthFAQChevronAndVerifyIsExpendedAndCheckItsAnswer(String nthFAQChevrod) throws Exception {

        if (nthFAQChevrod.equalsIgnoreCase("first")) {
            WebElement target = findElementsBy(allFAQQuestions).get(0);
            target.click();
            Assert.assertTrue(
                    target.getAttribute("aria-expanded").equalsIgnoreCase("true"));
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ1Answer01);
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ1Answer02);
        } else if (nthFAQChevrod.equalsIgnoreCase("second")) {
            WebElement target = findElementsBy(allFAQQuestions).get(1);
            target.click();
            Assert.assertTrue(
                    target.getAttribute("aria-expanded").equalsIgnoreCase("true"));
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ2Answer);
        } else if (nthFAQChevrod.equalsIgnoreCase("third")) {
            WebElement target = findElementsBy(allFAQQuestions).get(2);
            target.click();
            Assert.assertTrue(
                    target.getAttribute("aria-expanded").equalsIgnoreCase("true"));
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ3Answer);
        } else if (nthFAQChevrod.equalsIgnoreCase("fourth")) {
            WebElement target = findElementsBy(allFAQQuestions).get(3);
            target.click();
            Assert.assertTrue(
                    target.getAttribute("aria-expanded").equalsIgnoreCase("true"));
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ4Answer);
        } else if (nthFAQChevrod.equalsIgnoreCase("fifth")) {
            WebElement target = findElementsBy(allFAQQuestions).get(4);
            target.click();
            Assert.assertTrue(
                    target.getAttribute("aria-expanded").equalsIgnoreCase("true"));

            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5Answer01);
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5Answer02);
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5Answer03);
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5Answer04);
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5Answer05);
            common.verifyTextByContainText(LocaleWeb.ClickToPay.FAQ5Answer06);
        }

    }

    @Override
    public void validateFooterOfTheClickToPayPage() throws Exception {
        common.verifyTextByContainText(LocaleWeb.ClickToPay.footer);
    }

    @Override
    public void clickOnLastFAQQuestion() throws Exception {
        findElementsBy(allFAQQuestions).get(4).click();
    }

    @Override
    public void clickOnTheHyperlink() throws Exception {
        Logger.logComment(String.format("Clicking on %s", hyperlinkInFAQ));
        waitForPageToLoad();
        waitForElementToPresentAndDisplayed(hyperlinkInFAQ, AutomationData.WAIT_TIME_20S);
        findElementBy(hyperlinkInFAQ).click();
    }
}
