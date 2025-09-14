package tests;

import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;
import com.quantum.steps.PageObject_Base;
import org.testng.annotations.BeforeClass;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */


public class TEST_Base extends PageObject_Base {
    @BeforeClass
    public static void setUp() {
        try {
            Logger.logAction("HERE TEST_BASE");
            BaseTest.setUp();
            PageObject_Base.setUp();
        } catch (Exception e) {
            Logger.logWarning("FAILED IN SETUP");
        }
    }


}