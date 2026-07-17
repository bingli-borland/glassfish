/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.server.logging;

/**
 * @author sanshriv
 *
 */
public interface LogEventListener {
    
    /**
     * Callback listener that will receive event notifications
     * when a log message is published to the server log file.
     * @param event
     */
    public void messageLogged(LogEvent event);

}
