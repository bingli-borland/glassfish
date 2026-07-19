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


package com.astra.enterprise.api.naming;

import org.jvnet.hk2.annotations.Contract;

/**
 * Used by application client container to configure default
 * naming behavior for a client JVM. Must be used before
 * any new InitialContext() is created within the JVM.
 */

@Contract
public interface ClientNamingConfigurator {


    public void setDefaultHost(String host);

    public void setDefaultPort(String port);


}
