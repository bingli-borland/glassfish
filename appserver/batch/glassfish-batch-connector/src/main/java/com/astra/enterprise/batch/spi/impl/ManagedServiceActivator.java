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


package com.astra.enterprise.batch.spi.impl;

import org.jvnet.hk2.annotations.Service;

import javax.inject.Inject;

/**
 * @author Mahesh Kannan
 */
@Service
public class ManagedServiceActivator {

    // Ensure that config for this object has been created
    @Inject
    com.astra.enterprise.concurrent.config.ManagedExecutorService.ManagedExecutorServiceConfigActivator managedExecutorServiceConfigActivator;

}
