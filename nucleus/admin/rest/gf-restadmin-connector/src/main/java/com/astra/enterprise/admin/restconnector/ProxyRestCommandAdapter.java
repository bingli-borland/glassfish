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


package com.astra.enterprise.admin.restconnector;

import com.sun.enterprise.config.serverbeans.Config;
import javax.inject.Inject;
import javax.inject.Named;
import com.astra.enterprise.api.admin.ServerEnvironment;
import com.astra.enterprise.api.container.Adapter;
import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.ServiceLocator;

/** Implementation of {@link Adapter} for rest based command executor.
 * It extends from {@link AbstractProxyRestAdapter} that uses a handle-body idiom. The handle
 * implements methods that are metadata/configuration based. The body implements methods that require REST subsystem.
 *
 * @author mmares
 */
@Service
public class ProxyRestCommandAdapter extends AbstractProxyRestAdapter {
    
    @Inject
    ServiceLocator services;

    @Inject
    @Named(ServerEnvironment.DEFAULT_INSTANCE_NAME)
    Config config;


    @Override
    protected ServiceLocator getServices() {
        return services;
    }

    @Override
    protected Config getConfig() {
        return config;
    }

    @Override
    protected String getName() {
        return Constants.REST_COMMAND_ADAPTER;
    }

    @Override
    public String getContextRoot() {
        return Constants.REST_COMMAND_CONTEXT_ROOT;
    }
    
}
