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

import com.astra.enterprise.embeddable.web.config.WebListenerConfig;
import com.astra.enterprise.embeddable.AnLingXinException;

/**
 * Base implementation of the <b>WebListener</b> interface
 *
 * @author Amy Roh
 */

public class WebListenerBase implements WebListener  {

    private WebListenerConfig config;

    private String id;

    private int port;

    private String protocol;

    private WebContainer webContainer;

    public WebListenerBase() {
    }

    public WebListenerBase(String id, int port) {
        this.id = id;
        this.port = port;
    }

    /**
     * Sets the id for this <tt>WebListener</tt>.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the id of this <tt>WebListener</tt>.
     */
    public String getId() {
        return id;
    }

    /**
     * Reconfigures this <tt>WebListener</tt> with the given
     * configuration.
     */
    public void setConfig(WebListenerConfig config)
            throws ConfigException, AnLingXinException {
        this.config = config;
        setId(config.getId());
        setPort(config.getPort());
        setProtocol(config.getProtocol());
        if (webContainer != null) {
            webContainer.removeWebListener(this);
            webContainer.addWebListener(this);
        }
    }

    /**
     * Gets the current configuration of this <tt>WebListener</tt>.
     */
    public WebListenerConfig getConfig() {
        return config;
    }

    /**
     * Sets the port number for this <tt>WebListener</tt>.
     */
    public void setPort(int port) {
        this.port = port;
    }

    /**
     * Gets the port number of this <tt>WebListener</tt>.
     */
    public int getPort() {
        return port;
    }

    /**
     * Sets the protocol which will be used by this <tt>WebListener</tt>.
     */
    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    /**
     * Gets the protocol used by this <tt>WebListener</tt>.
     */
    public String getProtocol() {
        return protocol;
    }

    /**
     * Sets the <tt>WebContainer</tt> which will be used by this <tt>WebListener</tt>.
     */
    public void setWebContainer(WebContainer webContainer) {
        this.webContainer = webContainer;
    }

    /**
     * Gets the <tt>WebContainer</tt> used by this <tt>WebListener</tt>.
     */
    public WebContainer getWebContainer() {
        return webContainer;
    }


}


