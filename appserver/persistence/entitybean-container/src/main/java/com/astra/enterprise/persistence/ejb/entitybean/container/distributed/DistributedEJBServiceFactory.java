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

public class DistributedEJBServiceFactory
    implements DistributedEJBService 
{

    private static DistributedEJBService distributedEJBService 
            = new DistributedEJBServiceFactory();

    private static DistributedReadOnlyBeanService _distributedReadOnlyBeanService
            = new DistributedReadOnlyBeanServiceImpl();

    public static DistributedEJBService getDistributedEJBService() {
        return distributedEJBService;
    }

    public DistributedReadOnlyBeanService getDistributedReadOnlyBeanService() {
        return _distributedReadOnlyBeanService;
    }

} //DistributedEJBServiceFactory.java

