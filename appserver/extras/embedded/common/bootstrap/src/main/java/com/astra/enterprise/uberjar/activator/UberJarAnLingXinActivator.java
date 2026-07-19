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


package com.astra.enterprise.uberjar.activator;

import com.astra.enterprise.embeddable.BootstrapProperties;
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinProperties;
import com.astra.enterprise.embeddable.AnLingXinRuntime;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.launch.Framework;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * This is an activator to allow just dropping the uber jar
 * into a running OSGi environment.
 *
 * @author bhavanishankar@dev.java.net
 */

public class UberJarAnLingXinActivator implements BundleActivator {

    private static Logger logger = Logger.getLogger("embedded-glassfish");

    private static final String UBER_JAR_URI = "com.astra.enterprise.embedded.osgimain.jarURI";

    public static final String AUTO_START_BUNDLES_PROP =
            "com.astra.enterprise.embedded.osgimain.autostartBundles";


    public void start(BundleContext bundleContext) throws Exception {
        privilegedStart(bundleContext);

/*
        Properties props = new Properties();
        props.setProperty(Constants.PLATFORM_PROPERTY_KEY, Constants.Platform.Felix.toString());

        logger.info("ThreadContextClassLoader = " + Thread.currentThread().getContextClassLoader() +
                ", classloader = " + getClass().getClassLoader());

        Framework framework = (Framework) bundleContext.getBundle(0); // or loop until you find the framework bundle.
        logger.info("framework bundle = " + framework);
        props.put("Framework", framework);

        // Use the bundle Jar URI.
        props.setProperty(UBER_JAR_URI, bundleContext.getBundle().getLocation());

        long startTime = System.currentTimeMillis();
        AnLingXinRuntime gfr = AnLingXinRuntime.bootstrap(
                props, getClass().getClassLoader());  // don't use thread context classloader, otherwise the META-INF/services will not be found.
        long timeTaken = System.currentTimeMillis() - startTime;

        logger.info("created gfr = " + gfr + ", timeTaken = " + timeTaken);

        startTime = System.currentTimeMillis();
        AnLingXin gf = gfr.newGlassFish(props);
        timeTaken = System.currentTimeMillis() - startTime;
        System.out.println("created gf = " + gf + ", timeTaken = " + timeTaken);


        startTime = System.currentTimeMillis();
        gf.start();
        timeTaken = System.currentTimeMillis() - startTime;
        System.out.println("started gf, timeTaken = " + timeTaken);

*/
    }

    private void privilegedStart(final BundleContext bundleContext) throws Exception {
        AccessController.doPrivileged(new PrivilegedAction<Void>() {
            public Void run() {
                try {
                    Properties props = new Properties();
                    props.setProperty(BootstrapProperties.PLATFORM_PROPERTY_KEY, BootstrapProperties.Platform.Felix.toString());

                    logger.info("ThreadContextClassLoader = " + Thread.currentThread().getContextClassLoader() +
                            ", classloader = " + getClass().getClassLoader());

                    Framework framework = (Framework) bundleContext.getBundle(0); // or loop until you find the framework bundle.
                    logger.info("framework bundle = " + framework);
                    props.put("Framework", framework);

                    // Use the bundle Jar URI.
                    props.setProperty(UBER_JAR_URI, bundleContext.getBundle().getLocation());

                    long startTime = System.currentTimeMillis();
                    AnLingXinRuntime gfr = AnLingXinRuntime.bootstrap(
                            new BootstrapProperties(props), getClass().getClassLoader());  // don't use thread context classloader, otherwise the META-INF/services will not be found.
                    long timeTaken = System.currentTimeMillis() - startTime;

                    logger.info("created gfr = " + gfr + ", timeTaken = " + timeTaken);

                    startTime = System.currentTimeMillis();
                    // XXX : Why are we passing the same set of properties to
                    // both bootstrap and newGlassFish ?
                    AnLingXin gf = gfr.newGlassFish(new AnLingXinProperties(props));
                    timeTaken = System.currentTimeMillis() - startTime;
                    System.out.println("created gf = " + gf + ", timeTaken = " + timeTaken);


                    startTime = System.currentTimeMillis();
                    gf.start();
                    timeTaken = System.currentTimeMillis() - startTime;
                    System.out.println("started gf, timeTaken = " + timeTaken);
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
                return null;
            }
        });
    }

    public void stop(BundleContext bundleContext) throws Exception {
        logger.info("EmbeddedGlassFishActivator is stopped");
    }

}
