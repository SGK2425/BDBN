package com.quantum.steps.transactions;

import java.util.HashMap;

/**
 * Manage Card Object Class
 */
public class ManageCardTransaction {

    // Values of individual transactions
    private static ThreadLocal<Boolean> isCardLocked = new ThreadLocal<>();
    private ThreadLocal<HashMap<String, String>> manageCardObject = ThreadLocal.withInitial(HashMap::new);

    /**
     * Get the ManageCard Data Object
     */
    public HashMap<String, String> getManageCardObject() {
        return manageCardObject.get();
    }

    /**
     * Set the ManageCard Data Object
     *
     * @param manageCardObj
     */
    public void setManageCardObject(HashMap<String, String> manageCardObj) {
        this.manageCardObject.set(manageCardObj);
    }

    /**
     * Get the isCardLocked value
     */
    public Boolean getCardLocked() {
        return isCardLocked.get();
    }

    /**
     * Set isCardLocked value
     */
    public void setCardLocked(Boolean isCardLockedValue) {
        isCardLocked.set(isCardLockedValue);
    }
}
