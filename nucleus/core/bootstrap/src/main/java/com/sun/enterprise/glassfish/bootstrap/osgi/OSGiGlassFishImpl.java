/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.glassfish.bootstrap.osgi;

import com.sun.enterprise.glassfish.bootstrap.GlassFishDecorator;
import com.astra.enterprise.embeddable.GlassFish;
import com.astra.enterprise.embeddable.GlassFishException;
import org.osgi.framework.BundleContext;
import org.osgi.service.startlevel.StartLevel;

/**
 * A {@link GlassFishDecorator} which takes care of setting final start level.
 * This is done so as to avoid any impact on startup time by optional services.
 *
 * This object is used by {@link OSGiGlassFishRuntime}.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
class OSGiGlassFishImpl extends GlassFishDecorator {
    private int finalStartLevel;
    private final BundleContext bundleContext;

    public OSGiGlassFishImpl(GlassFish decoratedGf, BundleContext bundleContext, int finalStartLevel)
            throws GlassFishException {
        super(decoratedGf);
        this.bundleContext = bundleContext;
        this.finalStartLevel = finalStartLevel;
    }

    @Override
    public void start() throws GlassFishException {
        super.start();
        StartLevel sl = StartLevel.class.cast(bundleContext.getService(
                bundleContext.getServiceReference(StartLevel.class.getName())));
        sl.setStartLevel(finalStartLevel);
    }
}
