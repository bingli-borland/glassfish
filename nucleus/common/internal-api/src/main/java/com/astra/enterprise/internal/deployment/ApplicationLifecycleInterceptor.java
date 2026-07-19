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


package com.astra.enterprise.internal.deployment;

import org.jvnet.hk2.annotations.Contract;

/**
 *  This class provides a call back mechanism at different points
 *  of the application lifecycle.
 *
 */
@Contract
public interface ApplicationLifecycleInterceptor {

    /**
     * Provide call back before a certain phase of the application lifecycle
     *
     * @param phase the application lifecycle phase which the call back will 
     *              happen before
     * @param context the deployment context
     *
     */
    public void before(ExtendedDeploymentContext.Phase phase, 
            ExtendedDeploymentContext context);

    /**
     * Provide call back after a certain phase of the application lifecycle
     *
     * @param phase the application lifecycle phase which the call back will 
     *              happen after
     * @param context the deployment context
     *
     */
    public void after(ExtendedDeploymentContext.Phase phase, 
            ExtendedDeploymentContext context);
}
