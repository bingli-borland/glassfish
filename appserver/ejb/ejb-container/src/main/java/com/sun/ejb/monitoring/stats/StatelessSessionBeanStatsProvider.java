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

import java.util.logging.Level;
import java.util.logging.Logger;

import com.sun.ejb.containers.StatelessSessionContainer;

import org.glassfish.external.probe.provider.StatsProviderManager;
import org.glassfish.external.probe.provider.annotations.*;
import org.glassfish.external.statistics.*;
import org.glassfish.external.statistics.impl.*;
import org.glassfish.gmbal.*;

/**
 * Probe listener for the Stateless Session Beans part of the EJB monitoring events. 
 *
 * @author Marina Vatkina
 */
@AMXMetadata(type="stateless-session-bean-mon", group="monitoring", isSingleton=false)
@ManagedObject
public class StatelessSessionBeanStatsProvider extends EjbMonitoringStatsProvider {

    private BoundedRangeStatisticImpl methodReadyCount = null;

    private StatelessSessionContainer delegate;

    public StatelessSessionBeanStatsProvider(StatelessSessionContainer delegate, long beanId,
            String appName, String moduleName, String beanName) {

        super(beanId, appName, moduleName, beanName);
        this.delegate = delegate;

        long now = System.currentTimeMillis();

        methodReadyCount = new BoundedRangeStatisticImpl(
            0, 0, 0, delegate.getMaxPoolSize(), delegate.getSteadyPoolSize(),
            "MethodReadyCount", "count", "Number of stateless session beans in MethodReady state",
            now, now);
    }

    @ManagedAttribute(id="methodreadycount")
    @Description( "Number of stateless session beans in MethodReady state")
    public RangeStatistic getMethodReadyCount() {
        methodReadyCount.setCurrent(delegate.getMethodReadyCount());
        return methodReadyCount;
    }

}
