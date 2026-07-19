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


package com.sun.enterprise.resource.listener;

import com.sun.appserv.connectors.internal.spi.BadConnectionEventListener;

import javax.resource.spi.ConnectionEvent;

/**
 * Adapter to BadConnectionEventListener
 *
 * @author Jagadish Ramu
 */
public abstract class ConnectionEventListener implements javax.resource.spi.ConnectionEventListener,
        BadConnectionEventListener {

    public void badConnectionClosed(ConnectionEvent ce) {
        //do nothing as of now
    }

    public void connectionAbortOccurred(ConnectionEvent ce) {
        //Do nothing.
    }
}
