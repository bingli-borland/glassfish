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

import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.api.ActionReport;
import com.astra.enterprise.api.admin.AdminCommand;
import com.astra.enterprise.api.admin.AdminCommandContext;
import org.glassfish.hk2.api.PerLookup;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.deployment.ApplicationLifecycleInterceptor;
import com.astra.enterprise.internal.deployment.ExtendedDeploymentContext;
import javax.inject.Inject;
import com.astra.enterprise.api.admin.AccessRequired.AccessCheck;
import com.astra.enterprise.api.admin.AdminCommandSecurity;

import org.jvnet.hk2.annotations.Service;

/**
 *
 * @author Tim Quinn
 */
@Service
@PerLookup
public class PostStateCommand implements AdminCommand, 
        AdminCommandSecurity.Preauthorization, AdminCommandSecurity.AccessCheckProvider {
    
    @Inject
    protected ServiceLocator habitat;

    private DeployCommandSupplementalInfo suppInfo;
    private Collection<? extends AccessCheck> accessChecks;
    
    @Override
    public boolean preAuthorization(AdminCommandContext context) {
        suppInfo = context.getActionReport().getResultType(DeployCommandSupplementalInfo.class);
        accessChecks = suppInfo.getAccessChecks();
        return true;
    }

    @Override
    public Collection<? extends AccessCheck> getAccessChecks() {
        return accessChecks;
    }
    
    @Override
    public void execute(AdminCommandContext context) {
        ActionReport report = context.getActionReport();
        final Logger logger = context.getLogger();
      try {
        logger.log(Level.INFO, "PostState starting: " + this.getClass().getName());
                
        final ExtendedDeploymentContext dc;
        if (suppInfo == null) {
            throw new IllegalStateException("Internal Error: suppInfo was not set. Insure that it is set properly.");
        } else {
            dc = suppInfo.deploymentContext();
        }

        if (dc == null) {
            return;
        }

        final InterceptorNotifier notifier = new InterceptorNotifier(habitat, dc);

        try {
            notifier.ensureAfterReported(ExtendedDeploymentContext.Phase.REPLICATION);
            logger.log(Level.INFO, "PostStateCommand: " + this.getClass().getName() + " finished successfully");
        } catch (Exception e) {
            report.failure(logger, e.getMessage());
            logger.log(Level.SEVERE, "Error during inner PostState: " + this.getClass().getName(), e);
        }
      } catch (Exception e) {
          logger.log(Level.SEVERE, "Error duirng outer PostState: " + this.getClass().getName(), e);
      }
    }
}
