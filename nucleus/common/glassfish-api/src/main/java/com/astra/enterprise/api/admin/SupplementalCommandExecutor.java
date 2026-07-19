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
import com.astra.enterprise.api.Param;
import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.component.MultiMap;

import java.io.File;
import java.util.*;

/**
 * An executor responsible for executing supplemental commands registered for a main command
 *
 * @author Vijay Ramachandran
 */
@Contract
public interface SupplementalCommandExecutor {
    
    public Collection<SupplementalCommand> listSuplementalCommands(String commandName);

    public ActionReport.ExitCode execute(Collection<SupplementalCommand> suplementals, Supplemental.Timing time,
                             AdminCommandContext context, ParameterMap parameters, 
                             MultiMap<String, File> optionFileMap);
    
    public interface SupplementalCommand {
        
        public void execute(AdminCommandContext ctxt);
        
        public AdminCommand getCommand();

        public boolean toBeExecutedBefore();

        public boolean toBeExecutedAfter();

        public boolean toBeExecutedAfterReplication();
        
        public FailurePolicy onFailure();

        public List<RuntimeType> whereToRun();

        public ProgressStatus getProgressStatus();

        public void setProgressStatus(ProgressStatus progressStatus);
        
        public Progress getProgressAnnotation();
        
    }
    
}
