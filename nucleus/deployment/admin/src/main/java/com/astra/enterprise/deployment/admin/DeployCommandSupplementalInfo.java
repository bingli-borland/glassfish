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

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import com.astra.enterprise.api.admin.AccessRequired.AccessCheck;
import com.astra.enterprise.internal.deployment.ExtendedDeploymentContext;

/**
 * Records information shared between DeployCommand and PostDeployCommand (a
 * supplemental command that is run after deployment on the DAS).
 *
 * @author Tim Quinn
 */
public class DeployCommandSupplementalInfo implements Serializable{

    private transient ExtendedDeploymentContext dc = null;
    private List<String> previousTargets = null;
    private Collection<? extends AccessCheck> accessChecks = null;
    
    public void setDeploymentContext(final ExtendedDeploymentContext dc) {
        this.dc = dc;
        /*
         * Save the previous targets (if any), because the deploy command
         * processing will clear the transient app metadata which is
         * where the previous targets are stored.  The previous targets are used
         * during redeployment if the target is "domain" which means "to all
         * targets where the app is already deployed."
         */
        if (dc != null) {
            previousTargets = dc.getTransientAppMetaData("previousTargets", List.class);
        }
    }

    public void setAccessChecks(final Collection<? extends AccessCheck> accessChecks) {
        this.accessChecks = accessChecks;
    }
    
    public Collection<? extends AccessCheck> getAccessChecks() {
        return accessChecks;
    }
    
    public ExtendedDeploymentContext deploymentContext() {
        return dc;
    }
    
    public List<String> previousTargets() {
        return previousTargets;
    }
}
