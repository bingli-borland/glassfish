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


package com.astra.enterprise.web.ha;

import com.sun.enterprise.web.PEWebContainerFeatureFactoryImpl;
import com.sun.enterprise.web.PESSOFactory;
import com.sun.enterprise.web.ServerConfigLookup;
import com.sun.enterprise.web.SSOFactory;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.web.ha.authenticator.HASSOFactory;

import javax.inject.Inject;
import org.jvnet.hk2.annotations.Service;

/**
 * Implementation of WebContainerFeatureFactory which returns web container
 * feature implementations for HA.
 *
 * @author Shing Wai Chan
 */
@Service(name="ha")
public class HAWebContainerFeatureFactoryImpl extends PEWebContainerFeatureFactoryImpl {
    @Inject
    private ServiceLocator services;

    @Inject
    private ServerConfigLookup serverConfigLookup;

    @Override
    public SSOFactory getSSOFactory() {
        if (isSsoFailoverEnabled()) {
            return services.getService(HASSOFactory.class);
        } else {
            return new PESSOFactory();
        }
    }

    /**
     * check sso-failover-enabled in web-container-availability
     * @return return true only if the value of sso-failover-enabled is "true"
     * and availability-enabled in web-container-availability is "true"
     * otherwise, return false.
     */
    private boolean isSsoFailoverEnabled() {
        boolean webContainerAvailabilityEnabled =
            serverConfigLookup.calculateWebAvailabilityEnabledFromConfig();
        boolean isSsoFailoverEnabled =
            serverConfigLookup.isSsoFailoverEnabledFromConfig();
        return isSsoFailoverEnabled && webContainerAvailabilityEnabled;
    }
}
