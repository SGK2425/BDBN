package com.quantum.steps.ui.emt.history.listAndDetails;

import com.quantum.interfaces.ETransferHistoryInterface;
import com.quantum.steps.PageObject_Base;
import org.openqa.selenium.By;

public abstract class ETransferHistoryBase extends PageObject_Base implements ETransferHistoryInterface {
    public static final By detailsPageContentXpath = By.xpath("./div");
}
