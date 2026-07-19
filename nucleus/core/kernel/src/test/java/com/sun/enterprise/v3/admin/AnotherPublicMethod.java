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

import org.jvnet.hk2.annotations.Service;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.ActionReport;

/**
 * public command with no visibility annotation
 *
 * @author Jerome Dochez
 */
@Service(name="notannoated-public-command")
public class AnotherPublicMethod implements AdminCommand {
    public void execute(AdminCommandContext context) {
        context.getActionReport().setActionExitCode(ActionReport.ExitCode.SUCCESS);
    }
}
