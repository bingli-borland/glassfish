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

import com.sun.enterprise.util.StringUtils;
import com.sun.logging.LogDomains;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.logging.Logger;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.I18n;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.ManagedJob;
import com.astra.enterprise.api.admin.Payload.Outbound;
import com.astra.enterprise.api.admin.Progress;
import com.astra.enterprise.api.admin.ProgressStatus;
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/** Doing progress and send some payload.
 *
 * @author mmares
 */
@Service(name = "progress-payload")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@I18n("progress")
@Progress(totalStepCount=5)
@ManagedJob
public class ProgressPayloadCommand implements AdminCommand {
    
    private final static Logger logger =
            LogDomains.getLogger(ProgressPayloadCommand.class, LogDomains.ADMIN_LOGGER);
    
    @Param(name = "down", multiple = false, primary = true, optional = true)
    String down;
    
    @Override
    public void execute(AdminCommandContext context) {
        ActionReport report = context.getActionReport();
        ProgressStatus ps = context.getProgressStatus();
        for (int i = 0; i < 4; i++) {
            doSomeLogic();
            ps.progress(1);
        }
        //Prepare payload
        Outbound out = context.getOutboundPayload();
        StringBuilder msg = new StringBuilder();
        if (down == null || down.isEmpty()) {
            msg.append("No file requested.");
        } else {
            msg.append("You are requesting for ").append(down).append('.').append(StringUtils.EOL);
            File f = new File(down);
            if (!f.exists()) {
                msg.append("But it does not exist!");
            } else {
                try {
                    String canonicalPath = f.getCanonicalPath();
                    canonicalPath = canonicalPath.replace('\\', '/');
                    if (canonicalPath.charAt(1) == ':') {
                        canonicalPath = canonicalPath.substring(2);
                    }
                    if (f.isDirectory()) {
                        msg.append("It is directory - recursive download");
                        out.attachFile("application/octet-stream", URI.create(canonicalPath), f.getName(), f, true);
                    } else {
                        out.attachFile("application/octet-stream", URI.create(canonicalPath), f.getName(), f);
                    }
                } catch (IOException ex) {
                    report.failure(logger, "Can not append " + f.getAbsolutePath());
                }
            }
        }
        if (report.getActionExitCode() == ActionReport.ExitCode.SUCCESS) {
            report.setMessage(msg.toString());
        }
        //Return
        ps.progress(1);
        ps.complete("Finished");
    }
    
    private void doSomeLogic() {
        try {
            Thread.sleep(250L);
        } catch (Exception ex) {
        }
    }
    
}
