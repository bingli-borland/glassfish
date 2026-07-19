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
import org.glassfish.hk2.api.PerLookup;
import org.jvnet.hk2.annotations.Service;

/**
 * There are two factories producing this type, both with different names
 * 
 * @author jwells
 *
 */
@Service
public class HK2NamedServiceFactory implements Factory<HK2NamedService> {
    public final static String NAMED_SERVICE_NAME = "rumplestiltskin";

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#provide()
     */
    @Override
    @Named(NAMED_SERVICE_NAME) @PerLookup
    public HK2NamedService provide() {
        return new HK2NamedService() {

            @Override
            public String getName() {
                return NAMED_SERVICE_NAME;
            }
            
        };
    }

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#dispose(java.lang.Object)
     */
    @Override
    public void dispose(HK2NamedService instance) {
        // Do nothing

    }

}
