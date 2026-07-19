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
import javax.enterprise.util.Nonbinding;
import javax.inject.Qualifier;

/**
 * Qualifier for ServerSentEventHandlerContext. If there is Server-Sent Event
 * source, its context can be injected in any EE component. This qualifier
 * identifies the the event source by path.
 *
 * <p>
 * For e.g.:
 * <pre><code>
 * &#64;ServerSentEvent("/foo")
 * public class Foo extends ServerSentEventHandler {
 *     &#64;Inject &#64;ServerSentEventContext("/foo")
 *     ServerSentEventHandlerContext ctxt;
 *
 *     ...
 * }
 * </code></pre>
 *
 * @see ServerSentEventHandlerContext
 * @author Jitendra Kotamraju
 * @author Santiago.PericasGeertsen@oracle.com
 */
@Qualifier
@Target(value = {ElementType.FIELD, ElementType.PARAMETER, ElementType.METHOD})
@Retention(value = RetentionPolicy.RUNTIME)
public @interface ServerSentEventContext {
    /**
     * The URL pattern/path of the source of server-sent events
     */
    public String value() default "";
}
