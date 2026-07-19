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

import com.sun.enterprise.universal.i18n.LocalStringsImpl;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.Progress;
import com.astra.enterprise.api.admin.ProgressStatus;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/** Same as {@code ProgressSimpleCommand} but this one has supplements.
 * It also does not specify totalStepCount in annotation but using API. 
 * Percentage can be printed after {@code SupplementBefore} will be done.
 * 
 * @see SupplementBefore
 * @see SupplementAfter
 * @author mmares
 */
@Service(name = "progress-supplement")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("progress")
@Progress()
public class ProgressWithSupplementCommand implements AdminCommand {
    
    private static final LocalStringsImpl strings =
            new LocalStringsImpl(ProgressWithSupplementCommand.class);
    
    @Override
    public void execute(AdminCommandContext context) {
        ProgressStatus ps = context.getProgressStatus();
        ps.setTotalStepCount(4);
        ps.progress("Parsing");
        doSomeLogic();
        ps.progress(1, "Working on main part");
        for (int i = 0; i < 3; i++) {
            doSomeLogic();
            ps.progress(1);
        }
        ps.complete("Finished");
    }
    
    private void doSomeLogic() {
        try {
            Thread.sleep(300L);
        } catch (Exception ex) {
        }
    }
    
}
