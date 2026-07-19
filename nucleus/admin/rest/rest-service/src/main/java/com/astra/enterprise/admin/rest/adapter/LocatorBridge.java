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


package com.astra.enterprise.admin.rest.adapter;

import javax.inject.Singleton;

import org.glassfish.hk2.api.ServiceLocator;

/**
 * This is a bridge from one service locator to another, which is not related via
 * parentage
 * 
 * @author jwells
 *
 */
@Singleton
public class LocatorBridge {
    private final ServiceLocator remoteLocator;
    
    public LocatorBridge(ServiceLocator remoteLocator) {
        this.remoteLocator = remoteLocator;
    }
    
    public ServiceLocator getRemoteLocator() {
        return remoteLocator;
    }

    public String toString() {
        return "LocatorBridge(" + remoteLocator + "," + System.identityHashCode(this) + ")";
    }
}
