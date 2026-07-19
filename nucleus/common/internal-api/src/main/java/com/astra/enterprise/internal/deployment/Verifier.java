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

import com.astra.enterprise.api.deployment.DeploymentContext;
import org.jvnet.hk2.annotations.Contract;

/**
 * Verifier contract, implementation may or may not be present at runtime.
 */
@Contract
public interface Verifier {

    /**
     * Called after a successful deployment prepare phase.
     *
     * @param context of that deployment
     *
     */
    void verify(DeploymentContext context);

}
