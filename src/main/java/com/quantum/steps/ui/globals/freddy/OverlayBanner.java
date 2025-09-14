package com.quantum.steps.ui.globals.freddy;

import com.quantum.locale.LocaleWeb;
import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class OverlayBanner extends PageObject_Base {
    private By bannerLocator;
    private By bannerHeader;
    private By bannerBody;
    private By bannerButtonStay;
    private By bannerButtonLeave;

    private By bannerContent;
    private int waitingTime = AutomationData.WAIT_TIME_1S;

    public static class Builder {
        private By bannerLocator;
        private By bannerHeader;
        private By bannerBody;
        private By bannerButtonStay;
        private By bannerButtonLeave;

        private By bannerContent;

        public Builder(By bannerLocator) {
            this.bannerLocator = bannerLocator;
        }

        public Builder withBannerHeader(By bannerHeader) {
            this.bannerHeader = bannerHeader;
            return this;
        }

        public Builder withBannerContent(By bannerContent){
            this.bannerContent = bannerContent;
            return this;
        }
        public Builder withBannerBody(By bannerBody) {
            this.bannerBody = bannerBody;
            return this;
        }

        public Builder withBannerBtnStay(By bannerButtonStay) {
            this.bannerButtonStay = bannerButtonStay;
            return this;
        }

        public Builder withBannerBtnLeave(By bannerButtonLeave) {
            this.bannerButtonLeave = bannerButtonLeave;
            return this;
        }

        public OverlayBanner build() {
            OverlayBanner banner = new OverlayBanner();
            banner.bannerLocator = this.bannerLocator;
            banner.bannerHeader = this.bannerHeader;
            banner.bannerBody = this.bannerBody;
            banner.bannerButtonStay = this.bannerButtonStay;
            banner.bannerButtonLeave = this.bannerButtonLeave;
            banner.bannerContent = this.bannerContent;
            return banner;
        }
    }
    private OverlayBanner() {
    }

    /**
     * validate if banner is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean isOverlayBannerPresent() throws Exception {
        try {
            getElementChainedByAndTime(this.bannerLocator, this.bannerHeader, this.waitingTime);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * validate if banner header is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkBannerHeader() throws Exception {
        WebElement headerElement;
        try {
            headerElement = getElementChainedByAndTime(this.bannerLocator, this.bannerHeader, this.waitingTime);
            return headerElement.getAttribute("innerText").equals(LocaleWeb.OverLayBanner.overlayBannerHeaderTXT);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * validate if banner body is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkBannerBody() throws Exception {
        WebElement bodyElement;
        try {
            bodyElement = getElementChainedByAndTime(this.bannerLocator, this.bannerBody, this.waitingTime);
            return bodyElement.getAttribute("innerText").equals(LocaleWeb.OverLayBanner.overlayBannerBodyTXT);
        } catch (Exception e) {
            return false;
        }
    }
    /**
     * validate if banner body is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkErrorInlineBannerBody() throws Exception {
        WebElement bodyElement;
        Logger.logComment(String.format("Checking Banner Link Locator: %s", this.bannerBody));
        try {
            bodyElement = getElementChainedByAndTime(this.bannerLocator, this.bannerBody, this.waitingTime);
            Logger.logComment(String.format("Verifying Error Banner link '%s' txt is matching'", bodyElement.getAttribute("innerText")));
            return bodyElement.isDisplayed();
        } catch (Exception e) {
            e.printStackTrace();
            Logger.logWarning("Error Banner Body link NOT found");
            return false;
        }
    }
    /**
     * validate if banner content is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkInlineBannerContent() throws Exception {
        WebElement contentElement;
        Logger.logComment(String.format("Checking Banner Content Locator: %s", this.bannerContent));
        try {
            contentElement = getElementChainedByAndTime(this.bannerLocator, this.bannerContent, this.waitingTime);
            Logger.logComment(String.format("Verifying Error Banner Content '%s' txt on info is matching'", contentElement.getAttribute("innerText")));
            return contentElement.isDisplayed();
        } catch (Exception e) {
            e.printStackTrace();
            Logger.logWarning("Inline Banner Content NOT found");
            return false;
        }
    }
    /**
     * validate if banner header is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkInlineBannerHeader() throws Exception {
        WebElement headerElement;
        Logger.logComment(String.format("Checking Banner Header Locator: %s", this.bannerHeader));
        try {
            headerElement = getElementChainedByAndTime(this.bannerLocator, this.bannerHeader, this.waitingTime);
            Logger.logComment(String.format("Verifying Error Banner Header '%s' txt is matching'", headerElement.getAttribute("innerText")));
            return headerElement.isDisplayed();
        } catch (Exception e) {
            e.printStackTrace();
            Logger.logWarning("Inline Banner Header NOT found");
            return false;
        }
    }
    /**
     * click on Inline banner link
     */
    public void clickInlineError() throws Exception {
        WebElement btn = getElementChainedByAndTime(this.bannerLocator, this.bannerBody, this.waitingTime);
        btn.click();
    }
    /**
     * validate if banner stay btn is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkBannerStayBtn() throws Exception {
        WebElement btn;
        try {
            btn = getElementChainedByAndTime(this.bannerLocator, this.bannerButtonStay, this.waitingTime);
            return btn.getAttribute("innerText").trim().equals(LocaleWeb.OverLayBanner.overlayBannerStayBtnTXT);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * validate if banner leave btn is present on screen
     *
     * @return true/false
     * @throws Exception
     */
    public boolean checkBannerLeaveBtn() throws Exception {
        WebElement btn;
        try {
            btn = getElementChainedByAndTime(this.bannerLocator, this.bannerButtonLeave, this.waitingTime);
            return btn.getAttribute("innerText").trim().equals(LocaleWeb.OverLayBanner.overlayBannerLeaveBtnTXT);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * click on banner leave btn
     *
     * @return true/false
     * @throws Exception
     */
    public boolean clickLeaveBtn() throws Exception {
        WebElement btn;
        try {
            btn = getElementChainedByAndTime(this.bannerLocator, this.bannerButtonLeave, this.waitingTime);
            btn.click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * click on banner stay btn
     *
     * @return true/false
     * @throws Exception
     */
    public boolean clickStayBtn() throws Exception {
        WebElement btn;
        try {
            btn = getElementChainedByAndTime(this.bannerLocator, this.bannerButtonStay, this.waitingTime);
            btn.click();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
