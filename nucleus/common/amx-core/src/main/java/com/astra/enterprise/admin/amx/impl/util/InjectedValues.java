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


package com.astra.enterprise.admin.amx.impl.util;

import org.jvnet.hk2.annotations.Service;
import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.internal.api.Globals;

import com.astra.enterprise.api.Async;

import javax.inject.Inject;
import javax.management.MBeanServer;
import com.astra.enterprise.server.ServerEnvironmentImpl;

import com.astra.enterprise.internal.config.UnprocessedConfigListener;
import com.sun.enterprise.module.ModulesRegistry;

import com.sun.enterprise.config.serverbeans.Domain;

/**
Utility class that gets various useful values injected into it for use
by other AMX facilities which don't have injection available to themselves.  This is needed
because many AMX MBeans and support code don't have any access to injection.
 */
@Service
@Async
public class InjectedValues {

    @Inject
    ServiceLocator mHabitat;
    @Inject
    private MBeanServer mMBeanServer;
    @Inject
    private ServerEnvironmentImpl mServerEnvironment;
    @Inject
    UnprocessedConfigListener mUnprocessedConfigListener;
    @Inject
    ModulesRegistry mModulesRegistry;
    @Inject
    Domain mDomain;

    public MBeanServer getMBeanServer() {
        return mMBeanServer;
    }

    public ServiceLocator getHabitat() {
        return mHabitat;
    }

    public ServerEnvironmentImpl getServerEnvironment() {
        return mServerEnvironment;
    }

    public UnprocessedConfigListener getUnprocessedConfigListener() {
        return mUnprocessedConfigListener;
    }

    public ModulesRegistry getModulesRegistry() {
        return mModulesRegistry;
    }

    public static ServiceLocator getDefaultServices() {
        return Globals.getDefaultHabitat();
    }

    public static InjectedValues getInstance() {
        return getDefaultServices().getService(InjectedValues.class);
    }

    public InjectedValues() {
    }
}













