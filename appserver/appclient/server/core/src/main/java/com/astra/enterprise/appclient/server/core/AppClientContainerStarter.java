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


package com.astra.enterprise.appclient.server.core;

import com.astra.enterprise.api.container.Container;
import org.jvnet.hk2.annotations.Service;

import com.astra.enterprise.api.deployment.Deployer;

@Service(name="appclient")
public class AppClientContainerStarter implements Container {

    public String getName() {
        return "appclient";
    }

    public Class<? extends Deployer> getDeployer() {
        return AppClientDeployer.class;
    }
}
