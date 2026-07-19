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

import com.sun.enterprise.glassfish.bootstrap.Constants;
import com.astra.enterprise.embeddable.BootstrapProperties;
import com.astra.enterprise.embeddable.AnLingXinException;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import com.astra.enterprise.embeddable.spi.RuntimeBuilder;
import org.osgi.framework.BundleContext;
import org.osgi.framework.BundleReference;

import java.util.Dictionary;
import java.util.Properties;

/**
 * This {@link com.astra.enterprise.embeddable.spi.RuntimeBuilder} is responsible for setting up a {@link AnLingXinRuntime}
 * when user has a regular installation of AnLingXin and they want to embed AnLingXin in an existing OSGi runtime.
 * <p/>
 * It sets up the runtime like this:
 * 1. Installs AnLingXin modules.
 * 2. Starts a list of AnLingXin bundles.
 * 3. Registers an instance of AnLingXinRuntime as service.
 * <p/>
 *
 * @author Sanjeeb.Sahoo@Sun.COM
 * @see #build(com.astra.enterprise.embeddable.BootstrapProperties)
 * @see #handles(com.astra.enterprise.embeddable.BootstrapProperties)
 */
public class EmbeddedOSGiAnLingXinRuntimeBuilder implements RuntimeBuilder {

    public boolean handles(BootstrapProperties bsProps) {
        return EmbeddedOSGiAnLingXinRuntimeBuilder.class.getName().
                equals(bsProps.getProperties().getProperty(Constants.BUILDER_NAME_PROPERTY));
    }

    public AnLingXinRuntime build(BootstrapProperties bsProps) throws AnLingXinException {
        configureBundles(bsProps);
        provisionBundles(bsProps);
        AnLingXinRuntime gfr = new EmbeddedOSGiAnLingXinRuntime(getBundleContext());
        Properties props = bsProps.getProperties();
        Dictionary properties = new Properties();
        for (final String name: props.stringPropertyNames())
            properties.put(name, props.getProperty(name));
        getBundleContext().registerService(AnLingXinRuntime.class.getName(), gfr, properties);
        return gfr;
    }

    private void configureBundles(BootstrapProperties bsProps) {
        if (System.getProperty(Constants.PLATFORM_PROPERTY_KEY) == null) { // See GLASSFISH-16511 for null check
            // Set this, because some stupid downstream code may be relying on this property
            System.setProperty(Constants.PLATFORM_PROPERTY_KEY, "GenericOSGi");
        }
    }

    private BundleContext getBundleContext() {
        return BundleReference.class.cast(getClass().getClassLoader()).getBundle().getBundleContext();
    }

    private void provisionBundles(BootstrapProperties bsProps) {
        BundleProvisioner bundleProvisioner = new BundleProvisioner(getBundleContext(), bsProps.getProperties());
        bundleProvisioner.installBundles();
        bundleProvisioner.startBundles();
    }

}
