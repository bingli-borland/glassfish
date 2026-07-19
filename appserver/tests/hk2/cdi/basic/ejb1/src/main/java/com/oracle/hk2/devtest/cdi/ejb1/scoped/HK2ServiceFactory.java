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


package com.oracle.hk2.devtest.cdi.ejb1.scoped;

import javax.inject.Singleton;

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;

/**
 * This is an HK2 factory for an HK2Service.  A Factory is used
 * for the HK2Service so that we can FORCE HK2Service to NOT
 * be a recognizable bean to CDI
 * 
 * @author jwells
 *
 */
@Service @Singleton
public class HK2ServiceFactory implements Factory<HK2Service> {

    @Override
    @CustomScope
    public HK2Service provide() {
        return new HK2ServiceImpl(HK2Service.RETURN_VALUE);
    }

    @Override
    public void dispose(HK2Service instance) {
        
    }

}
