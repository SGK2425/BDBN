package com.quantum.steps.ui.login.helpCenter;

import com.quantum.interfaces.HelpCentreBeforeLogInInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.testng.Assert;

public abstract class HelpCentreBeforeLogInBase extends PageObject_Base implements HelpCentreBeforeLogInInterface {
    private By helpCentreLink = By.xpath("//fdc-popover[@id='help-icon-popover']");
    private By helpCentreContent = By.id("help-icon-popover-popover-content");
    private By faqLink = By.xpath("(//div[@id='help-icon-popover-popover-content']//a)[2]");
    private By closeFAQButton = By.xpath("//fdc-modal[contains(@class,'intelliresponse-modal')]//fdc-icon");
    private By closeDemoButton = By.xpath("//fdc-modal[contains(@class,'external-page-modal')]//fdc-icon");
    private By startedDemo = By.xpath("(//div[@id='help-icon-popover-popover-content']//a)[1]");
    private By questionInput = By.xpath("//input[contains(@id,'searchInput')]");
    private By searchBtn = By.id("search_button");
    private By modalQuesInput = By.name("question");
    private By intelliResponseModalFrame = By.id("intelliresponse-iframe");
    private String onlineQuestion = "";
    private By demoModalFrame = By.id("external-page-iframe");
    private By okStepButton = By.xpath("//div[contains(@class,'popup_copy')]/..//button");
    private By finishStepButton = By.xpath("(//button[@data-target_step_id=\"ending\"])[2]");
    private final static By digitalDemosTitle = By.xpath("//fdc-modal//h1[contains(@class,'modal-title-text')]");

    private By getDemoButtonStep(int step) {
        return By.xpath(String.format("(//button[@data-target_step_id='%s'])[1]", step));
    }

    @Override
    public void clickHelpCentreLink() throws Exception {
        clickElementBy(helpCentreLink, AutomationData.WAIT_TIME_20S);
    }

    @Override
    public void verifyHelpCentreContent() throws Exception {
        //verify help centre page content
        Logger.logComment("verifying help center page content");
        waitForAnElementPresenceToBeLocatedBy(helpCentreContent, AutomationData.WAIT_TIME_10S);
        String pageContent = getElementText(helpCentreContent);
        Assert.assertEquals(pageContent.replaceAll("[\\n\\r\\s]", ""), (LocaleWeb.HomePage.helpContent + LocaleWeb.HomePage.startedDemos + LocaleWeb.HomePage.faqs).replaceAll("[\\n\\r\\s]", ""), "Help Center Pop Up Content is incorrect");
    }


    @Override
    public void selectFAQ() throws Exception {
        findElementBy(faqLink).click();
    }

    @Override
    public void selectDemo() throws Exception {
        findElementBy(startedDemo).click();
    }


    @Override
    public void navigateBackFromFAQ() throws Exception {
        findElementBy(closeFAQButton).click();
    }

    @Override
    public void verifyFrequentlyAskedQuestionsLinkTitle() throws Exception {
        waitForElementInFrameToLoadBy(getDriver(), digitalDemosTitle, true, 20);
        Assert.assertEquals(findElementBy(digitalDemosTitle).getText(), LocaleWeb.HomePage.faqTitle, "Frequent Asked Questions Title does not show");
    }

    @Override
    public void searchForQuestion(String question) throws Exception {
        waitForElementInFrameToLoadBy(getDriver(), intelliResponseModalFrame, true, 20);
        waitForAnElementPresenceToBeLocatedBy(intelliResponseModalFrame, 20);
        getDriver().switchTo().frame(findElementBy(intelliResponseModalFrame));
        waitForAnElementPresenceToBeLocatedBy(questionInput, 60);
        onlineQuestion = question;
        findElementBy(questionInput).sendKeys(question);
        findElementBy(searchBtn).click();
    }

    @Override
    public void verifyAnswerIsDisplayed() throws Exception {

        Assert.assertTrue(findElementBy(modalQuesInput).getAttribute("title").equals(onlineQuestion), String.format("%s is not shown up.", onlineQuestion));
        getDriver().switchTo().defaultContent();
    }


    @Override
    public void verifyDigitalDemos() throws Exception {
        //digital demos
        waitForElementInFrameToLoadBy(getDriver(), digitalDemosTitle, true, 20);
        Assert.assertEquals(findElementBy(digitalDemosTitle).getText(), LocaleWeb.HomePage.DemoTitle, "Start Demo's Title does not show");
        waitForElementInFrameToLoadBy(getDriver(), demoModalFrame, true, 20);
        waitForAnElementPresenceToBeLocatedBy(demoModalFrame, 20);
        getDriver().switchTo().frame(findElementBy(demoModalFrame));

        int step = 1;
        while (step < 12) {
            if (step == 8)
                clickElementBy(okStepButton, AutomationData.WAIT_TIME_20S);
            clickElementBy(getDemoButtonStep(step), AutomationData.WAIT_TIME_20S);
            step++;
        }
        clickElementBy(finishStepButton, AutomationData.WAIT_TIME_20S);
        getDriver().switchTo().defaultContent();
        findElementBy(closeDemoButton).click();
    }
}
