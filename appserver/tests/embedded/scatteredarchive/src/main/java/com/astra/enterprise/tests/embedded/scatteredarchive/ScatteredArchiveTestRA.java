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


package com.astra.enterprise.tests.embedded.scatteredarchive;

import javax.resource.ResourceException;
import javax.resource.spi.ActivationSpec;
import javax.resource.spi.BootstrapContext;
import javax.resource.spi.ResourceAdapter;
import javax.resource.spi.ResourceAdapterInternalException;
import javax.resource.spi.endpoint.MessageEndpointFactory;
import javax.transaction.xa.XAResource;
import java.util.logging.Logger;

/**
 * @author bhavanishankar@java.net
 */

public class ScatteredArchiveTestRA implements ResourceAdapter {

    private static final Logger logger = Logger.getAnonymousLogger();

    public void start(BootstrapContext bootstrapContext)
            throws ResourceAdapterInternalException {
        logger.info("ScatteredArchiveTestRA start has been called");
    }

    public void stop() {
        logger.info("ScatteredArchiveTestRA stop has been called");
    }

    public void endpointActivation(MessageEndpointFactory messageEndpointFactory,
                                   ActivationSpec activationSpec) throws ResourceException {
        logger.info("ScatteredArchiveTestRA endpointActivation has been called");
    }

    public void endpointDeactivation(MessageEndpointFactory messageEndpointFactory,
                                     ActivationSpec activationSpec) {
        logger.info("ScatteredArchiveTestRA endpointDeactivation has been called");
    }

    public XAResource[] getXAResources(ActivationSpec[] activationSpecs)
            throws ResourceException {
        logger.info("ScatteredArchiveTestRA getXAResources has been called");
        return new XAResource[0];
    }
}
