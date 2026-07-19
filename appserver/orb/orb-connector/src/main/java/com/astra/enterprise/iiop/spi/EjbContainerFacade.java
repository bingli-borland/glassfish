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


package com.astra.enterprise.iiop.spi;

import java.rmi.Remote;

import com.sun.enterprise.deployment.EjbDescriptor;

/**
 * Provides ejb-specific services to iiop glue code.
 */
public interface EjbContainerFacade {

    EjbDescriptor getEjbDescriptor();

    ClassLoader getClassLoader();

    Remote getTargetObject(byte[] instanceKey,
                           String generatedRemoteBusinessIntf);

    void releaseTargetObject(Remote remoteObj);

    String getUseThreadPoolId();

    boolean getPassByReference();

}


