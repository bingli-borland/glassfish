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
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.ManagedJob;
import com.astra.enterprise.api.admin.Progress;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/** 
 * @author mmares
 */
@Service(name = "progress-full-annotated")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("progress")
@ManagedJob
@Progress(name="annotated", totalStepCount=10)
public class ProgressFullAnnotCommand implements AdminCommand {
    
    @Override
    public void execute(AdminCommandContext context) {
        ProgressSimpleCommand cmd = new ProgressSimpleCommand();
        cmd.noTotalSteps = true;
        cmd.execute(context);
    }
    
}
