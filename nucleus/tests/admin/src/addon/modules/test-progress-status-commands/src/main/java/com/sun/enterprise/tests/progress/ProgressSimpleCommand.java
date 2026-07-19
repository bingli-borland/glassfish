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

import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.ManagedJob;
import com.astra.enterprise.api.admin.Progress;
import com.astra.enterprise.api.admin.ProgressStatus;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/** Basic progress status example.
 * Contains 10 steps 
 *
 * @author mmares
 */
@Service(name = "progress-simple")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("progress")
@ManagedJob
@Progress
//@RestEndpoints({
//    @RestEndpoint(configBean=Domain.class,
//        opType=RestEndpoint.OpType.GET, 
//        path="progress", 
//        description="SimpleProgress",
//        useForAuthorization=true)
//})
public class ProgressSimpleCommand implements AdminCommand {
    
    @Param(name="nototalsteps", primary=false, optional=true, defaultValue="false")
    boolean noTotalSteps;
    
    @Override
    public void execute(AdminCommandContext context) {
        ProgressStatus ps = context.getProgressStatus();
        if (!noTotalSteps) {
            ps.setTotalStepCount(10);
        }
        ps.progress("Parsing");
        doSomeLogic();
        ps.progress(1, "Working on main part");
        for (int i = 0; i < 7; i++) {
            doSomeLogic();
            ps.progress(1);
        }
        ps.progress(1, "Cleaning");
        doSomeLogic();
        ps.complete("Finished");
        context.getActionReport().appendMessage("All done");
    }
    
    private void doSomeLogic() {
        try {
            Thread.sleep(500L);
        } catch (Exception ex) {
        }
    }
    
}
