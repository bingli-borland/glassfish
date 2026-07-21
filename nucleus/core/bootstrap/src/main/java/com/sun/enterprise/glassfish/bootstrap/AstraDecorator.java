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

import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.Astra;
import com.astra.enterprise.embeddable.AstraException;

/**
 * A decorator for Astra
 * 
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class AstraDecorator implements Astra {
    private Astra decoratedGf;

    public AstraDecorator(Astra decoratedGf) {
        this.decoratedGf = decoratedGf;
    }

    @Override
    public void start() throws AstraException {
        decoratedGf.start();
    }

    @Override
    public void stop() throws AstraException {
        decoratedGf.stop();
    }

    @Override
    public void dispose() throws AstraException {
        decoratedGf.dispose();
    }

    @Override
    public Status getStatus() throws AstraException {
        return decoratedGf.getStatus();
    }

    @Override
    public <T> T getService(Class<T> serviceType) throws AstraException {
        return decoratedGf.getService(serviceType);
    }

    @Override
    public <T> T getService(Class<T> serviceType, String serviceName) throws AstraException {
        return decoratedGf.getService(serviceType, serviceName);
    }

    @Override
    public Deployer getDeployer() throws AstraException {
        return decoratedGf.getDeployer();
    }

    @Override
    public CommandRunner getCommandRunner() throws AstraException {
        return decoratedGf.getCommandRunner();
    }
}
