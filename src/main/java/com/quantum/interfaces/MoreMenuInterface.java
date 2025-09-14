package com.quantum.interfaces;

public interface MoreMenuInterface {

    /**
     * Validate every link within More Menu
     *
     * @throws Exception
     */
    void validateMenuOptions() throws Exception;

    /**
     * Click on a specific option within the Pay & Transfer Menu
     *
     * @param menuOption label of menu option to be clicked
     * @throws Exception
     */
    void clickPayAndTransferOption(String menuOption) throws Exception;

    /**
     * Click on a specific option within the More Menu
     *
     * @param menuOption label of menu option to be clicked
     * @throws Exception
     */
    void clickMenuOption(String menuOption) throws Exception;

    /**
     * Click on a specific external link within the More Menu and go to its content
     *
     * @param externalLink label of external link to be clicked
     * @throws Exception
     */
    void followExternalLink(String externalLink) throws Exception;

}
