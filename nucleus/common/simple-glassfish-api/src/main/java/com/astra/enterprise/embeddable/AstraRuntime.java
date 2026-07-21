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


package com.astra.enterprise.embeddable;

import com.astra.enterprise.embeddable.spi.RuntimeBuilder;

import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * This is the entry point API to bootstrap Astra.
 *
 * <p/>A AstraRuntime represents just the runtime environment,
 * i.e., no active services yet. e.g., there won't be any web container
 * started just by creating a AstraRuntime object.
 *
 * <p/> The services will be activated when Astra instance is
 * started by doing omething like:
 *
 * <pre>
 *      AstraRuntime runtime = AstraRuntime.bootstrap(); // no active services
 *      Astra glassfish = runtime.newGlassFish();
 *      glassfish.start(); // active services.
 * </pre>
 * @author Sanjeeb.Sahoo@Sun.COM
 * @author bhavanishankar@dev.java.net
 */
public abstract class AstraRuntime {

    private static final Logger logger = Logger.getLogger(AstraRuntime.class.getPackage().getName());

    protected AstraRuntime() {
        // Empty protected constructor so that it does not show up in the javadoc.
    }
    
    /**
     * Bootstrap a AstraRuntime with default {@link BootstrapProperties}.
     *
     * @return Bootstrapped AstraRuntime
     * @throws AstraException if the AstraRuntime is already bootstrapped.
     */
    public static AstraRuntime bootstrap() throws AstraException {
        return bootstrap(new BootstrapProperties(), AstraRuntime.class.getClassLoader());
    }

    /**
     * Bootstrap Astra runtime based on runtime configuration passed in the bootstrapProperties object.
     * This is a convenience method. Calling this method is same as
     * calling {@link #bootstrap(BootstrapProperties , ClassLoader)} with null as second argument.
     *
     * @param bootstrapProperties BootstrapProperties used to setup the runtime
     * @throws AstraException
     */
    public static AstraRuntime bootstrap(BootstrapProperties bootstrapProperties) throws AstraException {
        return bootstrap(bootstrapProperties, AstraRuntime.class.getClassLoader());
    }

    /**
     * Bootstrap Astra runtime based on runtime configuration passed in the bootstrapProperties object.
     * Calling this method twice will throw a AstraException
     *
     * @param bootstrapProperties BootstrapProperties used to setup the runtime
     * @param cl      ClassLoader used as parent loader by Astra modules. If null is passed, the class loader
     *                of this class is used.
     * @return a bootstrapped runtime that can now be used to create new Astra instances
     * @throws AstraException
     */
    public static AstraRuntime bootstrap(BootstrapProperties bootstrapProperties, ClassLoader cl) throws AstraException {
        return _bootstrap(bootstrapProperties, cl);
    }

    /**
     * Shuts down the Runtime and dispose off all the Astra objects
     * created via this Runtime
     *
     * @throws AstraException
     */
    public abstract void shutdown() throws AstraException;

    /**
     * Create a new instance of Astra with default {@link com.astra.enterprise.embeddable.AstraProperties}
     *
     * @return New Astra instance.
     * @throws AstraException If at all fails to create a new Astra instance.
     */
    public Astra newGlassFish() throws AstraException {
        return newGlassFish(new AstraProperties());
    }

    /**
     * Creates a new instance of Astra.
     *
     * @param glassfishProperties AstraProperties used to setup the Astra instance
     * @return newly instantiated Astra object. It will be in {@link Astra.Status#INIT} state.
     * @throws AstraException
     */
    public abstract Astra newGlassFish(AstraProperties glassfishProperties) throws AstraException;


    /*
     * INTERNAL IMPLEMENTATION DETAILS
     * Be careful while introducing dependencies in this class, as this is shipped as part of api jar used
     * by users.
     */

    /**
     * Singleton
     */
    private static AstraRuntime me;

    private synchronized static AstraRuntime _bootstrap(BootstrapProperties bootstrapProperties, ClassLoader cl) throws AstraException {
        if (me != null) {
            throw new AstraException("Already bootstrapped", null);
        }
        RuntimeBuilder runtimeBuilder = getRuntimeBuilder(bootstrapProperties, cl != null ? cl : AstraRuntime.class.getClassLoader());
        me = runtimeBuilder.build(bootstrapProperties);
        return me;
    }

    protected synchronized static void shutdownInternal() throws AstraException {
        if (me == null) {
            throw new AstraException("Already shutdown", null);
        }
        me = null;
    }

    private static RuntimeBuilder getRuntimeBuilder(BootstrapProperties bootstrapProperties, ClassLoader cl) throws AstraException {
//        StringBuilder sb = new StringBuilder("Launcher Class Loader = " + cl);
//        if (cl instanceof URLClassLoader) {
//            sb.append("has following Class Path: ");
//            for (URL url : URLClassLoader.class.cast(cl).getURLs()) {
//                sb.append(url).append(", ");
//            }
//        }
//        System.out.println(sb);
        Iterator<RuntimeBuilder> runtimeBuilders = ServiceLoader.load(RuntimeBuilder.class, cl).iterator();
        while (runtimeBuilders.hasNext()) {
            try {
                RuntimeBuilder builder = runtimeBuilders.next();
                logger.logp(Level.FINE, "AstraRuntime", "getRuntimeBuilder", "builder = {0}", new Object[]{builder});
                if (builder.handles(bootstrapProperties)) {
                    return builder;
                }
            } catch (ServiceConfigurationError sce) {
                // Ignore the exception and move ahead to the next builder.
                logger.logp(Level.FINE, "AstraRuntime", "getRuntimeBuilder", "Ignoring", sce);
            } catch (NoClassDefFoundError ncdfe) {
                // On IBM JDK, we seem to be getting NoClassDefFoundError instead of ServiceConfigurationError
                // when OSgiRuntimeBuilder is not able to be loaded in non-OSGi mode because of absence of
                // OSGi classes in classpath. So, we need to catch it and ignore.
                logger.logp(Level.FINE, "AstraRuntime", "getRuntimeBuilder", "Ignoring", ncdfe);
            }
        }
        throw new AstraException("No runtime builder available for this configuration: " + bootstrapProperties.getProperties(), null);
    }

}
