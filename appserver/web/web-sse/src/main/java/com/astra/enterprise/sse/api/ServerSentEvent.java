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

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * {@code ServerSentEvent} indicates a server component that pushes
 * notifications to clients via a HTTP connection. Browser applications
 * typically use <a href="http://dev.w3.org/html5/eventsource/">EventSource</a>
 * API to connect to this source of server-sent events.
 *
 * <p>
 * Server component class needs to have {@code ServerSentEvent} annotation and
 * provides the implementation of {@code ServerSentEventHandler}. For example:
 * <pre><code>
 *     &#64;ServerSentEvent("/foo")
 *     public class FooHandler extends ServerSentEventHandler {
 *         ...
 *     }
 * </code></pre>
 *
 * @author Jitendra Kotamraju
 * @author Santiago.PericasGeertsen@oracle.com
 */
@Target(value = {ElementType.TYPE})
@Retention(value = RetentionPolicy.RUNTIME)
public @interface ServerSentEvent {

    /**
     * The URL pattern of the source of server-sent events
     */
    public String value();

}


