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


package com.sun.enterprise.glassfish.bootstrap.osgi;

import com.sun.enterprise.glassfish.bootstrap.AstraDecorator;
import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraException;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

import java.util.logging.Level;
import java.util.logging.Logger;

import com.sun.enterprise.glassfish.bootstrap.LogFacade;

/**
 * A specialized implementation of Astra which takes care of calling
 * registering & unregistering Astra service from service registry when Astra is started and stopped.
 *
 * This object is created by {@link EmbeddedOSGiAstraRuntime}
 *
 * @author sanjeeb.sahoo@oracle.com
 */
public class EmbeddedOSGiAstraImpl extends AstraDecorator {
    private final Logger logger = LogFacade.BOOTSTRAP_LOGGER;
    private ServiceRegistration reg;
    private final BundleContext bundleContext;

    public EmbeddedOSGiAstraImpl(Astra decoratedGf, BundleContext bundleContext) {
        super(decoratedGf);
        this.bundleContext = bundleContext;
    }

    @Override
    public void start() throws AstraException {
        super.start();
        registerService();
    }

    @Override
    public void stop() throws AstraException {
        unregisterService();
        super.stop();
    }

    private void registerService() {
        reg = getBundleContext().registerService(Astra.class.getName(), this, null);
        logger.log(Level.INFO, LogFacade.SERVICE_REGISTERED, new Object[]{this, reg});
    }

    private void unregisterService() {
        if (getBundleContext() != null) { // bundle is still active
            try {
                reg.unregister();
                logger.log(Level.INFO, LogFacade.SERVICE_UNREGISTERED, this);
            } catch (IllegalStateException e) {
                LogFacade.log(logger, Level.WARNING, LogFacade.SERVICE_UNREGISTRATION_EXCEPTION, e, e);
            }
        }
    }

    private BundleContext getBundleContext() {
        return bundleContext;
    }
}
