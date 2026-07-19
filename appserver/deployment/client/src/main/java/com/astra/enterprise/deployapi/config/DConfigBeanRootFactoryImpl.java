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


package com.astra.enterprise.deployapi.config;

import javax.enterprise.deploy.spi.DConfigBeanRoot;
import javax.enterprise.deploy.shared.ModuleType;

/**
 * This factory class is responsible for creating DConfigBeanRoot instances
 *
 * @author Jerome Dochez
 */
public class DConfigBeanRootFactoryImpl {
    
    /** Creates a new instance of DConfigBeanRootFactory */
    private DConfigBeanRootFactoryImpl() {
    }
  
    /**
     * @return the right DConfigBeanRoot implementation depending on the 
     * passed module type
     * 
     * @param the module type 
     * @return the correspondind DConfigBeanRoot instance
     */
    public static DConfigBeanRoot getDConfigBeanRootForType(ModuleType moduleType) {
        if (moduleType==null) {
            return null;
        } 
        return null;
    }
}

