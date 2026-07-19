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


package com.sun.enterprise.naming.impl;

import org.jvnet.hk2.annotations.Service;
import javax.inject.Inject;

import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.api.PostConstruct;
import com.astra.enterprise.api.naming.ClientNamingConfigurator;



/**
 * This is the manager that handles all naming operations including
 * publishObject as well as binding environment props, resource and ejb
 * references in the namespace.
 */

@Service
public final class  ClientNamingConfiguratorImpl
        implements ClientNamingConfigurator, PostConstruct {

    @Inject
    private ServiceLocator defaultServices;


    public void postConstruct() {

        SerialInitContextFactory.setDefaultServices(defaultServices);

    }

    public void setDefaultHost(String host) {
         SerialInitContextFactory.setDefaultHost(host);
    }

    public void setDefaultPort(String port) {
         SerialInitContextFactory.setDefaultPort(port);
    }


}
