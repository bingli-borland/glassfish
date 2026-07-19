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


/*
 * ReplicationManager.java
 *
 * Created on December 20, 2005, 1:44 PM
 *
 */

package com.astra.enterprise.web.ha.session.management;


import org.glassfish.ha.store.api.BackingStore;
import org.glassfish.ha.store.api.BackingStoreException;

import java.util.concurrent.CountDownLatch;

/**
 *
 * @author Larry White
 * @author Rajiv Mordani
 */
public interface ReplicationManager {
    
    public String getApplicationId();

    public Object getReplicationSessionMonitor(String id);
    
//    public void processMessage(ReplicationState message);
//
//    public void processQueryMessage(ReplicationState message, String returnInstance);
    
    public void repair(long repairStartTime);
    
    public void repair(long repairStartTime, boolean checkForStopping);
    
    public void respondToFailure(String instanceName, boolean checkForStopping);
    

//    public <V> V __load(String id, String version, JxtaBackingStoreImpl jxtaBackingStore)
//            throws BackingStoreException;

    public <V> V __load(String id, String version, BackingStore backingStore)
            throws BackingStoreException;

    public int processExpiredSessions();
    
}
