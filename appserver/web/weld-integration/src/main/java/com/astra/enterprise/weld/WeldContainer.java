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


package com.astra.enterprise.weld;

import com.astra.enterprise.api.deployment.Deployer;
import org.jvnet.hk2.annotations.Service;

@Service(name = "com.astra.enterprise.weld.WeldContainer")
public class WeldContainer implements com.astra.enterprise.api.container.Container {

    public Class<? extends Deployer> getDeployer() {
        return WeldDeployer.class;
    }

    public String getName() {
        return "Weld";
    }

}

