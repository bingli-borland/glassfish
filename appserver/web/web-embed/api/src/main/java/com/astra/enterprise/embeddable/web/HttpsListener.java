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

import com.astra.enterprise.embeddable.web.config.SslConfig;

/**
 * HTTPS Listener which listens on a protocol that is secured.
 * SSL configuration element will be used to initialize security settings.
 *
 * @author Rajiv Mordani
 * @author Amy Roh
 *
 * @see SslConfig
 */
public class HttpsListener extends WebListenerBase  {

    private SslConfig sslConfig;

    /**
     * Initializes a newly created HttpsListener object with HTTPS protocol.
     */
    public HttpsListener() {
        super();
        this.setProtocol("https");
    }


    public HttpsListener(String id, int port) {
        super(id, port);
        this.setProtocol("https");
    }

    /**
     * Sets the SSL configuration for this web listener
     */
    public void setSslConfig(SslConfig sslConfig) {
        this.sslConfig = sslConfig;
    }

    /**
     * Gets the SslConfig for this web listener
     */
    public SslConfig getSslConfig() {
        return sslConfig;
    }
    
    
}
