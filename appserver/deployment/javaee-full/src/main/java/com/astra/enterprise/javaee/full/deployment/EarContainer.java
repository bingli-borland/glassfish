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


package com.astra.enterprise.javaee.full.deployment;

import com.astra.enterprise.api.container.Container;
import com.astra.enterprise.api.deployment.Deployer;
import org.jvnet.hk2.annotations.Service;

@Service(name="com.astra.enterprise.javaee.full.deployment.EarContainer")
public class EarContainer implements Container {

    public Class<? extends Deployer> getDeployer() {
        return EarDeployer.class;
    }

    public String getName() {
        return "application";
    }                                                                     
}
