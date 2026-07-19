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


package com.astra.enterprise.concurrent.runtime.deployer;

import com.astra.enterprise.api.naming.DefaultResourceProxy;
import com.astra.enterprise.api.naming.NamedNamingObjectProxy;
import com.astra.enterprise.api.naming.NamespacePrefixes;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;
import javax.naming.NamingException;

/**
 * Naming Object Proxy to handle the Default ManagedScheduledExecutorService.
 * Maps to a pre-configured managed scheduled executor service, when binding for
 * a managed scheduled executor service reference is absent in the @Resource annotation.
 */
@Service
@NamespacePrefixes({DefaultManagedScheduledExecutorService.DEFAULT_MANAGED_SCHEDULED_EXECUTOR_SERVICE})
public class DefaultManagedScheduledExecutorService implements NamedNamingObjectProxy, DefaultResourceProxy {

    static final String DEFAULT_MANAGED_SCHEDULED_EXECUTOR_SERVICE = "java:comp/DefaultManagedScheduledExecutorService";
    static final String DEFAULT_MANAGED_SCHEDULED_EXECUTOR_SERVICE_PHYS = "concurrent/__defaultManagedScheduledExecutorService";

    // Ensure that config for this object has been created
    @Inject com.astra.enterprise.concurrent.config.ManagedScheduledExecutorService.ManagedScheduledExecutorServiceConfigActivator config;

    @Override
    public Object handle(String name) throws NamingException {
        javax.naming.Context ctx = new javax.naming.InitialContext();
        return ctx.lookup(DEFAULT_MANAGED_SCHEDULED_EXECUTOR_SERVICE_PHYS);
    }

    @Override
    public String getPhysicalName() {
        return DEFAULT_MANAGED_SCHEDULED_EXECUTOR_SERVICE_PHYS;
    }

    @Override
    public String getLogicalName() {
        return DEFAULT_MANAGED_SCHEDULED_EXECUTOR_SERVICE;
    }
}
