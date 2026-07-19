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

import java.util.Date;
import com.astra.enterprise.api.admin.progress.ProgressStatusMirroringImpl;

/** Base interface of progress status implementation. Provides information
 * about overall progress.
 *
 * @author mmares
 */
public interface CommandProgress extends ProgressStatus {
    
    public static final String EVENT_PROGRESSSTATUS_CHANGE = "ProgressStatus/change";
    public static final String EVENT_PROGRESSSTATUS_STATE = "ProgressStatus/state";
    
    /** Timestamp of command complete event or {@code null} for running command
     */ 
    public Date getEndTime();
    
    /** Timestamp of command creation
     */
    public Date getStartTime();
    
    /** Creates child for mirroring (supplemental commands)
     */
    public ProgressStatusMirroringImpl createMirroringChild(int allocatedSteps);
    
    /** Unique id of this command
     */
    public String getId();
    
    public String getName();
    
    public float computeCompletePortion();
    
    public String getLastMessage();
    
    public void setEventBroker(AdminCommandEventBroker eventBroker);
    
    public int computeSumSteps();
    
    public boolean isSpinnerActive();
    
}
