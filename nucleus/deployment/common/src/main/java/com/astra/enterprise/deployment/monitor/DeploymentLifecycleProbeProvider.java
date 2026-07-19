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


package com.astra.enterprise.deployment.monitor;

import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;
import org.glassfish.external.probe.provider.annotations.ProbeProvider;

/**
 * Provider interface for deployment lifecycle related probe events.
 */
@ProbeProvider(moduleProviderName="glassfish", moduleName="deployment", probeProviderName="lifecycle")
public class DeploymentLifecycleProbeProvider {

    /*
     * Emits probe event that the application with 
     * <code>appName</code> and <code>appType</code> has been deployed.
     *
     * @param appName the name of the application has been deployed
     * @param appType the type of the application has been deployed
     * @param loadTime the time it took for this application to load
     *
     */
    @Probe(name="applicationDeployedEvent")
    public void applicationDeployedEvent(
        @ProbeParam("appName") String appName,
        @ProbeParam("appType") String appType, 
        @ProbeParam("loadTime") String loadTime) {}


    /**
     * Emits probe event that the application with the given
     * <code>appName</code> and <code>appType</code> has been undeployed.
     *
     * @param appName the name of the application has been undeployed
     * @param appType the type of the application has been undeployed
     *
     */
    @Probe(name="applicationUndeployedEvent")
    public void applicationUndeployedEvent(
        @ProbeParam("appName") String appName,
        @ProbeParam("appType") String appType) {}
}
