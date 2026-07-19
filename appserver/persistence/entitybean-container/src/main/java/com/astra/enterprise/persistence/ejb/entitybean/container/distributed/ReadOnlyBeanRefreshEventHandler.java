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


package com.astra.enterprise.persistence.ejb.entitybean.container.distributed;

/**
 * ReadOnlyBeanRefreshEventHandler defines the methods that can be used to 
 *  implement a distributed ReadOnly beans. An instance of 
 *  ReadOnlyBeanRefreshEventHandler is used to handle requests received from
 *  other server instances. An instance of  DistributedReadOnlyBeanNotifier is used to
 *  notify other server instances.
 *  
 * @author Mahesh Kannan
 * @see DistributedReadOnlyBeanService
 */
public interface ReadOnlyBeanRefreshEventHandler {

    /**
     * Called from DistributedReadOnlyBeanServiceImpl before de-serializing
     *  the bean's pk
     * @return the application class loader
     */
    public ClassLoader getClassLoader();
    
    /**
     * Called from DistributedReadOnlyBeanServiceImpl when a refresh message
     *  arrives at this instance
     * @param pk the primary key that needs to be refreshed
     */
    public void handleRefreshRequest(Object pk);
    
    /**
     * Called from DistributedReadOnlyBeanServiceImpl when a refreshAll message
     *  arrives at this instance
     */
    public void handleRefreshAllRequest();
    
}
