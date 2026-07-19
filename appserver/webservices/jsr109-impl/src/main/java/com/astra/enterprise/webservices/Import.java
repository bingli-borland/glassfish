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


package com.astra.enterprise.webservices;

public class Import {
    
    private String namespace;
    private String location;
    
    public Import() {}
    
    public Import(String ns, String loc) {
        this.namespace = ns;
        this.location = loc;
    }
    
    public String getNamespace() {
        return this.namespace;
    }
    
    public String getLocation() {
        return this.location;
    }
    
    public void setLocation(String loc) {
        this.location = loc;
    }
    
    public void setNamespace(String ns) {
        this.namespace = ns;
    }
}
