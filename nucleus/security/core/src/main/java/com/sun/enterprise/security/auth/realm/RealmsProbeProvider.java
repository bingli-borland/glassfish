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


package com.sun.enterprise.security.auth.realm;
import org.glassfish.external.probe.provider.annotations.ProbeProvider;
import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;

/**
 *
 * @author nithyasubramanian
 */
@ProbeProvider(moduleProviderName="glassfish",moduleName="security",probeProviderName="realm")
public class RealmsProbeProvider {
    
    @Probe(name="realmAddedEvent")
    public void realmAddedEvent(
            @ProbeParam("realmName") String realmName
            )
    {}
    
    @Probe(name="realmRemovedEvent")
    public void realmRemovedEvent(
            @ProbeParam("realmName") String realmName
            )
    {}

}
