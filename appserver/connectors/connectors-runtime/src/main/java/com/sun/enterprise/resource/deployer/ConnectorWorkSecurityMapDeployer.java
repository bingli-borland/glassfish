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


package com.sun.enterprise.resource.deployer;

import com.astra.enterprise.connectors.config.WorkSecurityMap;
import com.astra.enterprise.resourcebase.resources.api.ResourceDeployer;
import com.astra.enterprise.resourcebase.resources.api.ResourceDeployerInfo;
import org.jvnet.hk2.annotations.Service;

import javax.inject.Singleton;

@Service
@ResourceDeployerInfo(WorkSecurityMap.class)
@Singleton
public class ConnectorWorkSecurityMapDeployer  extends AbstractConnectorResourceDeployer {

    public synchronized void deployResource(Object resource, String applicationName, String moduleName)
            throws Exception {
        //no-op
    }
    
    public void deployResource(Object resoure) throws Exception {
        //no-op
    }

    public void undeployResource(Object resoure) throws Exception {
        //no-op
    }

    public void undeployResource(Object resource, String applicationName, String moduleName) throws Exception{
        //no-op
    }

    public void redeployResource(Object resource) throws Exception {
        //no-op
    }

    public void enableResource(Object resoure) throws Exception {
        //no-op
    }

    public void disableResource(Object resoure) throws Exception {
        //no-op
    }

    public boolean handles(Object resource) {
        return resource instanceof WorkSecurityMap;
    }

    /**
     * @inheritDoc
     */
    public boolean supportsDynamicReconfiguration() {
        return false;
    }

    /**
     * @inheritDoc
     */
    public Class[] getProxyClassesForDynamicReconfiguration() {
        return new Class[0];
    }
}
