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


package com.astra.enterprise.extras.osgicontainer;

import com.astra.enterprise.api.container.Container;
import com.astra.enterprise.api.deployment.Deployer;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Singleton;

/**
 * OSGi container, will just be used to manage OSGi bundles through deployment
 * backend
 *
 * @author Jerome Dochez
 */
@Service(name = OSGiSniffer.CONTAINER_NAME)
@Singleton
public class OSGiContainer implements Container {

    public Class<? extends Deployer> getDeployer() {
        return OSGiDeployer.class;
    }

    public String getName() {
        return OSGiSniffer.CONTAINER_NAME; // used for reporting purpose,so any string is fine actually
    }

}
