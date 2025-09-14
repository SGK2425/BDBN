package com.quantum.interfaces;

public interface OnGuardInterface {


    /**
     * User click on OnGuard Card
     *
     * @throws Exception
     */
    void clickOnOnGuardCard() throws Exception;

    /**
     * User validate OnGuard Modal
     *
     * @throws Exception
     */
    void verifyOnGuardModal() throws Exception;

    /**
     * User validate OnGuard Modal is greyed out
     *
     * @throws Exception
     */
    void verifyOnGuardCardIsGreyedOut() throws Exception;
}
