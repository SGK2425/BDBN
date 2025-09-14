package com.quantum.steps.ui.gci.landingAndReview;

import com.quantum.interfaces.gci.LandingAndReviewInterface;
import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;

import static org.testng.Assert.assertTrue;


public abstract class LandingAndReviewPageBase extends PageObject_Base implements LandingAndReviewInterface {

  private static final By landingPageHeadText = By.xpath(String.format("//h1[contains(text(),'%s')]", LocaleWeb.GCILandingAndReviewScreen.landingPageHeader));

  public void validateLandingPageHeader() throws Exception {
    verifyLinkOnNewWindow(LocaleWeb.GCILandingAndReviewScreen.landingPageURLText);
  }
}