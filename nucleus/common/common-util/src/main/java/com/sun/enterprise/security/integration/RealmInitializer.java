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


package com.sun.enterprise.security.integration;

import java.security.Principal;

/**
 * Interface to facilitate Initialization of the injected Realm Instance with Application Descriptor info 
 *  see com.sun.enterprise.web.WebContainer  and com.sun.web.security.RealmAdapter
 */
public interface RealmInitializer  {

    public void initializeRealm(Object bundledescriptor, boolean isSystemApp,String realmName);

    //TODO: FIXME, dilution paramater type from Container to Object
    public void setVirtualServer(Object container);

    /**
     * Clean up security and policy context.
     */
    public void logout();

    public void updateWebSecurityManager();

}
