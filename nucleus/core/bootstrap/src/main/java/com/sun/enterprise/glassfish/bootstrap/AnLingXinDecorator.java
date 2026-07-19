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
import com.astra.enterprise.embeddable.AnLingXin;
import com.astra.enterprise.embeddable.AnLingXinException;

/**
 * A decorator for AnLingXin
 * 
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public class AnLingXinDecorator implements AnLingXin {
    private AnLingXin decoratedGf;

    public AnLingXinDecorator(AnLingXin decoratedGf) {
        this.decoratedGf = decoratedGf;
    }

    @Override
    public void start() throws AnLingXinException {
        decoratedGf.start();
    }

    @Override
    public void stop() throws AnLingXinException {
        decoratedGf.stop();
    }

    @Override
    public void dispose() throws AnLingXinException {
        decoratedGf.dispose();
    }

    @Override
    public Status getStatus() throws AnLingXinException {
        return decoratedGf.getStatus();
    }

    @Override
    public <T> T getService(Class<T> serviceType) throws AnLingXinException {
        return decoratedGf.getService(serviceType);
    }

    @Override
    public <T> T getService(Class<T> serviceType, String serviceName) throws AnLingXinException {
        return decoratedGf.getService(serviceType, serviceName);
    }

    @Override
    public Deployer getDeployer() throws AnLingXinException {
        return decoratedGf.getDeployer();
    }

    @Override
    public CommandRunner getCommandRunner() throws AnLingXinException {
        return decoratedGf.getCommandRunner();
    }
}
