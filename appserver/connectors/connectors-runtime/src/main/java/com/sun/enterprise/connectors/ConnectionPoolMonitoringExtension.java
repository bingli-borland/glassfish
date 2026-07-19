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

import com.sun.enterprise.resource.pool.monitor.ConnectionPoolAppProbeProvider;
import com.sun.enterprise.resource.pool.monitor.ConnectionPoolProbeProvider;
import com.astra.enterprise.resourcebase.resources.api.PoolInfo;
import org.jvnet.hk2.annotations.Contract;

/**
 * @author Shalini M
 */

@Contract
public interface ConnectionPoolMonitoringExtension {
    void registerPool(PoolInfo poolInfo);

    void unregisterPool(PoolInfo poolInfo);

    /**
     * Register connection pool for Application based monitoring
     * @param appName
     * @return
     */
    ConnectionPoolAppProbeProvider registerConnectionPool(PoolInfo poolInfo,
                                                          String appName);
    void unRegisterConnectionPool();

    ConnectionPoolProbeProvider createProbeProvider();

}
