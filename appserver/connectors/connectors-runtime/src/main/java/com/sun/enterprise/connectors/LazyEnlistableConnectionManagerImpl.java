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


package com.sun.enterprise.connectors;


import com.astra.enterprise.resourcebase.resources.api.PoolInfo;
import com.astra.enterprise.resourcebase.resources.api.ResourceInfo;

import javax.resource.ResourceException;
import javax.resource.spi.LazyEnlistableConnectionManager;

/**
 * @author Aditya Gore
 */
public class LazyEnlistableConnectionManagerImpl extends ConnectionManagerImpl
        implements LazyEnlistableConnectionManager 
{
    public LazyEnlistableConnectionManagerImpl( PoolInfo poolInfo, ResourceInfo resourceInfo ) {
        super( poolInfo, resourceInfo );
    }
    
    public void lazyEnlist( javax.resource.spi.ManagedConnection mc ) throws ResourceException {
        ConnectorRuntime.getRuntime().getPoolManager().lazyEnlist( mc );
    }
}
