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


package com.astra.enterprise.sse.api;

import java.util.Set;

/**
 * A context class that gives access to all the active handlers for a
 * Server-Sent Event path.
 *
 * @author Santiago.PericasGeertsen@oracle.com
 */
public interface ServerSentEventHandlerContext<T extends ServerSentEventHandler> {

    /**
     * Returns the path for Server-Sent event handlers
     *
     * @return path for the Server-Sent event handlers
     */
    public String getPath();

    /**
     * Returns all the active Server-Sent event handlers for a path
     *
     * @return all the active handlers
     */
    public Set<T> getHandlers();
    
}
