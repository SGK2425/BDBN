package com.quantum.steps.ui.helpCenter;

import com.quantum.interfaces.HelpCentreInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import com.quantum.steps.ui.globals.freddy.Accordion;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;

public abstract class HelpCentreBase extends PageObject_Base implements HelpCentreInterface {
    private By getAnswersLabel = By.id("answers-header");
    private By searchAndSupportBtn = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::button", LocaleWeb.HelpCentre.searchAndSupport));
    private By onlineSupportLink = By.xpath(String.format("//a[contains(@href,'%s')]",LocaleWeb.HelpCentre.searchAndSupportHref));
    private By faqLink = By.xpath(String.format("//a[contains(@href,'%s')]",LocaleWeb.HelpCentre.faqLinkHref));
    private By getInTouchLabel = By.id("direct-header");
    private By bookAppointment = By.xpath(String.format("//span[contains(text(),'%s')]/parent::a", LocaleWeb.HelpCentre.bookAnAppointment));
    private By atmBranchLocator = By.xpath(String.format("//span[contains(text(),'%s')]/parent::a", LocaleWeb.HelpCentre.atmBranchLocator));
    private By sendMessage = By.xpath(String.format("//span[contains(text(),'%s')]/parent::a", LocaleWeb.HelpCentre.sendMessage));
    private By giveUsCallLabel = By.id("phone-header");
    private By generalInquiriesBtn = By.xpath(String.format("//span[contains(text(),'%s')]/parent::button", LocaleWeb.HelpCentre.generalInquiries));
    private By bmoMasterCardBtn = By.xpath(String.format("//span[contains(text(),'%s')]/parent::button", LocaleWeb.HelpCentre.bmoMasterCard));
    private By investmentAdviseBtn = By.xpath(String.format("//span[contains(text(),'%s')]/parent::button", LocaleWeb.HelpCentre.investmentAdvice));
    private By onlineBankingTitle = By.xpath(String.format("//h3[contains(text(),'%s')]", LocaleWeb.HelpCentre.onlineBankingTitle));
    private By onlineBankingContent = By.xpath("//p[contains(@class,'fdc-body1')]");
    private By bookAppointmentContent = By.xpath(String.format("//h3[contains(text(),'%s')]", LocaleWeb.HelpCentre.bookAnAppointmentContent));
    private By atmContent = By.xpath(String.format("//h3[contains(text(),'%s')]", LocaleWeb.HelpCentre.atmBranchContent));
    private By sendMessageContent = By.xpath(String.format("//h3[contains(text(),'%s')]", LocaleWeb.HelpCentre.sendUsMessageContent));
    private By bookAppointmentTitle = By.id("book-appt-inline-takeover-takeover-title");
    private By bookAppointmentCloseBtn = By.cssSelector("#book-appointment-takeover-primary-button button");
    private By phoneNum1 = By.xpath(String.format("//strong[contains(text(),'%s')]", LocaleWeb.HelpCentre.onlineBankingContentPhone1));
    private By phoneNum2 = By.xpath(String.format("//strong[contains(text(),'%s')]", LocaleWeb.HelpCentre.onlineBankingContentPhone2));
    private By questionInput = By.xpath("//input[contains(@id,'intelliresponse')]");
    private By searchBtn = By.id("intelliresponse-question-submit");
    private By modalQuesInput = By.name("question");
    private By intelliResponseModalFrame = By.id("intelliresponse-iframe");
    private By modalCloseBtn = By.id("global-modal-close-button");
    private By inlineErrQuestion = By.xpath("//span[contains(@id,'inline-error-intelliresponse-question')]");
    private By intelliForm = By.id("intelliForm");
    private String onlineQuestion = "";
    private By backToHelpCentreLink = By.xpath(String.format("//span[contains(text(),'%s')]/ancestor::a", LocaleWeb.HelpCentre.helpCentreHeader));
    private By bookAppointmentModalFrame = By.id("book-appointment-iframe");
    private final static By helpPage = By.xpath("//*[@class='content']");

    private final static By moreAnswers = By.xpath(".//*[contains(@id,'more-answers-header')]");
    private final static By moreAnswersOtherOptions = By.xpath(".//*[contains(@id,'more-answers-header')]//following-sibling::p");

    private final static By searchAndSupportAccordion = By.xpath(String.format(".//fdc-accordion-panel//*[contains(text(),'%s')]/ancestor::fdc-accordion-panel", LocaleWeb.HelpCentre.searchAndSupport));
    private final static By searchAndSupportAccordionContent = By.xpath(".//*[@class='panel-content']");
    private final static By searchAndSupportAccordionButton = By.xpath(".//button");

    private final static By popularArticlesAccordion = By.xpath(String.format(".//fdc-accordion-panel//*[contains(text(),'%s')]/ancestor::fdc-accordion-panel", LocaleWeb.HelpCentre.popularArticles));
    private final static By popularArticlesAccordionContent = By.xpath(".//*[@class='panel-content']");
    private final static By popularArticlesAccordionButton = By.xpath(".//button");

    private final static By digitalDemosAccordion = By.xpath(String.format(".//fdc-accordion-panel//*[contains(text(),'%s')]/ancestor::fdc-accordion-panel", LocaleWeb.HelpCentre.digitalDemos));
    private final static By digitalDemosAccordionContent = By.xpath(".//*[@class='panel-content']");
    private final static By digitalDemosAccordionButton = By.xpath(".//button");



    @Override
    public void verifyGetAnswersFastLabel() throws Exception {
        String getAnswers = findElementBy(getAnswersLabel).getText().trim();
        Assert.assertEquals(getAnswers, LocaleWeb.HelpCentre.answersFastLabel);
    }

    @Override
    public void verifyOnlineSupportToolLink() throws Exception {
        scrollAndFindElement(searchAndSupportBtn);
        findElementBy(searchAndSupportBtn).click();
        waitForAnElementPresenceToBeLocatedBy(onlineSupportLink, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(onlineSupportLink).isDisplayed(), "Online Support Link is not available");
    }

    @Override
    public void clickOnlineSupportTool() throws Exception {
        findElementBy(onlineSupportLink).click();
    }

    @Override
    public void verifyFrequentlyAskedQuestionsLink() throws Exception {
        Assert.assertTrue(findElementBy(faqLink).isDisplayed(), "FAQ Link is not available");
    }

    @Override
    public void clickFAQ() throws Exception {
        findElementBy(faqLink).click();
    }

    @Override
    public void verifyGetInTouchLabel() throws Exception {
        String getInTouch = findElementBy(getInTouchLabel).getText().trim();
        Assert.assertEquals(getInTouch, LocaleWeb.HelpCentre.getInTouchLabel);
    }

    @Override
    public void verifyBookAnAppointmentContent() throws Exception {
        Assert.assertTrue(findElementBy(bookAppointment).isDisplayed(), "Book an appointment button is not available");
        Assert.assertTrue(findElementBy(bookAppointmentContent).isDisplayed(), "Book an appointment content not matched");
    }

    @Override
    public void clickBookAnAppointment() throws Exception {
        findElementBy(bookAppointment).click();
    }

    @Override
    public void verifyATMAndBranchLocatorContent() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(atmBranchLocator, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(atmBranchLocator).isDisplayed(), "ATM and Branch Locator button is not available");
        Assert.assertTrue(findElementBy(atmContent).isDisplayed(), "ATM content not matched");
    }

    @Override
    public void clickATMAndBranchLocator() throws Exception {
        findElementBy(atmBranchLocator).click();
    }

    @Override
    public void verifySendAMessageContent() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(sendMessage, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(sendMessage).isDisplayed(), "Send Us a Message button is not available");
        Assert.assertTrue(findElementBy(sendMessageContent).isDisplayed(), "Send Us Message content not matched");
    }

    @Override
    public void clickSendAMessage() throws Exception {
        //Functionality Not yet implemented
    }

    @Override
    public void verifyGiveUsACallLabel() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(giveUsCallLabel, AutomationData.WAIT_TIME_10S);
        String giveCall = findElementBy(giveUsCallLabel).getText().trim();
        Assert.assertEquals(giveCall, LocaleWeb.HelpCentre.giveUsCallLabel);
    }

    @Override
    public void verifyOnlineBankingContent() throws Exception {
        Assert.assertEquals(findElementBy(onlineBankingTitle).getText(), LocaleWeb.HelpCentre.onlineBankingTitle);
        Logger.logComment("Verify Phone numbers are available in content " + LocaleWeb.HelpCentre.onlineBankingContentPhone1 + " and " + LocaleWeb.HelpCentre.onlineBankingContentPhone2);
        Assert.assertTrue(findElementBy(phoneNum1).isDisplayed(), "Phone number 1 not matched");
        Assert.assertTrue(findElementBy(phoneNum2).isDisplayed(), "Phone number 2 not matched");
    }

    @Override
    public void verifyGeneralInquiriesButton() throws Exception {
        Assert.assertTrue(findElementBy(generalInquiriesBtn).isDisplayed(), "General Inquiries Button is not displayed");
    }

    @Override
    public void verifyBMOMasterCardButton() throws Exception {
        Assert.assertTrue(findElementBy(bmoMasterCardBtn).isDisplayed(), "BMO Master card Button is not displayed");
    }

    @Override
    public void verifyInvestmentAdviceButton() throws Exception {
        Assert.assertTrue(findElementBy(investmentAdviseBtn).isDisplayed(), "Investment Advice Button is not displayed");
    }

    @Override
    public void verifyNavigationOnlineSupportTool() throws Exception {
        verifyLinkOnNewWindow("https://www.bmo.com/");
    }

    @Override
    public void verifyNavigationFAQ() throws Exception {
        verifyLinkOnNewWindow(LocaleWeb.HelpCentre.faqLinkHref);
    }

    @Override
    public void verifyNavigationBookAppointment() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(bookAppointmentTitle, AutomationData.WAIT_TIME_10S);
        Assert.assertTrue(findElementBy(bookAppointmentTitle).getText().trim().equals(LocaleWeb.HelpCentre.bookAppointmentTitle),
                "Book an Appointment title match failed");
        Assert.assertTrue(findElementBy(bookAppointmentModalFrame).isDisplayed(), "Book Appointment Frame is not available");
        findElementBy(backToHelpCentreLink).click();
    }

    @Override
    public void verifyNavigationATMLocator() throws Exception {
        verifyLinkOnNewWindow("https://branchlocator.bmo.com/");
    }

    @Override
    public void verifyNavigationSendMessage() throws Exception {
        //Functionality not yet implemented
    }

    @Override
    public void searchForQuestion(String question) throws Exception {
        waitForAnElementPresenceToBeLocatedBy(questionInput, 10);
        onlineQuestion = question;
        findElementBy(questionInput).sendKeys(question);
        findElementBy(searchBtn).click();
    }

    @Override
    public void verifyAnswerIsDisplayed() throws Exception {
        waitForElementInFrameToLoadBy(getDriver(), intelliResponseModalFrame, true, 20);
        waitForAnElementPresenceToBeLocatedBy(intelliResponseModalFrame, 20);
        getDriver().switchTo().frame(findElementBy(intelliResponseModalFrame));
        Assert.assertTrue(findElementBy(modalQuesInput).getAttribute("title").equals(onlineQuestion));
        getDriver().switchTo().defaultContent();
        findElementBy(modalCloseBtn).click();
    }

    @Override
    public void verifyInlineErrorEmptyQuestion() throws Exception {
        waitForAnElementPresenceToBeLocatedBy(inlineErrQuestion, 10);
        Assert.assertTrue(findElementBy(inlineErrQuestion).getText().equals(LocaleWeb.HelpCentre.inlineErrorEmptyQuestion));
    }

    @Override
    public void verifySearchAndSupportHelpArticlesAndDigitalsDemos() throws Exception {

        // more answers
        WebElement moreAnswersEl = getElementChainedByAndTime(helpPage, moreAnswers, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moreAnswersEl, LocaleWeb.HelpCentre.moreAnswers);
        WebElement moreAnswersOtherEl = getElementChainedByAndTime(helpPage, moreAnswersOtherOptions, AutomationData.WAIT_TIME_3S);
        verifyInnerText(moreAnswersOtherEl, LocaleWeb.HelpCentre.moreAnswersOtherOptions);

        // Search and Support
        Accordion accordion = new Accordion(searchAndSupportAccordion, searchAndSupportAccordionContent, searchAndSupportAccordionButton);
        accordion.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        accordion.isExpanded(AutomationData.WAIT_TIME_3S);
        String[] accordionContentList = accordion.getAccordionContent(AutomationData.WAIT_TIME_3S).split("\\n");
        List<String> accordionList = Arrays.stream(accordionContentList).collect(Collectors.toList());
        accordionList.removeIf(listItems -> listItems.contains(LocaleWeb.HelpCentre.removeFromAccordion));
        assertThat(accordionList,  is(equalTo(Arrays.asList(LocaleWeb.HelpCentre.searchAndSupportLinks))));

        //popular articles
        accordion = new Accordion(popularArticlesAccordion, popularArticlesAccordionContent, popularArticlesAccordionButton);
        accordion.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        accordion.isExpanded(AutomationData.WAIT_TIME_3S);
        accordionContentList = accordion.getAccordionContent(AutomationData.WAIT_TIME_3S).split("\\n");
        accordionList = Arrays.stream(accordionContentList).collect(Collectors.toList());
        accordionList.removeIf(listItems -> listItems.contains(LocaleWeb.HelpCentre.removeFromAccordion));
        assertThat(accordionList,  is(equalTo(Arrays.asList(LocaleWeb.HelpCentre.popularArticlesLinks))));

        //digital demos
        accordion = new Accordion(digitalDemosAccordion, digitalDemosAccordionContent, digitalDemosAccordionButton);
        accordion.clickOnAccordion(AutomationData.WAIT_TIME_3S);
        accordion.isExpanded(AutomationData.WAIT_TIME_3S);
        accordionContentList = accordion.getAccordionContent(AutomationData.WAIT_TIME_3S).split("\\n");
        accordionList = Arrays.stream(accordionContentList).collect(Collectors.toList());
        accordionList.removeIf(listItems -> listItems.contains(LocaleWeb.HelpCentre.removeFromAccordion));
        assertThat(accordionList,  is(equalTo(Arrays.asList(LocaleWeb.HelpCentre.digitalDemosLinks))));
    }
}
