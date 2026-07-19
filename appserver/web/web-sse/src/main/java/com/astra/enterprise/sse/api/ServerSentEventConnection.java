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

import javax.servlet.http.HttpServletRequest;
import java.io.Closeable;
import java.io.IOException;

/**
 * Represents a Server-Sent Event connection for sending push notifications
 *
 * @author Jitendra Kotamraju
 */
public abstract class ServerSentEventConnection implements Closeable {

    /**
     * Servlet request for Server-Sent Event connection
     *
     * @return servlet request
     */
    public abstract HttpServletRequest getRequest();

    /**
     * Event source's last event ID.
     *
     * @return null if there is no HTTP header in the request
     *         otherwise, last event ID
     */
    public String getLastEventID() {
        return getRequest().getHeader("Last-Event-ID");
    }

    /**
     * Sends the Server-Sent event to client
     *
     * @param eventData Server-Sent event data
     * @throws IOException when there is an error in sending
     * @throws IllegalStateException when called after calling close method
     * @see ServerSentEventData
     */
    public abstract void sendMessage(String eventData) throws IOException;

    /**
     * Sends the Server-Sent event to client
     * @param eventData Server-Sent event data
     * @throws IOException when there is an error in sending
     * @throws IllegalStateException when called after calling close method
     * @see ServerSentEventData
     */
    public abstract void sendMessage(ServerSentEventData eventData)
            throws IOException;

    /**
     * Closes the connection
     */
    public abstract void close();

}
