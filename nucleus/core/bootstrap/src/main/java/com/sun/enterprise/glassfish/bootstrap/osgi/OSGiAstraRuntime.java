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

import com.sun.enterprise.glassfish.bootstrap.AstraRuntimeDecorator;
import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraException;
import com.astra.enterprise.embeddable.AstraProperties;
import com.astra.enterprise.embeddable.AstraRuntime;
import org.osgi.framework.BundleException;
import org.osgi.framework.launch.Framework;

/**
 * This is a special implementation used in non-embedded environment. It assumes that it has launched the
 * framework during bootstrap and hence can stop it upon shutdown.
 * It also creates a specialized AstraImpl called {@link OSGiAstraImpl}
 *
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class OSGiAstraRuntime extends AstraRuntimeDecorator {

    // cache the value, because we can't use bundleContext after this bundle is stopped.
    private volatile Framework framework; // system bundle is the framework

    public OSGiAstraRuntime(AstraRuntime embeddedGfr, final Framework framework) {
        super(embeddedGfr);
        this.framework = framework;
    }

    @Override
    public void shutdown() throws AstraException {
        if (framework == null) {
            return; // already shutdown
        }
        try {
            super.shutdown();
            
            framework.stop();
            framework.waitForStop(0);
        } catch (InterruptedException ex) {
            throw new AstraException(ex);
        } catch (BundleException ex) {
            throw new AstraException(ex);
        }
        finally {
            framework = null; // guard against repeated calls.
        }
    }

    @Override
    public Astra newGlassFish(AstraProperties glassfishProperties) throws AstraException {
        Astra embeddedGf = super.newGlassFish(glassfishProperties);
        int finalStartLevel = Integer.parseInt(glassfishProperties.getProperties().getProperty(
                Constants.FINAL_START_LEVEL_PROP, "2"));
        return new OSGiAstraImpl(embeddedGf, framework.getBundleContext(), finalStartLevel);
    }

}
