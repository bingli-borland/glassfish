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


package com.oracle.hk2.devtest.cdi.ear.ejb2;

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;

import com.oracle.hk2.devtest.cdi.ear.lib1.HK2Service;

/**
 * @author jwells
 *
 */
@Service
public class Ejb2HK2ServiceFactory implements Factory<Ejb2HK2Service> {

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#provide()
     */
    @Override
    public Ejb2HK2Service provide() {
        return new Ejb2HK2Service() {

            @Override
            public String getComponentName() {
                return HK2Service.EJB2;
            }
            
        } ;
    }

    /* (non-Javadoc)
     * @see org.glassfish.hk2.api.Factory#dispose(java.lang.Object)
     */
    @Override
    public void dispose(Ejb2HK2Service instance) {

    }

}
