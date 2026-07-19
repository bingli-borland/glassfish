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
 * An instance of DistributedReadOnlyBeanNotifier is used to notify other server 
 *  instances to refresh a ReadOnly Bean. An instance of 
 *  ReadOnlyBeanRefreshEventHandler is used to handle requests received from
 *  other server instances.
 *  
 *  @author Mahesh Kannan
 *  @see ReadOnlyBeanRefreshEventHandler
 */
public interface DistributedReadOnlyBeanNotifier {

    /**
     * This is called by the container after it has called refresh
     * 
     * @param ejbID the ejbID that uniquely identifies the container
     * @param pk The primary key of the bean(s) that is to be refreshed
     */
    public void notifyRefresh(long ejbID, byte[] pk);

    /**
     * This is called by the container after it has called refresh
     * 
     * @param ejbID the ejbID that uniquely identifies the container
     * @param pk The primary key of the bean(s) that is to be refreshed
     */
    public void notifyRefreshAll(long ejbID);

}
