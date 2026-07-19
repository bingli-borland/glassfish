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
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.Progress;
import com.astra.enterprise.api.admin.ProgressStatus;
import com.astra.enterprise.api.admin.Supplemental;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

@Service
@Supplemental(value = "progress-supplement", on= Supplemental.Timing.Before )
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@Progress(name="before", totalStepCount=4)
public class SupplementBefore implements AdminCommand {
    
    @Override
    public void execute(AdminCommandContext context) {
        ProgressStatus ps = context.getProgressStatus();
        ps.progress("2 seconds supplemental command");
        for (int i = 0; i < 4; i++) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException ex) {
            }
            ps.progress(1);
        }
        context.getActionReport().setActionExitCode(ActionReport.ExitCode.SUCCESS);
        ps.complete();
    }
    
}
