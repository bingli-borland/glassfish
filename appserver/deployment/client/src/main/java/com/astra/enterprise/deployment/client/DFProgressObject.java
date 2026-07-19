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


package com.astra.enterprise.deployment.client;

import javax.enterprise.deploy.spi.status.ProgressObject;

/**
 * This interface extends the JSR88 interface for providing 
 * deployment operations feedback and progress information. 
 * In particular, it allows to retrieve the complete JES 
 * deployment status object with all the phases information.
 *
 * @author Jerome Dochez
 */
public abstract class DFProgressObject implements ProgressObject {
    
    /** 
     * Once the progress object has reached a completed or 
     * failed state, this API will permit to retrieve the 
     * final status information for the deployment
     * @return the deployment status
     */
    public abstract DFDeploymentStatus getCompletedStatus();
    
    /**
     * Waits for the operation which this progress object is monitoring to 
     * complete.
     * @return the completed status
     */
    public DFDeploymentStatus waitFor() {
        DFDeploymentStatus status = null;
        do {
            try {
                Thread.currentThread().sleep(100);
            } catch (InterruptedException ie) {
                // Exception swallowed deliberately
            }
            status = getCompletedStatus();
        } while(status == null);
        return status;
    }
}
