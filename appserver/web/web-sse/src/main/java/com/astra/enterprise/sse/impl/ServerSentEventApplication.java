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

import com.astra.enterprise.sse.api.ServerSentEventHandler;

import javax.enterprise.context.spi.CreationalContext;
import javax.servlet.AsyncContext;
import javax.servlet.http.HttpServletRequest;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * ServerSentEventApplicationImpl class.
 *
 * @author Jitendra Kotamraju
 */
final class ServerSentEventApplication {

    private final Set<ServerSentEventHandler> handlers;
    private final String path;
    private final ServerSentEventHandlerContextImpl context;
    private final Class<?> clazz;
    
    ServerSentEventApplication(Class<?> clazz, String path) {
        this.clazz = clazz;
        this.path = path;
        handlers = new CopyOnWriteArraySet<ServerSentEventHandler>();
        context = new ServerSentEventHandlerContextImpl(path, handlers);
    }

    ServerSentEventConnectionImpl createConnection(HttpServletRequest request, ServerSentEventHandler sseh,
            CreationalContext<?> cc, AsyncContext ac) {
        ServerSentEventConnectionImpl con = new ServerSentEventConnectionImpl(this, request, sseh, cc, ac);
        handlers.add(sseh);
        return con;
    }

    void destroyConnection(ServerSentEventConnectionImpl connection) {
        handlers.remove(connection.sseh);
    }
    
    ServerSentEventHandlerContextImpl getHandlerContext() {
        return context;
    }

    Class<?> getHandlerClass() {
        return clazz;
    }
    
    String getPath() {
        return path;
    }

}
