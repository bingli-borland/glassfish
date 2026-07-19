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
 * PEReplicationReceiver.java
 *
 * Created on January 30, 2006, 11:33 AM
 *
 */

package com.sun.enterprise.web;

import org.apache.catalina.LifecycleException;

/**
 *
 * @author Larry White
 */
public class PEReplicationReceiver implements ReplicationReceiver {
    
    /** Creates a new instance of PEReplicationReceiver */
    public PEReplicationReceiver(EmbeddedWebContainer embedded) {
    }
    
    public void init() {
        //no-op
    }
    
    public void stop() throws LifecycleException {
        //no-op
    }
    
}
