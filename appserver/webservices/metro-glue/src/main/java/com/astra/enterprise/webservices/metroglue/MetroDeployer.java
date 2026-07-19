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


package com.astra.enterprise.webservices.metroglue;

import com.astra.enterprise.api.deployment.ApplicationContainer;
import com.astra.enterprise.api.deployment.ApplicationContext;
import com.astra.enterprise.api.deployment.DeploymentContext;
import com.astra.enterprise.deployment.common.DeploymentException;
import com.astra.enterprise.deployment.common.SimpleDeployer;
import org.jvnet.hk2.annotations.Service;

/**
 *
 * @author Marek Potociar (marek.potociar at sun.com)
 */
@Service
public class MetroDeployer extends SimpleDeployer<MetroContainer, MetroDeployer.MetroApplicationContainer> {

    public static final class MetroApplicationContainer implements ApplicationContainer<Object> {

        @Override
        public Object getDescriptor() {
            return null;
        }

        @Override
        public boolean start(ApplicationContext startupContxt) {
            return true;
        }

        @Override
        public boolean stop(ApplicationContext stopContext) {
            return true;
        }

        @Override
        public boolean suspend() {
            return true;
        }

        @Override
        public boolean resume() {
            return true;
        }

        @Override
        public ClassLoader getClassLoader() {
            return null;
        }
    }

    @Override
    protected void generateArtifacts(DeploymentContext dc) throws DeploymentException {
        // noop
    }

    @Override
    protected void cleanArtifacts(DeploymentContext dc) throws DeploymentException {
        // noop
    }
}
