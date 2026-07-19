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


package org.jvnet.hk2.config;

/**
 * 
 * @author jwells
 */
public abstract class AttributeChanges {
    private String name;

    public AttributeChanges(String name) {
        this.name = name;
    }
    
    abstract String[] values();

    public String getName() {
        return name;
    }
    
}
