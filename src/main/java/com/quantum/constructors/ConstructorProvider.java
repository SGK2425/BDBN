package com.quantum.constructors;

import com.quantum.steps.BaseTest;
import com.quantum.steps.Logger;

import java.util.ArrayList;
import java.util.List;

public class ConstructorProvider {
    /**
     * Constructor provider
     *
     * @param web
     * @param mWeb
     * @param mobile
     * @param olb
     * @throws Exception
     */
    public static <T> T getObject(T mobile, T mWeb, T web, T olb) throws Exception {
        T classObject = null;
        if (BaseTest.isMobileDevice()) {
            logInfoAndSetOthersToNull(mobile, new ArrayList<T>() {
                {
                    add(web);
                    add(mWeb);
                    add(olb);
                }
            });
            classObject = mobile;
        } else if (BaseTest.isDesktop()) {
            if (BaseTest.isMobileURL()) {
                if (mWeb != null) {
                    logInfoAndSetOthersToNull(mWeb, new ArrayList<T>() {
                        {
                            add(web);
                            add(mobile);
                            add(olb);
                        }
                    });

                    classObject = mWeb;
                }
            } else if (BaseTest.isWebURL()) {
                logInfoAndSetOthersToNull(web, new ArrayList<T>() {
                    {
                        add(mWeb);
                        add(mobile);
                        add(olb);
                    }
                });

                classObject = web;
            } else {
                logInfoAndSetOthersToNull(olb, new ArrayList<T>() {
                    {
                        add(web);
                        add(mWeb);
                        add(mobile);
                    }
                });

                classObject = olb;
            }
        }
        if (classObject == null) {
            Logger.logWarning("Unsupported via Constructor Provider");
        }
        return classObject;
    }

    /**
     * Log information and set other objects to null
     * @param obj
     * @param others
     * @param <T>
     * @throws Exception
     */
    private static <T> void logInfoAndSetOthersToNull(T obj, List<T> others) throws Exception {
        int nullCount = 0;

        if (obj == null) {
            nullCount++;
            Logger.logComment(String.format("Constructor provider evaluates that platform (%s) is not supported for the main class.", BaseTest.getPlatform()));
        }
        else
        {
            Logger.logComment(String.format("Constructor provider evaluates that platform %s is supported for class %s", BaseTest.getPlatform(), obj.getClass().getCanonicalName()));
        }

        for (T otherObject : others) {
            if(otherObject == null)
                nullCount++;
            else
                Logger.logComment(String.format("Constructor provider evaluates that other class (%s) object for platform (%s) is present.",
                        otherObject.getClass().getCanonicalName(), BaseTest.getPlatform()));

            otherObject = null;
        }

        if(nullCount == others.size() + 1)
            Logger.logWarning(String.format("All class objects must not be null for %s", BaseTest.getPlatform()));
    }
}