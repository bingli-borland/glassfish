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


package com.astra.enterprise.deployment.admin;

import java.util.List;

import com.sun.enterprise.config.serverbeans.Domain;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.ExecuteOn;
import com.astra.enterprise.api.admin.RestEndpoint;
import com.astra.enterprise.api.admin.RestEndpoints;
import com.astra.enterprise.api.admin.RuntimeType;
import javax.inject.Inject;
import com.astra.enterprise.api.admin.AccessRequired;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

@Service(name="_get-targets")
@ExecuteOn(value={RuntimeType.DAS})
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@RestEndpoints({
    @RestEndpoint(configBean=Domain.class,
        opType=RestEndpoint.OpType.GET, 
        path="_get-targets", 
        description="_get-targets")
})
@AccessRequired(resource={DeploymentCommandUtils.CLUSTERS_RESOURCE_NAME,DeploymentCommandUtils.SERVERS_RESOURCE_NAME}, action="read")
public class GetTargetsCommand implements AdminCommand {

    @Param(optional=true, primary=true)
    String appName = null;

    @Inject 
    Domain domain;

    public void execute(AdminCommandContext context) {
        
        final ActionReport report = context.getActionReport();

        ActionReport.MessagePart part = report.getTopMessagePart();

        
        List<String> targets = null;

        if (appName == null || appName.equals("*")) {
            targets = domain.getAllTargets();
        } else {
            targets = domain.getAllReferencedTargetsForApplication(appName);
        }

        for (String target : targets) {
            ActionReport.MessagePart childPart = part.addChild();
            childPart.setMessage(target);
        }
    }
}
