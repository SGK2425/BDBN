package com.quantum.steps;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/**
 * @Author - Created by Roland Castelino on 18th Feb 2018
 */

public class Logger {

    private static String suffix = "- - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - ";
    private static String banner = "* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *";
    private static String scenario = " ****************************** TEST SCENARIO ******************************";
    private static String warning = "#######################";
    private static final SimpleDateFormat sdf = new SimpleDateFormat("MM.dd:HH.mm.ss");


    /**
     * To be used at start of method to log any action.
     * @param msg
     */
    public static void logAction(final String msg) {
        logThread("  " + msg);
        logThread("  " + suffix);
    }

    /**
     * To be used within methods to log values, debug statements, comments etc.
     * @param msg
     */
    public static void logComment(final String msg) {
        logThread("        -> " + msg);
        logThread("  " + suffix);
    }

    /**
     * To be used to log Warnings
     * @param msg
     */
    public static void logWarning(final String msg) {
        logThread(warning);
        logThread("### WARNING: " + msg);
        logThread(warning);
    }

    /**
     * To be used at start of QAFStep
     * @param stepMsg
     */
    public static void logStep(final String stepMsg) {
        logThread(banner);
        logThread(stepMsg);
        logThread(banner);

    }

    /**
     * To be used only at start of a test scenario
     * @param scenarioMsg
     */
    public static void logStartScenario(final String scenarioMsg) {
        logThread(scenario);
        logThread("TEST STARTED: " + scenarioMsg);
        logThread(scenario);
    }

    /**
     * To print stack trace to logger
     * @param stackTrace StackTraceElement[] getStackTrace of Exception
     */
    public static void logExceptionStackTrace(StackTraceElement[] stackTrace) {
        for (StackTraceElement trace : stackTrace) {
            logThread(String.format(" >>> Exception Stack Trace: %s", trace));
        }
    }

    /**
     * Thread based logging
     * @param message
     */
    private static synchronized void logThread(final String message) {
        String logPrefix = String.format("%s:%s:%s", getTimestamp(), Thread.currentThread().getName(), message);
        System.out.println(logPrefix);
        System.out.flush();
    }

    /**
     * Get TimeStamp for logs
     * @return
     */
    private static synchronized String getTimestamp() {
        sdf.setTimeZone(TimeZone.getTimeZone("America/New_York"));
        return  sdf.format(new Timestamp(System.currentTimeMillis()));
    }
}
