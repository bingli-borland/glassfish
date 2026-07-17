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


package com.sun.enterprise.glassfish.bootstrap;

import com.astra.enterprise.embeddable.CommandRunner;
import com.astra.enterprise.embeddable.Deployer;
import com.astra.enterprise.embeddable.GlassFish;
import com.astra.enterprise.embeddable.GlassFishException;

/**
 * A decorator for GlassFish
 * 
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class GlassFishDecorator implements GlassFish {
    private GlassFish decoratedGf;

    public GlassFishDecorator(GlassFish decoratedGf) {
        this.decoratedGf = decoratedGf;
    }

    @Override
    public void start() throws GlassFishException {
        decoratedGf.start();
    }

    @Override
    public void stop() throws GlassFishException {
        decoratedGf.stop();
    }

    @Override
    public void dispose() throws GlassFishException {
        decoratedGf.dispose();
    }

    @Override
    public Status getStatus() throws GlassFishException {
        return decoratedGf.getStatus();
    }

    @Override
    public <T> T getService(Class<T> serviceType) throws GlassFishException {
        return decoratedGf.getService(serviceType);
    }

    @Override
    public <T> T getService(Class<T> serviceType, String serviceName) throws GlassFishException {
        return decoratedGf.getService(serviceType, serviceName);
    }

    @Override
    public Deployer getDeployer() throws GlassFishException {
        return decoratedGf.getDeployer();
    }

    @Override
    public CommandRunner getCommandRunner() throws GlassFishException {
        return decoratedGf.getCommandRunner();
    }
}
