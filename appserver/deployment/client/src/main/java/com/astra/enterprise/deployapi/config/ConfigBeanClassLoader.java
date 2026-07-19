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


/*
 * ConfigBeanClassLoader.java
 *
 * Created on August 27, 2002, 3:31 PM
 */

package com.astra.enterprise.deployapi.config;

import javax.enterprise.deploy.model.DeployableObject;

/**
 *
 * @author  dochez
 */
public class ConfigBeanClassLoader extends ClassLoader {
    
    DeployableObject deployableObject;
    
    /** Creates a new instance of ConfigBeanClassLoader */
    public ConfigBeanClassLoader(DeployableObject deployableObject) {
        this.deployableObject = deployableObject;
    }
    
    public Class findClass(String name) {
        return deployableObject.getClassFromScope(name);
    }
    
}
