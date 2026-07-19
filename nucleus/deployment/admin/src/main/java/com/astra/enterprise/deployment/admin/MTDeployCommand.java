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

import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.CommandLock;
import com.astra.enterprise.api.admin.RuntimeType;
import com.astra.enterprise.api.admin.ParameterMap;
import com.astra.enterprise.api.admin.CommandRunner;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.Param;
import com.astra.enterprise.deployment.common.DeploymentUtils;
import com.astra.enterprise.deployment.common.DeploymentProperties;

import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;

import java.io.File;
import com.astra.enterprise.api.admin.AccessRequired;

@Service(name="_mt-deploy")
@com.astra.enterprise.api.admin.ExecuteOn(value={RuntimeType.DAS})
@PerLookup
@CommandLock(CommandLock.LockType.NONE)
@AccessRequired(resource=DeploymentCommandUtils.APPLICATION_RESOURCE_NAME, action="create")
public class MTDeployCommand implements AdminCommand {

    @Param(primary=true)
    public File path;

    @Inject
    CommandRunner commandRunner;

    public void execute(AdminCommandContext context) {

        final ActionReport report = context.getActionReport();

        // invoke the deploy command with domain target to submit the
        // application to domain

        CommandRunner.CommandInvocation inv = commandRunner.getCommandInvocation("deploy", report, context.getSubject());

        final ParameterMap parameters = new ParameterMap();

        parameters.set("DEFAULT", path.getAbsolutePath());

        parameters.set(DeploymentProperties.TARGET, DeploymentUtils.DOMAIN_TARGET_NAME);
        inv.parameters(parameters).execute();

        // do any necessary initialization work here
    }
}
