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


package com.sun.enterprise.security.audit;

import org.jvnet.hk2.annotations.Contract;


/**
 * Defines the behavior for audit manager implementations.
 * 
 * @author tjquinn
 */
@Contract
public interface AuditManager {
    /**
     * Loads all audit modules.
     */
    public void loadAuditModules();
    
    /**
     * Reports authentication events to registered audit modules.
     * 
     * @param user
     * @param realm
     * @param success 
     */
    public void authentication(String user, String realm, boolean success);
    
    /**
     * Reports server start-up event to registered audit modules.
     */
    public void serverStarted();
    
    /**
     * Reports server shutdown event to registered audit modules.
     */
    public void serverShutdown();
    
    /**
     * Returns whether auditing is turned on.
     * 
     * @return 
     */
    public boolean isAuditOn();
}
