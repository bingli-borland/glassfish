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


package com.astra.enterprise.ejb.spi;

import com.astra.enterprise.api.deployment.DeploymentContext;
import com.astra.enterprise.deployment.common.DeploymentException;
import org.jvnet.hk2.annotations.Contract;

@Contract
public interface CMPDeployer {

    void deploy(DeploymentContext ctx) throws DeploymentException;

    void clean(DeploymentContext ctx);

    void unload(ClassLoader cl);

    String MODULE_CLASSPATH = "com.astra.enterprise.ejb.spi.module.classpath";
}
