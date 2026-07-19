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


package com.sun.enterprise.connectors.work.monitor;

import org.glassfish.external.probe.provider.annotations.ProbeProvider;
import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;


/**
 * Provider interface for Connector Work Management Related Probes
 *
 * @author Jagadish Ramu.
 */

@ProbeProvider(moduleProviderName = "glassfish", moduleName = "jca", probeProviderName = "work-management")
public class WorkManagementProbeProvider {


    @Probe(name = "workSubmitted")
    public void workSubmitted(
            @ProbeParam("raName") String raName
    ) {}

    @Probe(name = "workQueued")
    public void workQueued(
            @ProbeParam("raName") String raName
    ) {}

    @Probe(name = "workWaitedFor")
    public void workWaitedFor(
            @ProbeParam("raName") String raName,
            @ProbeParam("elapsedTime") long elapsedTime
    ) {}

    @Probe(name = "workDequeued")
    public void workDequeued(
            @ProbeParam("raName") String raName
    ) {}

    @Probe(name = "workProcessingStarted")
    public void workProcessingStarted(
            @ProbeParam("raName") String raName
    ) {}

    @Probe(name = "workProcessingCompleted")
    public void workProcessingCompleted(
            @ProbeParam("raName") String raName
    ) {}

    @Probe(name = "workProcessed")
    public void workProcessed(
            @ProbeParam("raName") String raName
    ) {}

    @Probe(name = "workTimedOut")
    public void workTimedOut(
            @ProbeParam("raName") String raName
    ) {}

}
