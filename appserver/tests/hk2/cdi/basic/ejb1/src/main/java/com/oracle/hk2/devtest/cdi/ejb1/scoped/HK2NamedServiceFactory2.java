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

import javax.inject.Named;

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;

/**
 * @author jwells
 *
 */
@Service
public class HK2NamedServiceFactory2 implements Factory<HK2NamedService> {
    public final static String NAME = "Alice";

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#provide()
     */
    @Override
    @Named(NAME)
    public HK2NamedService provide() {
        return new HK2NamedService() {

            @Override
            public String getName() {
                return NAME;
            }
            
        };
    }

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#dispose(java.lang.Object)
     */
    @Override
    public void dispose(HK2NamedService instance) {
        // TODO Auto-generated method stub

    }

}
