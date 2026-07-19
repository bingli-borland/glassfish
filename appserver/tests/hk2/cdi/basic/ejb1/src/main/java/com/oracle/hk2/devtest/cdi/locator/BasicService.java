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


package com.oracle.hk2.devtest.cdi.locator;

import javax.enterprise.inject.spi.BeanManager;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * This service will be created with HK2 but will
 * have the CDI BeanManager injected into it
 * 
 * @author jwells
 *
 */
@Singleton
public class BasicService {
    @Inject
    private BeanManager beanManager;
    
    /**
     * This method returns true if the BeanManager was injected.  This service
     * is created with HK2 but still has the CDI created object injected into
     * it
     * 
     * @return true if this HK2 created service was injected with a CDI bean
     */
    public boolean gotInjectedWithBeanManager() {
        return (beanManager != null);
    }

}
