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


package com.sun.gjc.monitoring;

import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;
import org.glassfish.external.probe.provider.annotations.ProbeProvider;

/**
 * Provider interface for JDBC RA related probes.
 *
 * @author Shalini M
 */
@ProbeProvider(moduleProviderName=JdbcRAConstants.GLASSFISH,
moduleName=JdbcRAConstants.JDBCRA, probeProviderName=JdbcRAConstants.STATEMENT_CACHE_PROBE)
public class StatementCacheProbeProvider {

    /**
     * Emits probe event/notification that the given connection pool
     * <code>poolName</code>has got a statement cache hit event
     *
     * @param poolName for which statement cache hit occurred
     * @param increment number of times the statement cache was hit
     */
    @Probe(name=JdbcRAConstants.STATEMENT_CACHE_HIT)
    public void statementCacheHitEvent(@ProbeParam("poolName") String poolName,
                                       @ProbeParam("appName") String appName,
                                       @ProbeParam("moduleName") String moduleName
                                       ) {

    }

    /**
     * Emits probe event/notification that the given connection pool
     * <code>poolName</code>has got a statement cache miss event
     *
     * @param poolName for which statement cache miss occurred
     * @param increment number of times the statement cache was missed
     */
    @Probe(name=JdbcRAConstants.STATEMENT_CACHE_MISS)
    public void statementCacheMissEvent(@ProbeParam("poolName") String poolName,
                                        @ProbeParam("appName") String appName,
                                        @ProbeParam("moduleName") String moduleName
                                        ) {

    }

}
