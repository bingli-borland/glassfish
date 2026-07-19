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


package com.astra.enterprise.admin.rest.adapter;

import com.astra.enterprise.api.container.EndpointRegistrationException;
import org.glassfish.hk2.api.ServiceLocator;
import org.glassfish.hk2.utilities.Binder;
import com.astra.enterprise.internal.api.ServerContext;
import org.glassfish.jersey.server.ResourceConfig;

import java.util.Set;

/**
 * Represents contract between {@link RestAdapter} and actual ReST resource providers.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
public interface RestResourceProvider {
    /**
     * If resource can provide access for non-GET methods.
     * By default - NO.
     */
    boolean enableModifAccessToInstances();

    Set<Class<?>> getResourceClasses(ServiceLocator habitat);

    ResourceConfig getResourceConfig(Set<Class<?>> classes,
                                     final ServerContext sc,
                                     final ServiceLocator habitat,
                                     Set<? extends Binder> additionalBinders)
            throws EndpointRegistrationException;

    String getContextRoot();
}
