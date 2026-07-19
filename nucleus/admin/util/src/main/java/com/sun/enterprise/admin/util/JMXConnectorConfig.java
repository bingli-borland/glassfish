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


package com.sun.enterprise.admin.util;

public class JMXConnectorConfig {
    
    private String host=null;
    private String port=null;
    private String user=null;
    private char[] password=null;
    private String protocol=null;    
    

    public JMXConnectorConfig() {}
    
    
    
    public JMXConnectorConfig(String host, String port, 
        String user, char[] password, String protocol)
    {
        this.host=host;
        this.port=port;
        this.user=user;
        this.password=password;
        this.protocol=protocol;
    }

    
    public String getHost() {
        return host;
    }

    public String getPort() {
        return port;
    }
    
    public String getUser() {
        return user;
    }

    public char[] getPassword() {
        return password;
    }

    public String getProtocol() {
        return protocol;
    }
}
