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

import com.sun.enterprise.glassfish.bootstrap.GlassFishRuntimeDecorator;
import com.astra.enterprise.embeddable.GlassFish;
import com.astra.enterprise.embeddable.GlassFishException;
import com.astra.enterprise.embeddable.GlassFishProperties;
import com.astra.enterprise.embeddable.GlassFishRuntime;
import org.osgi.framework.BundleException;
import org.osgi.framework.launch.Framework;

/**
 * This is a special implementation used in non-embedded environment. It assumes that it has launched the
 * framework during bootstrap and hence can stop it upon shutdown.
 * It also creates a specialized GlassFishImpl called {@link OSGiGlassFishImpl}
 *
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class OSGiGlassFishRuntime extends GlassFishRuntimeDecorator {

    // cache the value, because we can't use bundleContext after this bundle is stopped.
    private volatile Framework framework; // system bundle is the framework

    public OSGiGlassFishRuntime(GlassFishRuntime embeddedGfr, final Framework framework) {
        super(embeddedGfr);
        this.framework = framework;
    }

    @Override
    public void shutdown() throws GlassFishException {
        if (framework == null) {
            return; // already shutdown
        }
        try {
            super.shutdown();
            
            framework.stop();
            framework.waitForStop(0);
        } catch (InterruptedException ex) {
            throw new GlassFishException(ex);
        } catch (BundleException ex) {
            throw new GlassFishException(ex);
        }
        finally {
            framework = null; // guard against repeated calls.
        }
    }

    @Override
    public GlassFish newGlassFish(GlassFishProperties glassfishProperties) throws GlassFishException {
        GlassFish embeddedGf = super.newGlassFish(glassfishProperties);
        int finalStartLevel = Integer.parseInt(glassfishProperties.getProperties().getProperty(
                Constants.FINAL_START_LEVEL_PROP, "2"));
        return new OSGiGlassFishImpl(embeddedGf, framework.getBundleContext(), finalStartLevel);
    }

}
