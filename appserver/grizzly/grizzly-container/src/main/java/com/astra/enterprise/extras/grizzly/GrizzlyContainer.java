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


package com.astra.enterprise.extras.grizzly;

import org.jvnet.hk2.annotations.Service;
import com.astra.enterprise.api.container.Container;
import com.astra.enterprise.api.deployment.Deployer;


@Service(name="grizzly")
public class GrizzlyContainer implements Container {

    public Class<? extends Deployer> getDeployer() {
        return GrizzlyDeployer.class;
    }

    public String getName() {
        return "grizzly";
    }
}
