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


package com.sun.appserv.connectors.internal.spi;


/**
 * Listener to get naming events about Connector Objects like <i>Connector Resource, <br>
 * Connector Connection Pool</i>
 * @author Jagadish Ramu
 */
public interface ConnectorNamingEventListener{

    /**
     * Listeners registered for the event will get notified via this method.<br>
     * Listeners interested in the event will override this method and perform their required operations.
     * @param event
     */
    public void connectorNamingEventPerformed(ConnectorNamingEvent event);
}
