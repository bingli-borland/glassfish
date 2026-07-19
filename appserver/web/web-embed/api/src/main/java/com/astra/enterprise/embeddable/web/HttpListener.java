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


package com.astra.enterprise.embeddable.web;
        

/**
 * HTTP Listener listens on a TCP port for incoming HTTP connection.
 *
 * @author Rajiv Mordani
 * @author Jan Luehe
 * @author Amy Roh
 */
public class HttpListener extends WebListenerBase  {

    /**
     * Initializes a newly created HttpListener object with HTTP protocol.
     */
    public HttpListener() {
        super();
        this.setProtocol("http");
    }

    public HttpListener(String id, int port) {
        super(id, port);
        this.setProtocol("http");
    }

}
