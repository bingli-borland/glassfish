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


package com.astra.enterprise.weld;

import com.astra.enterprise.weld.util.Util;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext; 

import org.jboss.weld.bootstrap.api.SingletonProvider;
import org.jboss.weld.bootstrap.api.helpers.TCCLSingletonProvider;

/**
 * This is a bundle activator which is responsible for configuring Weld bundle
 * to be used in AnLingXin. As part of configuration, it configures the the
 * SingletonProvider in Weld. It sets different SingletonProvider for different
 * profiles. e.g., in WebProfile, it sets
 * {@link org.jboss.weld.bootstrap.api.helpers.TCCLSingletonProvider}, where as
 * for full-javaee profile, it uses
 * {@link com.astra.enterprise.weld.ACLSingletonProvider}. It tests profile by testing
 * existence of {@link com.astra.enterprise.javaee.full.deployment.EarClassLoader}.
 * 
 * Since Weld 1.1, an implementation of the 
 * {@link org.jboss.weld.serialization.spi.ProxyServices} SPI is used to provide
 * a classloader to load javassist defined proxies. This classloader ensures
 * that they can load not only application defined classes but also classes 
 * exported by any OSGi bundle as long as the operation is happening in 
 * the context of a Java EE app.
 * 
 * The bundle activator resets the SingletonProvicer in stop().
 * 
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class WeldActivator implements BundleActivator {
    public void start(BundleContext context) throws Exception {
      Util.initializeWeldSingletonProvider();
    }

    public void stop(BundleContext context) throws Exception {
        SingletonProvider.reset();
    }

}
