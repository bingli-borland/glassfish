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


package com.sun.enterprise.connectors;

import com.sun.appserv.connectors.internal.api.ConnectorRuntimeException;
import com.sun.enterprise.config.serverbeans.Resource;
import com.sun.enterprise.deployment.Application;
import com.astra.enterprise.resourcebase.resources.api.PoolInfo;
import com.astra.enterprise.resourcebase.resources.api.ResourceInfo;
import org.jvnet.hk2.annotations.Contract;
import org.jvnet.hk2.config.ConfigBeanProxy;

import java.util.Collection;

/**
 * @author Shalini M
 */

@Contract
public interface ConnectorRuntimeExtension {

    /**
     * Return the collection of system resources and pools.
     *
     * @return collection of system resources and pools.
     */
    Collection<Resource> getAllSystemRAResourcesAndPools();


    void registerDataSourceDefinitions(Application application);

    void unRegisterDataSourceDefinitions(Application application);

    public Object lookupDataSourceInDAS(ResourceInfo resourceInfo) throws ConnectorRuntimeException;

    public DeferredResourceConfig getDeferredResourceConfig(Object resource,
                                                            Object pool, String resType, String raName)
            throws ConnectorRuntimeException;

    public String getResourceType(ConfigBeanProxy cb);

    public boolean isConnectionPoolReferredInServerInstance(PoolInfo poolInfo);

    public PoolInfo getPoolNameFromResourceJndiName(ResourceInfo resourceInfo);
}
