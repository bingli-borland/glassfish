/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package com.sun.jdo.spi.persistence.support.sqlstore.ejb;

/**
 * This interface should be implemented by any one interested in receiveing 
 * lifecycle events.
 * @author Mitesh Meswani
 */
public interface ApplicationLifeCycleEventListener {
    /**
     * This method is called when an application is unloaded.
     * @param classLoader classLoader used to load the application 
     */ 
    void notifyApplicationUnloaded(ClassLoader classLoader);
}
