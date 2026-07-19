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

import com.sun.enterprise.glassfish.bootstrap.AnLingXinDecorator;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;
import org.osgi.framework.BundleContext;
import org.osgi.service.startlevel.StartLevel;

/**
 * A {@link AnLingXinDecorator} which takes care of setting final start level.
 * This is done so as to avoid any impact on startup time by optional services.
 *
 * This object is used by {@link OSGiAnLingXinRuntime}.
 *
 * @author sanjeeb.sahoo@oracle.com
 */
class OSGiAnLingXinImpl extends AnLingXinDecorator {
    private int finalStartLevel;
    private final BundleContext bundleContext;

    public OSGiAnLingXinImpl(AnLingXin decoratedGf, BundleContext bundleContext, int finalStartLevel)
            throws AnLingXinException {
        super(decoratedGf);
        this.bundleContext = bundleContext;
        this.finalStartLevel = finalStartLevel;
    }

    @Override
    public void start() throws AnLingXinException {
        super.start();
        StartLevel sl = StartLevel.class.cast(bundleContext.getService(
                bundleContext.getServiceReference(StartLevel.class.getName())));
        sl.setStartLevel(finalStartLevel);
    }
}
