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


package org.glassfish.jersey.examples.jersey_cdi.resources;

import java.util.logging.Logger;
import javax.inject.Inject;
import org.glassfish.hk2.api.Injectee;
import org.glassfish.hk2.api.JustInTimeInjectionResolver;
import org.glassfish.hk2.api.ServiceLocator;
import org.jvnet.hk2.annotations.Service;

/**
 * CDI component provider.
 *
 * @author Jakub Podlesak (jakub.podlesak at oracle.com)
 */

@Service
public final class JerseyResolver implements JustInTimeInjectionResolver {

    static final Logger LOGGER = Logger.getLogger(JerseyResolver.class.getName());

    @Inject
    ServiceLocator locator;

    @Override
    public boolean justInTimeResolution(Injectee failedInjectionPoint) {
        LOGGER.severe("failedInjectionPoint = " + failedInjectionPoint);
        return false;
    }
}
