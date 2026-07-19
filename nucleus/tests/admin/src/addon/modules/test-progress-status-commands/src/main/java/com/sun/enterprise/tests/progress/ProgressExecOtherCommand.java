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


package com.sun.enterprise.tests.progress;

import javax.inject.Inject;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.CommandRunner;
import com.astra.enterprise.api.admin.Progress;
import com.astra.enterprise.api.admin.ProgressStatus;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/** Example of other command execution with progress status support.
 *
 * @author mmares
 */
@Service(name = "progress-exec-other")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("progress")
@Progress(totalStepCount=40)
public class ProgressExecOtherCommand implements AdminCommand {
    
    @Inject
    CommandRunner commandRunner;
    
    @Override
    public void execute(AdminCommandContext context) {
        ProgressStatus ps = context.getProgressStatus();
        //Do some before logic
        ps.progress("Preparing");
        for (int i = 0; i < 10; i++) {
            doSomeLogic();
            ps.progress(1);
        }
        
        //Execute other command
        final CommandRunner.CommandInvocation commandInvocation = 
                commandRunner.getCommandInvocation("progress-simple", 
                    context.getActionReport().addSubActionsReport(), context.getSubject());
        commandInvocation
                //.subject(context.getSubject())
                .progressStatusChild(ps.createChild("subcommand", 20)) //Number 20 is little bit tricky. Please see javadoc of ProgressStatus
                .execute();
        
        //Do some after logic
        ps.progress("Finishing outer command");
        for (int i = 0; i < 10; i++) {
            doSomeLogic();
            ps.progress(1);
        }
        ps.complete("Finished outer command");
    }
    
    private void doSomeLogic() {
        try {
            Thread.sleep(250L);
        } catch (Exception ex) {
        }
    }
    
}
