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


package com.sun.enterprise.security.integration;

import java.security.CodeSource;
import java.security.PermissionCollection;
import java.security.Permission;


public interface DDPermissionsLoader {

    public static final String SET_EE_POLICY = "createPolicy.eepermissions";  
    
    /**
     * Pass the declared permission collection from the module handler to the classloader
     * @param declaredPc  the declared permission collection obtained from permissions.xml file 
     * throws AccessControlException if caller has no privilege 
     */
    void addDeclaredPermissions(PermissionCollection declaredPc 
            ) throws SecurityException;

    
    /**
     * Pass the EE permission to the classloader
     * @param eePc EE permissions
     * throws AccessControlException if caller has no privilege
     */
    void addEEPermissions(PermissionCollection eePc) throws SecurityException;
    
    
}
