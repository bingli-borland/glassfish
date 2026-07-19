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


package com.sun.jts.CosTransactions;

import org.omg.CosTransactions.Resource;
import org.omg.CosTransactions.Synchronization;
import org.omg.CosTransactions.RecoveryCoordinator;

/** 
 * This used for mimicking a superior TopCoordinator behavior.
 *
 * @version 1.0
 * @author  Ram Jeyaraman
 */
class TxInflowCoordinator extends TopCoordinator {
        
    /**
     * Simply returns a recovery coordinator.
     *  
     * @return a RecoveryCoordinator object that could be used by a subordinate
     * TopCoordinator to replay completion.
     */
    public RecoveryCoordinator register_resource(Resource res) {
        return new TxInflowRecoveryCoordinator();
    }

    /**
     * Ignores synchronization registrations from the subordinate. The 
     * synchronization flows will be initiated when the superior initiates
     * a transaction completion.
     * 
     * @see XATerminatorImpl
     */
    public void register_synchronization(Synchronization sync) {}  
}
