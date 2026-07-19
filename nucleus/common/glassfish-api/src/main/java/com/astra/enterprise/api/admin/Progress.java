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

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** ProgressStatus of a command.  Indicates this command generates 
 * progress status as it executes.  Use this annotation to inject a 
 * {@link com.astra.enterprise.api.admin.ProgressStatus} instance.  The 
 * ProgressStatus object can be used to asynchronously generate ongoing 
 * progress messages and command completion information.
 *
 * A Command annotated with @Progress will also be a ManagedJob which will be
 * managed by the Job Manager
 * @see com.astra.enterprise.api.admin.ProgressStatus
 * @see com.astra.enterprise.api.admin.JobManager
 * @author mmares
 * @author Bhakti Mehta
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@ManagedJob
public @interface Progress {
    
    /** Optional: Context of the progress.   Generally this is the command
     * name.  The name will be included in the command's progress output.  
     * Default: command name or the server instance name for replicated 
     * commands.  
     */
    public String name() default "";
    
    /** Number of steps necessary to complete the operation. 
     * Value is used to determine percentage of work completed and can be 
     * changed using {@code ProgressStatus.setTotalStepCount}
     * If the step count is not established then a completion percentage
     * will not be included in the progress output.
     * 
     * @see com.astra.enterprise.api.admin.ProgressStatus
     */
    public int totalStepCount() default -1;
    
}
