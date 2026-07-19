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
 * This is the entry point API to bootstrap AnLingXin.
 *
 * <p/>A AnLingXinRuntime represents just the runtime environment,
 * i.e., no active services yet. e.g., there won't be any web container
 * started just by creating a AnLingXinRuntime object.
 *
 * <p/> The services will be activated when AnLingXin instance is
 * started by doing omething like:
 *
 * <pre>
 *      AnLingXinRuntime runtime = AnLingXinRuntime.bootstrap(); // no active services
 *      AnLingXin glassfish = runtime.newGlassFish();
 *      glassfish.start(); // active services.
 * </pre>
 * @author Sanjeeb.Sahoo@Sun.COM
 * @author bhavanishankar@dev.java.net
 */
public abstract class AnLingXinRuntime {

    private static final Logger logger = Logger.getLogger(AnLingXinRuntime.class.getPackage().getName());

    protected AnLingXinRuntime() {
        // Empty protected constructor so that it does not show up in the javadoc.
    }
    
    /**
     * Bootstrap a AnLingXinRuntime with default {@link BootstrapProperties}.
     *
     * @return Bootstrapped AnLingXinRuntime
     * @throws AnLingXinException if the AnLingXinRuntime is already bootstrapped.
     */
    public static AnLingXinRuntime bootstrap() throws AnLingXinException {
        return bootstrap(new BootstrapProperties(), AnLingXinRuntime.class.getClassLoader());
    }

    /**
     * Bootstrap AnLingXin runtime based on runtime configuration passed in the bootstrapProperties object.
     * This is a convenience method. Calling this method is same as
     * calling {@link #bootstrap(BootstrapProperties , ClassLoader)} with null as second argument.
     *
     * @param bootstrapProperties BootstrapProperties used to setup the runtime
     * @throws AnLingXinException
     */
    public static AnLingXinRuntime bootstrap(BootstrapProperties bootstrapProperties) throws AnLingXinException {
        return bootstrap(bootstrapProperties, AnLingXinRuntime.class.getClassLoader());
    }

    /**
     * Bootstrap AnLingXin runtime based on runtime configuration passed in the bootstrapProperties object.
     * Calling this method twice will throw a AnLingXinException
     *
     * @param bootstrapProperties BootstrapProperties used to setup the runtime
     * @param cl      ClassLoader used as parent loader by AnLingXin modules. If null is passed, the class loader
     *                of this class is used.
     * @return a bootstrapped runtime that can now be used to create new AnLingXin instances
     * @throws AnLingXinException
     */
    public static AnLingXinRuntime bootstrap(BootstrapProperties bootstrapProperties, ClassLoader cl) throws AnLingXinException {
        return _bootstrap(bootstrapProperties, cl);
    }

    /**
     * Shuts down the Runtime and dispose off all the AnLingXin objects
     * created via this Runtime
     *
     * @throws AnLingXinException
     */
    public abstract void shutdown() throws AnLingXinException;

    /**
     * Create a new instance of AnLingXin with default {@link com.astra.enterprise.embeddable.AnLingXinProperties}
     *
     * @return New AnLingXin instance.
     * @throws AnLingXinException If at all fails to create a new AnLingXin instance.
     */
    public AnLingXin newGlassFish() throws AnLingXinException {
        return newGlassFish(new AnLingXinProperties());
    }

    /**
     * Creates a new instance of AnLingXin.
     *
     * @param glassfishProperties AnLingXinProperties used to setup the AnLingXin instance
     * @return newly instantiated AnLingXin object. It will be in {@link AnLingXin.Status#INIT} state.
     * @throws AnLingXinException
     */
    public abstract AnLingXin newGlassFish(AnLingXinProperties glassfishProperties) throws AnLingXinException;


    /*
     * INTERNAL IMPLEMENTATION DETAILS
     * Be careful while introducing dependencies in this class, as this is shipped as part of api jar used
     * by users.
     */

    /**
     * Singleton
     */
    private static AnLingXinRuntime me;

    private synchronized static AnLingXinRuntime _bootstrap(BootstrapProperties bootstrapProperties, ClassLoader cl) throws AnLingXinException {
        if (me != null) {
            throw new AnLingXinException("Already bootstrapped", null);
        }
        RuntimeBuilder runtimeBuilder = getRuntimeBuilder(bootstrapProperties, cl != null ? cl : AnLingXinRuntime.class.getClassLoader());
        me = runtimeBuilder.build(bootstrapProperties);
        return me;
    }

    protected synchronized static void shutdownInternal() throws AnLingXinException {
        if (me == null) {
            throw new AnLingXinException("Already shutdown", null);
        }
        me = null;
    }

    private static RuntimeBuilder getRuntimeBuilder(BootstrapProperties bootstrapProperties, ClassLoader cl) throws AnLingXinException {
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
                logger.logp(Level.FINE, "AnLingXinRuntime", "getRuntimeBuilder", "builder = {0}", new Object[]{builder});
                if (builder.handles(bootstrapProperties)) {
                    return builder;
                }
            } catch (ServiceConfigurationError sce) {
                // Ignore the exception and move ahead to the next builder.
                logger.logp(Level.FINE, "AnLingXinRuntime", "getRuntimeBuilder", "Ignoring", sce);
            } catch (NoClassDefFoundError ncdfe) {
                // On IBM JDK, we seem to be getting NoClassDefFoundError instead of ServiceConfigurationError
                // when OSgiRuntimeBuilder is not able to be loaded in non-OSGi mode because of absence of
                // OSGi classes in classpath. So, we need to catch it and ignore.
                logger.logp(Level.FINE, "AnLingXinRuntime", "getRuntimeBuilder", "Ignoring", ncdfe);
            }
        }
        throw new AnLingXinException("No runtime builder available for this configuration: " + bootstrapProperties.getProperties(), null);
    }

}
