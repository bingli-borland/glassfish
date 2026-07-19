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


package com.astra.enterprise.admin.rest.cli;

import com.sun.enterprise.config.serverbeans.Domain;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.ActionReport.ExitCode;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;
import com.astra.enterprise.api.admin.*;

import javax.inject.Inject;

/**
 * returns the list of targets
 *
 * @author ludovic Champenois
 */
@Service(name = "__list-predefined-authrealm-classnames")
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@RestEndpoints({
    @RestEndpoint(configBean=Domain.class,
        path="list-predefined-authrealm-classnames", 
        description="List Auth Realm Class Names")
})
public class PredefinedAuthRealmClassNamesCommand implements AdminCommand {

    @Inject
    Domain domain;
    
    @Override
    public void execute(AdminCommandContext context) {
        SecurityUtil su = new SecurityUtil(domain);
        String[] list = su.getPredefinedAuthRealmClassNames();
        ActionReport report = context.getActionReport();
        report.setActionExitCode(ExitCode.SUCCESS);
        ActionReport.MessagePart part = report.getTopMessagePart();

        for (String s : list) {

            ActionReport.MessagePart childPart = part.addChild();
            childPart.setMessage(s);
        }
    }
}
