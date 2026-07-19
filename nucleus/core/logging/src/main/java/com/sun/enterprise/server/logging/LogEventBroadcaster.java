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


package com.sun.enterprise.server.logging;

import org.jvnet.hk2.annotations.Contract;

/**
 * @author sanshriv
 *
 */
@Contract
public interface LogEventBroadcaster {

    /**
     * Broadcast the log event to registered listeners.
     * @param logEvent
     */
    public void informLogEventListeners(LogEvent logEvent);
    
}
