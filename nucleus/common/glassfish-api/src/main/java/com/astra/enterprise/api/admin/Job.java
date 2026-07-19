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

import java.io.File;
import java.io.Serializable;
import java.util.List;

/** Represents running (or finished) command instance.
 *
 *
 * @author Martin Mares
 * @author Bhakti Mehta
 */
public interface Job extends AdminCommandState, Serializable {
    
    /** Command progress only if it is supported by command
     */
    public CommandProgress getCommandProgress();
    
    public void setCommandProgress(CommandProgress commandProgress);
    
    public void complete(ActionReport report, Payload.Outbound outbound);
    
    /** Change state to reverting. Command Can use it to send info about reverting
     * to Job management infrastructure.
     */
    public void revert();
    
    public AdminCommandEventBroker getEventBroker();

    public List<String> getSubjectUsernames();

    public String getName();

    public long getCommandExecutionDate();

    public Payload.Outbound getPayload();

    public File getJobsFile() ;

    public void setJobsFile(File jobsFile) ;

    public String getScope();

    public long getCommandCompletionDate();
    
    /** Job will be considered as retryable after fail. It means that checkpoint
     * will not be deleted and revert or continue can be decided by the user.
     */
    public void setFailToRetryable(boolean value);
    
    public ParameterMap getParameters();
    
}
