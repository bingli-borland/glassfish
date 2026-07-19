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


package com.astra.enterprise.tests.kernel.deployment.container;

import com.astra.enterprise.api.container.Container;
import com.astra.enterprise.api.deployment.Deployer;
import com.astra.enterprise.internal.deployment.GenericDeployer;
import org.jvnet.hk2.annotations.Service;

/**
 * Fake container for testing purposes
 *
 * @author Jerome Dochez
 */
@Service(name="FakeContainer")
public class FakeContainer implements Container {

    public Class<? extends Deployer> getDeployer() {
        return GenericDeployer.class;
    }

    public String getName() {
        return "Fake";
    }
}
