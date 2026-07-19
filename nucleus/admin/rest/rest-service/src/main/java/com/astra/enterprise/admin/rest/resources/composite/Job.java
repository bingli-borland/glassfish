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


package com.astra.enterprise.admin.rest.resources.composite;

import com.astra.enterprise.admin.rest.composite.RestModel;
import org.jvnet.hk2.annotations.Service;

/**
 * This model holds information for detached jobs
 * @author jdlee
 */
@Service
public interface Job extends RestModel {
    /**
     * The ID of this job
     */
    String getJobId();
    void setJobId(String jobid);

    /**
     * Command being executed 
     */
    String getJobName();
    void setJobName(String jobName);

    /**
     *  The date and time the job was executed 
     */
    String getExecutionDate();
    void setExecutionDate(String executionDate);

    /**
     *  The date and time the job was completed 
     */
    String getCompletionDate();
    void setCompletionDate(String completionDate);

    /**
     * The message, if any, from the command 
     */
    String getMessage();
    void setMessage(String message);

    /**
     * Completion code for this job, if completed 
     */
    String getExitCode();
    void setExitCode(String exitCode);

    /**
     * The user who executed the command 
     */
    String getUser();
    void setUser(String user);

    /**
     * The current state of the command's execution
     */
    String getJobState();
    void setJobState(String state);
}
