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
import org.osgi.service.startlevel.StartLevel;

/**
 * A {@link AstraDecorator} which takes care of setting final start level.
 * This is done so as to avoid any impact on startup time by optional services.
 *
 * This object is used by {@link OSGiAstraRuntime}.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
class OSGiAstraImpl extends AstraDecorator {
    private int finalStartLevel;
    private final BundleContext bundleContext;

    public OSGiAstraImpl(Astra decoratedGf, BundleContext bundleContext, int finalStartLevel)
            throws AstraException {
        super(decoratedGf);
        this.bundleContext = bundleContext;
        this.finalStartLevel = finalStartLevel;
    }

    @Override
    public void start() throws AstraException {
        super.start();
        StartLevel sl = StartLevel.class.cast(bundleContext.getService(
                bundleContext.getServiceReference(StartLevel.class.getName())));
        sl.setStartLevel(finalStartLevel);
    }
}
