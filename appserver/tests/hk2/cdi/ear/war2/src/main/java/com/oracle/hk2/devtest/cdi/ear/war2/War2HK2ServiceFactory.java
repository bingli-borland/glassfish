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


package com.oracle.hk2.devtest.cdi.ear.war2;

import org.glassfish.hk2.api.Factory;
import org.jvnet.hk2.annotations.Service;

import com.oracle.hk2.devtest.cdi.ear.lib1.HK2Service;

/**
 * @author jwells
 *
 */
@Service
public class War2HK2ServiceFactory implements Factory<War2HK2Service> {

    @Override
    public War2HK2Service provide() {
        return new War2HK2Service() {

            @Override
            public String getComponentName() {
                return HK2Service.WAR2;
            }
            
        } ;
    }

    @Override
    public void dispose(War2HK2Service instance) {
        
    }

}
