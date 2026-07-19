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


package com.sun.enterprise.deployment.interfaces;

import com.astra.enterprise.deployment.common.SecurityRoleMapperFactory;

/**
 * 
 * @author Jerome Dochez
 */
public class SecurityRoleMapperFactoryMgr {
    
    //SecurityRoleMapperFactory is a singleton in the VM
    private static SecurityRoleMapperFactory rmFactory;
    
    public static SecurityRoleMapperFactory getFactory() {
        return rmFactory;
    }
    
    public static void registerFactory(SecurityRoleMapperFactory factory) {
        if (rmFactory == null) {
            rmFactory = factory;
        }
    }
}
