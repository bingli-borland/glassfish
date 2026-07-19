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

import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;
import org.glassfish.external.probe.provider.annotations.ProbeProvider;

/**
 * Provider interface for web module lifecycle related probe events.
 */
@ProbeProvider(moduleProviderName="glassfish", moduleName="web", probeProviderName="web-module")
public class WebModuleProbeProvider {

    /**
     * Emits probe event that the web module with the given
     * <code>appName</code> has been loaded on the virtual server with
     * the given <code>hostName</code>.
     *
     * @param appName
     */
    @Probe(name="webModuleStartedEvent")
    public void webModuleStartedEvent(
        @ProbeParam("appName") String appName,
        @ProbeParam("hostName") String hostName) {}


    /**
     * Emits probe event that the web module with the given
     * <code>appName</code> has been unloaded from the virtual server with
     * the given <code>hostName</code>.
     */
    @Probe(name="webModuleStoppedEvent")
    public void webModuleStoppedEvent(
        @ProbeParam("appName") String appName,
        @ProbeParam("hostName") String hostName) {}
}
