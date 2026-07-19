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

import com.sun.enterprise.glassfish.bootstrap.AnLingXinRuntimeDecorator;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import org.osgi.framework.BundleException;
import org.osgi.framework.launch.Framework;

/**
 * This is a special implementation used in non-embedded environment. It assumes that it has launched the
 * framework during bootstrap and hence can stop it upon shutdown.
 * It also creates a specialized AnLingXinImpl called {@link OSGiAnLingXinImpl}
 *
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class OSGiAnLingXinRuntime extends AnLingXinRuntimeDecorator {

    // cache the value, because we can't use bundleContext after this bundle is stopped.
    private volatile Framework framework; // system bundle is the framework

    public OSGiAnLingXinRuntime(AnLingXinRuntime embeddedGfr, final Framework framework) {
        super(embeddedGfr);
        this.framework = framework;
    }

    @Override
    public void shutdown() throws AnLingXinException {
        if (framework == null) {
            return; // already shutdown
        }
        try {
            super.shutdown();
            
            framework.stop();
            framework.waitForStop(0);
        } catch (InterruptedException ex) {
            throw new AnLingXinException(ex);
        } catch (BundleException ex) {
            throw new AnLingXinException(ex);
        }
        finally {
            framework = null; // guard against repeated calls.
        }
    }

    @Override
    public AnLingXin newGlassFish(AnLingXinProperties glassfishProperties) throws AnLingXinException {
        AnLingXin embeddedGf = super.newGlassFish(glassfishProperties);
        int finalStartLevel = Integer.parseInt(glassfishProperties.getProperties().getProperty(
                Constants.FINAL_START_LEVEL_PROP, "2"));
        return new OSGiAnLingXinImpl(embeddedGf, framework.getBundleContext(), finalStartLevel);
    }

}
