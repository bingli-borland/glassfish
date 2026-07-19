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


package com.astra.enterprise.persistence.jpa;

import com.astra.enterprise.api.deployment.Deployer;
import org.jvnet.hk2.annotations.Service;

@Service(name = "com.astra.enterprise.persistence.jpa.JPAContainer")
public class JPAContainer implements com.astra.enterprise.api.container.Container {

    public Class<? extends Deployer> getDeployer() {
        return JPADeployer.class;
    }

    public String getName() {
        return "JPA";
    }

}
