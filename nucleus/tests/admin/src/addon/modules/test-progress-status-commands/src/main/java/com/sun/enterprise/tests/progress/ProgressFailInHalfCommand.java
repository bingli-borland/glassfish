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

import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.I18n;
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
@Service(name = "progress-fail-in-half")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("progress")
@Progress(totalStepCount=10)
@ManagedJob
public class ProgressFailInHalfCommand implements AdminCommand {
    
    @Override
    public void execute(AdminCommandContext context) {
        ProgressStatus ps = context.getProgressStatus();
        ps.progress("Parsing");
        doSomeLogic();
        ps.progress(1, "Working");
        for (int i = 0; i < 4; i++) {
            doSomeLogic();
            ps.progress(1);
        }
        ActionReport ar = context.getActionReport();
        ar.setActionExitCode(ActionReport.ExitCode.FAILURE);
        ar.setMessage("Something failed");
    }
    
    private void doSomeLogic() {
        try {
            Thread.sleep(200L);
        } catch (Exception ex) {
        }
    }
    
}
