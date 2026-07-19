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


package com.astra.enterprise.api.admin;

import com.astra.enterprise.api.ActionReport;

/**
 *
 * @author Martin Mares
 * @author Bhakti Mehta
 */
public interface AdminCommandState {
    
    public static final String EVENT_STATE_CHANGED = "AdminCommandInstance/stateChanged";
    
    public enum State {
        PREPARED, RUNNING, COMPLETED, RECORDED, RUNNING_RETRYABLE, FAILED_RETRYABLE, REVERTING, REVERTED;
    }
    
    public State getState();
    
    /** Completes whole progress and records result
     * 
     * @param actionReport result message
     *
     */
    public void complete(ActionReport actionReport);
    
    public ActionReport getActionReport();
    
    /** Are there data in outbound payload or not.
     */
    public boolean isOutboundPayloadEmpty();
    
    public String getId();
    
    

}
