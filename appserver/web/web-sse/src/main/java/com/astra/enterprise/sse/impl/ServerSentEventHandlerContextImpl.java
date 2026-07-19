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


package com.astra.enterprise.sse.impl;

import java.util.Set;
import com.astra.enterprise.sse.api.*;

/**
 * WebCommunicationContextImpl class
 *
 * @author Santiago.PericasGeertsen@oracle.com
 */
final class ServerSentEventHandlerContextImpl implements ServerSentEventHandlerContext {

    private final Set<ServerSentEventHandler> handlers;
    private final String path;

    public ServerSentEventHandlerContextImpl(String path, Set<ServerSentEventHandler> handlers) {
        this.path = path;
        this.handlers = handlers;
    }

    public String getPath() {
        return path;
    }

    public Set<ServerSentEventHandler> getHandlers() {
        return handlers;
    }

}
