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


package com.astra.enterprise.internal.embedded;

import org.jvnet.hk2.annotations.Contract;

/**
 * Listener type contract to be notified of embedded server creation and
 * destruction.
 *
 * @author Jerome Dochez
 */
@Contract
public interface EmbeddedLifecycle {

    /**
     * Notification of embedded server creation
     * @param server the newly created server
     */
    public void creation(Server server);

    /**
     * Notification of embedded server destruction
     * @param server the stopped embedded server instance
     */
    public void destruction(Server server);
}
