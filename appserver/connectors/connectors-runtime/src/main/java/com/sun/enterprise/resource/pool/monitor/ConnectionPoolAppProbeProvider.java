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


package com.sun.enterprise.resource.pool.monitor;

/**
 * An abstract class that maintains common implementations of various probe
 * providers for applications based monitoring.  All probe providers extend
 * this implementation.
 * 
 * @author Shalini M
 */
public abstract class ConnectionPoolAppProbeProvider {

    public void decrementConnectionUsedEvent(String poolName, String appName) {
    }

    public void connectionUsedEvent(String poolName, String appName) {
    }

    public void connectionAcquiredEvent(String poolName, String appName) {
    }

    public void connectionReleasedEvent(String poolName, String appName) {
    }


}
