package com.quantum.interfaces;

public interface ExperienceDialogInterface {

    /**
     * Asserts that ExperienceDialog appears on the page.
     * @throws Exception
     */
    boolean verifyExistenceOfDialog() throws Exception;

    /**
     * Closes Experience dialog of open
     * @throws Exception
     */
    void closeExperienceDialog() throws Exception;
}