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


package com.sun.enterprise.v3.services.impl.monitor.probes;

import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;
import org.glassfish.external.probe.provider.annotations.ProbeProvider;

/**
 * Probe provider interface for connections keep-alive related events.
 * 
 * @author Alexey Stashok
 */
@ProbeProvider (moduleProviderName="glassfish", moduleName="kernel", probeProviderName="connections-keep-alive")
public class KeepAliveProbeProvider {
    @Probe(name="setMaxCountRequestsEvent")
    public void setMaxCountRequestsEvent(
            @ProbeParam("listenerName") String listenerName,
            @ProbeParam("maxRequests") int maxRequests) {}

    @Probe(name="setTimeoutInSecondsEvent")
    public void setTimeoutInSecondsEvent(
            @ProbeParam("listenerName") String listenerName,
            @ProbeParam("timeoutInSeconds") int timeoutInSeconds) {}

    @Probe(name="incrementCountConnectionsEvent")
    public void incrementCountConnectionsEvent(
            @ProbeParam("listenerName") String listenerName) {}

    @Probe(name="decrementCountConnectionsEvent")
    public void decrementCountConnectionsEvent(
            @ProbeParam("listenerName") String listenerName) {}

    @Probe(name="incrementCountFlushesEvent")
    public void incrementCountFlushesEvent(
            @ProbeParam("listenerName") String listenerName) {}

    @Probe(name="incrementCountHitsEvent")
    public void incrementCountHitsEvent(
            @ProbeParam("listenerName") String listenerName) {}

    @Probe(name="incrementCountRefusalsEvent")
    public void incrementCountRefusalsEvent(
            @ProbeParam("listenerName") String listenerName) {}

    @Probe(name="incrementCountTimeoutsEvent")
    public void incrementCountTimeoutsEvent(
            @ProbeParam("listenerName") String listenerName) {}
}
