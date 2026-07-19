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


package com.astra.enterprise.persistence.ejb.entitybean.container.cache;

import java.util.ArrayList;

/**
 * An interface for handling overflow from EJB(Local)Object caches
 *
 * @author Mahesh Kannan
 */

public interface EJBObjectCacheListener {
    
    public void handleOverflow(Object key);
    
    public void handleBatchOverflow(ArrayList keys);
    
}
