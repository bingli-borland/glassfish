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

import java.util.Arrays;
import java.util.Collection;
import com.astra.enterprise.api.deployment.DeploymentContext;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.deployment.ApplicationLifecycleInterceptor;
import com.astra.enterprise.internal.deployment.ExtendedDeploymentContext;

/**
 *
 * @author Tim Quinn
 */
public class InterceptorNotifier {

    private boolean[] isBeforeReported = initialIsReported(); 
    private boolean[] isAfterReported = initialIsReported();
    
    private Collection<ApplicationLifecycleInterceptor> interceptors;
    private ExtendedDeploymentContext dc = null;
    
    private static boolean[] initialIsReported() {
        final boolean[] result = new boolean[ExtendedDeploymentContext.Phase.values().length];
        Arrays.fill(result, false);
        return result;
    }

    public InterceptorNotifier(final ServiceLocator habitat, final DeploymentContext basicDC) {
        if (basicDC != null) {
            if (! (basicDC instanceof ExtendedDeploymentContext)) {
                throw new IllegalArgumentException(basicDC.getClass().getName());
            }
            dc = ExtendedDeploymentContext.class.cast(basicDC);
        }
        interceptors = habitat.getAllServices(ApplicationLifecycleInterceptor.class);
    }

    synchronized void ensureBeforeReported(final ExtendedDeploymentContext.Phase phase) {
        if (isBeforeReported[phase.ordinal()]) {
            return;
        }
        for (ApplicationLifecycleInterceptor i : interceptors) {
            i.before(phase, dc);
        }
        isBeforeReported[phase.ordinal()] = true;
    }
    
    synchronized void ensureAfterReported(final ExtendedDeploymentContext.Phase phase) {
        if (isAfterReported[phase.ordinal()]) {
            return;
        }
        
        for (ApplicationLifecycleInterceptor i : interceptors) {
            i.after(phase, dc);
        }
        isAfterReported[phase.ordinal()] = true;
    }

    ExtendedDeploymentContext dc() {
        return dc;
    }    
}
