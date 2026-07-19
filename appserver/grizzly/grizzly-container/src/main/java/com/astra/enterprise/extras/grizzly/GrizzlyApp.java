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


package com.astra.enterprise.extras.grizzly;

import com.astra.enterprise.api.deployment.ApplicationContainer;
import com.astra.enterprise.api.deployment.ApplicationContext;
import com.astra.enterprise.api.container.RequestDispatcher;
import com.astra.enterprise.api.container.EndpointRegistrationException;

import com.sun.logging.LogDomains;
import org.glassfish.grizzly.http.server.HttpHandler;

import java.util.Collection;
import java.util.logging.Level;

/**
 * Deployed grizzly application.
 *
 * @author Jerome Dochez
 */
public class GrizzlyApp implements ApplicationContainer {

    final ClassLoader cl;
    final Collection<Adapter> modules;
    final RequestDispatcher dispatcher;

    public static final class Adapter {
        final HttpHandler service;
        final String contextRoot;        
        public Adapter(String contextRoot, HttpHandler adapter) {
            this.service = adapter;
            this.contextRoot = contextRoot;
        }
    }

    public GrizzlyApp(Collection<Adapter> adapters, RequestDispatcher dispatcher, ClassLoader cl) {
        this.modules = adapters;
        this.dispatcher = dispatcher;
        this.cl = cl;
    }

    public Object getDescriptor() {
        return null;
    }

    public boolean start(ApplicationContext startupContext) throws Exception {
        for (Adapter module : modules) {
            dispatcher.registerEndpoint(module.contextRoot, module.service, this);
        }
        return true;
    }

    public boolean stop(ApplicationContext stopContext) {
        boolean success = true;
        for (Adapter module : modules) {
            try {
                dispatcher.unregisterEndpoint(module.contextRoot);
            } catch (EndpointRegistrationException e) {
                LogDomains.getLogger(getClass(), LogDomains.DPL_LOGGER).log(
                        Level.SEVERE, "Exception while unregistering adapter at " + module.contextRoot, e);
                success = false;
            }
        }
        return success;
    }

    public boolean suspend() {
        return false;
    }

    public boolean resume() throws Exception {
        return false;
    }

    public ClassLoader getClassLoader() {
        return cl;
    }
}
