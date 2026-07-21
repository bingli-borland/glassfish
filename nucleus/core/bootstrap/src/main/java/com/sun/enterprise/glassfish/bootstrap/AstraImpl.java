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


package com.sun.enterprise.glassfish.bootstrap;

import com.sun.enterprise.module.bootstrap.ModuleStartup;
import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraException;
import org.glassfish.hk2.api.ServiceLocator;

import java.util.Properties;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */

public class AstraImpl implements Astra {

    private ModuleStartup gfKernel;
    private ServiceLocator habitat;
    volatile Status status = Status.INIT;

    public AstraImpl(ModuleStartup gfKernel, ServiceLocator habitat, Properties gfProps) throws AstraException {
        this.gfKernel = gfKernel;
        this.habitat = habitat;
        configure(gfProps);
    }

    private void configure(Properties gfProps) throws AstraException {
        // If there are custom configurations like http.port, https.port, jmx.port then configure them.
        Configurator configurator = new ConfiguratorImpl(habitat);
        configurator.configure(gfProps);
    }

    public synchronized void start() throws AstraException {
        if (status == Status.STARTED || status == Status.STARTING || status == Status.DISPOSED) {
            throw new IllegalStateException("Already in " + status + " state.");
        }
        status = Status.STARTING;
        gfKernel.start();
        status = Status.STARTED;
    }

    public synchronized void stop() throws AstraException {
        if (status == Status.STOPPED || status == Status.STOPPING || status == Status.DISPOSED) {
            throw new IllegalStateException("Already in " + status + " state.");
        }
        status = Status.STOPPING;
        gfKernel.stop();
        status = Status.STOPPED;
    }

    public synchronized void dispose() throws AstraException {
        if (status == Status.DISPOSED) {
            throw new IllegalStateException("Already disposed.");
        } else if (status != Status.STOPPED) {
            try {
                stop();
            } catch (Exception e) {
                // ignore and continue.
                e.printStackTrace();
            }
        }
        this.gfKernel = null;
        this.habitat = null;
        this.status = Status.DISPOSED;
    }

    public Status getStatus() {
        return status;
    }

    public <T> T getService(Class<T> serviceType) throws AstraException {
        return getService(serviceType, null);
    }

    public synchronized <T> T getService(Class<T> serviceType, String serviceName) throws AstraException {
        if (status != Status.STARTED) {
            throw new IllegalArgumentException("Server is not started yet. It is in " + status + "state");
        }

        return serviceName != null ? habitat.<T>getService(serviceType, serviceName) :
                habitat.<T>getService(serviceType);
    }

    public Deployer getDeployer() throws AstraException {
        return getService(Deployer.class);
    }

    public CommandRunner getCommandRunner() throws AstraException {
        return getService(CommandRunner.class);
    }

}
