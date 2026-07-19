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


package com.sun.web.security;

import org.glassfish.external.probe.provider.annotations.Probe;
import org.glassfish.external.probe.provider.annotations.ProbeParam;
import org.glassfish.external.probe.provider.annotations.ProbeProvider;

/**
 *
 * @author nithyasubramanian
 */
@ProbeProvider(moduleProviderName="glassfish",moduleName="security",probeProviderName="login" )
public class LoginProbeProvider {
    
    @Probe(name="loginSuccessfulEvent")
    public void loginSuccessfulEvent(@ProbeParam("username") String username){}
    
    @Probe(name="loginFailedEvent")
    public void loginFailedEvent(@ProbeParam("username") String username){}

}
