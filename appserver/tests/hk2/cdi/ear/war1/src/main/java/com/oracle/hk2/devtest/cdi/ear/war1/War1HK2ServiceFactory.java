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


package com.oracle.hk2.devtest.cdi.ear.war1;

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;

import com.oracle.hk2.devtest.cdi.ear.lib1.HK2Service;

/**
 * @author jwells
 *
 */
@Service
public class War1HK2ServiceFactory implements Factory<War1HK2Service> {

    @Override
    public War1HK2Service provide() {
        return new War1HK2Service() {

            @Override
            public String getComponentName() {
                return HK2Service.WAR1;
            }
            
        } ;
    }

    @Override
    public void dispose(War1HK2Service instance) {
        // TODO Auto-generated method stub
        
    }

}
