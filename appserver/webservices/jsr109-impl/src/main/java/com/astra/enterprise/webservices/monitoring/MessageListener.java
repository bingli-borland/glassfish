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


package com.astra.enterprise.webservices.monitoring;

/**
 * This listener interface provides ability to listen to web services
 * requests or responses.
 *
 * @author Jerome Dochez
 */
public interface MessageListener {

    /**
     * Callback when a web service request is processed by an endpoint.
     * @param request the jaxrpc request message trace, transport dependent.
     * @param response the jaxrpc response message trace, transport dependent.
     */
    public void invocationProcessed(MessageTrace request, MessageTrace response);
}
