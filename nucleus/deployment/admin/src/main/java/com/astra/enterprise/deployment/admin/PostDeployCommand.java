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

import com.sun.enterprise.admin.util.ClusterOperationUtil;
import com.sun.enterprise.config.serverbeans.Domain;
import java.util.logging.Logger;
import java.util.List;
import java.util.ArrayList;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.ExecuteOn;
import com.astra.enterprise.api.admin.FailurePolicy;
import com.astra.enterprise.api.admin.ParameterMap;
import com.astra.enterprise.api.admin.RestEndpoint;
import com.astra.enterprise.api.admin.RestEndpoints;
import com.astra.enterprise.api.admin.RuntimeType;
import com.astra.enterprise.api.admin.Supplemental;
import com.astra.enterprise.api.deployment.DeployCommandParameters;
import com.astra.enterprise.api.deployment.DeploymentContext;
import com.astra.enterprise.deployment.common.DeploymentUtils;
import com.astra.enterprise.internal.deployment.Deployment;
import com.astra.enterprise.internal.deployment.ExtendedDeploymentContext.Phase;
import javax.inject.Inject;
import com.astra.enterprise.api.admin.AccessRequired;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.ServiceLocator;

/**
 * Causes InstanceDeployCommand executions on the correct remote instances.
 *
 * @author tjquinn
 */
@Service(name="_postdeploy")
@Supplemental(value="deploy", ifFailure=FailurePolicy.Warn)
@PerLookup
@ExecuteOn(value={RuntimeType.DAS})
@RestEndpoints({
    @RestEndpoint(configBean=Domain.class,
        opType=RestEndpoint.OpType.POST, 
        path="_postdeploy", 
        description="_postdeploy")
})
@AccessRequired(resource=DeploymentCommandUtils.APPLICATION_RESOURCE_NAME, action="write")
public class PostDeployCommand extends DeployCommandParameters implements AdminCommand {

    @Inject
    private ServiceLocator habitat;

    @Inject
    private Deployment deployment;

    @Override
    public void execute(AdminCommandContext context) {
        ActionReport report = context.getActionReport();
        final Logger logger = context.getLogger();

        final DeployCommandSupplementalInfo suppInfo =
                context.getActionReport().getResultType(DeployCommandSupplementalInfo.class);
        final DeploymentContext dc = suppInfo.deploymentContext();
        final DeployCommandParameters params = dc.getCommandParameters(DeployCommandParameters.class);
        final InterceptorNotifier notifier = new InterceptorNotifier(habitat, dc);
        

        // if the target is DAS, we do not need to do anything more
        if (DeploymentUtils.isDASTarget(params.target)) {
            return;
        }

        try {
            final ParameterMap paramMap = deployment.prepareInstanceDeployParamMap(dc);

            List<String> targets = new ArrayList<String>();
            if (!DeploymentUtils.isDomainTarget(params.target)) {
                targets.add(params.target);
            } else {
                targets = suppInfo.previousTargets();
            }
            ClusterOperationUtil.replicateCommand(
                "_deploy",
                FailurePolicy.Warn,
                FailurePolicy.Warn,
                FailurePolicy.Ignore,
                targets,
                context,
                paramMap,
                habitat);
            notifier.ensureAfterReported(Phase.REPLICATION);
        } catch (Exception e) {
            report.failure(logger, e.getMessage());
        }
    }
}
