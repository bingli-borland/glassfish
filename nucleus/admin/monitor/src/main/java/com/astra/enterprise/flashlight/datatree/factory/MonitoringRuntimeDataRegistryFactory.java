/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.astra.enterprise.flashlight.datatree.factory;

import com.astra.enterprise.flashlight.MonitoringRuntimeDataRegistry;
import com.astra.enterprise.flashlight.impl.MonitoringRuntimeDataRegistryImpl;

/**
 * To be used in the non GlassFish context - more so for testing purposes. 
 * In GlassFish an @Inject should be used.
 * 
 * @author Harpreet Singh
 */
public class MonitoringRuntimeDataRegistryFactory {
    
    public static MonitoringRuntimeDataRegistry getInstance (){
    
        return new MonitoringRuntimeDataRegistryImpl ();
    }

}
