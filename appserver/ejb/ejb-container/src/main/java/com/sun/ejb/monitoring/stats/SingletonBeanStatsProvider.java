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


package com.sun.ejb.monitoring.stats;

import org.glassfish.gmbal.*;

/**
 * Defines SingletonBeanStatsProvider
 *
 * @author Marina Vatkina
 */
@AMXMetadata(type="singleton-bean-mon", group="monitoring", isSingleton=false)
@ManagedObject
public class SingletonBeanStatsProvider extends EjbMonitoringStatsProvider {

    public SingletonBeanStatsProvider(long beanId, String appName,
            String moduleName, String beanName) {
        super(beanId, appName, moduleName, beanName);
    }
}
