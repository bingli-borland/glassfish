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
import com.astra.enterprise.api.admin.ParameterMap;

@Contract
public interface DeploymentTargetResolver { 
    public String getTarget(ParameterMap parameters);
}
