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

import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import com.astra.enterprise.api.admin.ExecuteOn;
import com.astra.enterprise.api.admin.FailurePolicy;
import com.astra.enterprise.api.admin.RuntimeType;
import com.astra.enterprise.api.admin.Supplemental;
import com.astra.enterprise.api.deployment.UndeployCommandParameters;
import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.deployment.ExtendedDeploymentContext;
import javax.inject.Inject;
import com.astra.enterprise.api.admin.AccessRequired;
import org.jvnet.hk2.annotations.Service;

/**
 * Runs after any replications of the undeploy command have been sent to
 * instances.
 * 
 * @author Tim Quinn
 */
@Service(name="_postundeploy")
@Supplemental(value="undeploy", ifFailure=FailurePolicy.Warn, on= Supplemental.Timing.AfterReplication)
@PerLookup
@ExecuteOn(value={RuntimeType.DAS})
@AccessRequired(resource=DeploymentCommandUtils.APPLICATION_RESOURCE_NAME, action="write")

public class PostUndeployCommand extends UndeployCommandParameters implements AdminCommand {
    
    @Inject
    private ServiceLocator habitat;

    @Override
    public void execute(AdminCommandContext context) {
        final Logger logger = context.getLogger();
        logger.log(Level.INFO, "PostUndeployCommand starting");
      try {
        ActionReport report = context.getActionReport();

        final DeployCommandSupplementalInfo suppInfo =
                context.getActionReport().getResultType(DeployCommandSupplementalInfo.class);
        /*
         * If the user undeployed by specifying the target as "domain" then
         * the undeploy command has already explicitly sent the undeploy command
         * to the instances and has notified the after(replication) listeners.
         * In that case, the suppInfo won't have been set in the deployment
         * context.
         */
        if (suppInfo == null) {
            return;
        }
        final ExtendedDeploymentContext dc = suppInfo.deploymentContext();
        
        final InterceptorNotifier notifier = new InterceptorNotifier(habitat, dc);

        try {
            notifier.ensureAfterReported(ExtendedDeploymentContext.Phase.REPLICATION);
            logger.log(Level.INFO, "PostUndeployCommand done successfully");
        } catch (Exception e) {
            report.failure(logger, e.getMessage());
            logger.log(Level.SEVERE, "Error in inner PostUndeployCommand", e);
        }
      }
      catch (Exception e) {
          logger.log(Level.SEVERE, "Error in outer PostUndeployCommand", e);
      }
    }
}
