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


package com.astra.enterprise.security.services.common;

import javax.inject.Singleton;

import org.jvnet.hk2.annotations.Service;

/**
 * The StateManager determines the security service instance selection.
 */
@Service
@Singleton
public class StateManager {
    // private String current;
    private String current = "default";
    
    public void setCurrent(String current) {
        this.current = current;
    }
    
    public String getCurrent() {
        return current;
    }
}
