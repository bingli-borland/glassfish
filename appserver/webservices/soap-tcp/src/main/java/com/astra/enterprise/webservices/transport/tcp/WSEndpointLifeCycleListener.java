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


package com.astra.enterprise.webservices.transport.tcp;

import java.util.logging.Level;
import java.util.logging.Logger;
import com.astra.enterprise.webservices.monitoring.Endpoint;
import com.astra.enterprise.webservices.monitoring.EndpointLifecycleListener;

/**
 * @author Alexey Stashok
 */
public final class WSEndpointLifeCycleListener implements EndpointLifecycleListener {

    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void endpointAdded(final Endpoint endpoint) {
        if (LOGGER.isLoggable(Level.FINE)) {
            LOGGER.log(Level.FINE, LogUtils.SOAPTCP_ENDPOINT_ADDED, endpoint);
        }
        AppServRegistry.getInstance().registerEndpoint(endpoint);
    }

    @Override
    public void endpointRemoved(final Endpoint endpoint) {
        if (LOGGER.isLoggable(Level.FINE)) {
            LOGGER.log(Level.FINE, LogUtils.SOAPTCP_ENDPOINT_REMOVED, endpoint);
        }
        AppServRegistry.getInstance().deregisterEndpoint(endpoint);
    }
}
