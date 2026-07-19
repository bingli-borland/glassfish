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


package com.astra.enterprise.web.admin.monitor;

import org.glassfish.external.probe.provider.annotations.*;
import org.glassfish.grizzly.Buffer;

/**
 * Provider interface for HTTP request/response related probes.
 */
@ProbeProvider(moduleProviderName="glassfish", moduleName="web", probeProviderName="http-service")
public class RequestProbeProvider {

    @Probe(name="requestStartEvent")
    public void requestStartEvent(
        @ProbeParam("appName") String appName,
        @ProbeParam("hostName") String hostName,
        @ProbeParam("serverName") String serverName,
        @ProbeParam("serverPort") int serverPort,
        @ProbeParam("contextPath") String contextPath,
        @ProbeParam("servletPath") String servletPath) {}
    
    @Probe(name="requestEndEvent")
    public void requestEndEvent(
        @ProbeParam("appName") String appName,
        @ProbeParam("hostName") String hostName,
        @ProbeParam("serverName") String serverName,
        @ProbeParam("serverPort") int serverPort,
        @ProbeParam("contextPath") String contextPath,
        @ProbeParam("servletPath") String servletPath,
        @ProbeParam("statusCode") int statusCode,
        @ProbeParam("method") String method,
        @ProbeParam("uri") String uri) {}

    @Probe(name="dataReceivedEvent")
    public void dataReceivedEvent(
        @ProbeParam("size") int size,
        @ProbeParam("hostName") String hostName) {}

    @Probe(name="dataSentEvent")
    public void dataSentEvent(
        @ProbeParam("size") long size,
        @ProbeParam("hostName") String hostName) {}

}
