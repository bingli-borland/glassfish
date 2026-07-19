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


package com.sun.enterprise.v3.admin;

import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.internal.api.Visibility;
import com.astra.enterprise.internal.api.Private;
import org.jvnet.hk2.annotations.Service;

/**
 * simple private command
 */
@Service(name="simple-private-command")
@Visibility(Private.class)
public class SimplePrivateCommand implements AdminCommand {

    public void execute(AdminCommandContext context) {
        context.getActionReport().setActionExitCode(ActionReport.ExitCode.SUCCESS);
    }
}
