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

import org.omg.CosTransactions.Status;
import org.omg.CosTransactions.Resource;
import org.omg.CosTransactions.RecoveryCoordinator;

/** 
 * This used for mimicking a RecoveryCoordinator behavior.
 *
 * @version 1.0
 * @author  Ram Jeyaraman
 */
class TxInflowRecoveryCoordinator extends org.omg.CORBA.LocalObject
        implements RecoveryCoordinator {   
            
    /**
     * Simply returns unknown status. This forces the subordinate to wait
     * until the superior site completes the pending in-doubt transaction.
     *
     * @param res The Resource to be recovered. This is ignored.
     *
     * @return unknown status
     */
    public Status replay_completion(Resource res) {        
        return Status.StatusUnknown;
    }   
}
