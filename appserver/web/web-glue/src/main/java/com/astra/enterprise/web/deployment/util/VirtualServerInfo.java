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


package com.astra.enterprise.web.deployment.util;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * This class holds information about a web server virtual 
 * engine configuration
 *
 * @author Jerome Dochez
 */
public class VirtualServerInfo {
    
    /**
     * Holds value of property host.
     */
    private String host;
    
    /**
     * Holds value of property port.
     */
    private int port;
    
    /**
     * Holds value of property protocol.
     */
    private String protocol;
    
    /** Creates a new instance of VirtualServerInfo */
    public VirtualServerInfo(String protocol, String host, int port) {
        this.protocol = protocol;
        this.host = host;
        this.port = port;
    }
    
    /**
     * Getter for property serverName.
     * @return Value of property serverName.
     */
    public String getHost() {
        return this.host;
    }
    
    /**
     * Getter for property port.
     * @return value of property port.
     */
    public int getPort() {
       return this.port;
    }
    
    /**
     * Getter for property protocol.
     * @return Value of property protocol.
     */
    public String getProtocol() {
        return this.protocol;
    }
    
    /**
     * @return the web server root URL
     */
    public URL getWebServerRootURL() throws MalformedURLException {
        return new URL(protocol, host, port, "");
    }
}
