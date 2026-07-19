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


package org.apache.catalina.connector;

import org.glassfish.grizzly.http.server.HttpHandler;

/**
 * Abstract the protocol implementation, including threading, etc.
 * Processor is single threaded and specific to stream-based protocols,
 * will not fit Jk protocols like JNI.
 * <p/>
 * This is the main interface to be implemented by a coyote connector.
 * (In contrast, Adapter is the main interface to be implemented by a
 * coyote servlet container.)
 *
 * @author Remy Maucherat
 * @author Costin Manolache
 * @see HttpHandler
 */
public interface ProtocolHandler {
    /**
     * Pass config info.
     */
    void setAttribute(String name, Object value);

    Object getAttribute(String name);

    /**
     * The adapter, used to call the connector.
     */
    void setHandler(HttpHandler handler);

    HttpHandler getHandler();

    /**
     * Init the protocol.
     */
    void init() throws Exception;

    /**
     * Start the protocol.
     */
    void start() throws Exception;

    void destroy() throws Exception;
}
