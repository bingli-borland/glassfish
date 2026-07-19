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
 * Provider interface for Statement leak related probes.
 *
 * @author Shalini M
 */
@ProbeProvider(moduleProviderName = JdbcRAConstants.GLASSFISH,
        moduleName = JdbcRAConstants.JDBCRA, probeProviderName = JdbcRAConstants.STATEMENT_LEAK_PROBE)
public class StatementLeakProbeProvider {

    /**
     * Emits probe event/notification that the given connection pool
     * <code>poolName</code>has got a potential statement leak event.
     *
     * @param poolName for which statement leak occurred
     */
    @Probe(name = JdbcRAConstants.POTENTIAL_STATEMENT_LEAK)
    public void potentialStatementLeakEvent(@ProbeParam("poolName") String poolName,
                                            @ProbeParam("appName") String appName,
                                            @ProbeParam("moduleName") String moduleName) {
    }

}
