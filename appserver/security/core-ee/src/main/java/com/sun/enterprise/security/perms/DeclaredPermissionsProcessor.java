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


package com.sun.enterprise.security.perms;

import java.security.PermissionCollection;
import java.net.MalformedURLException;

import com.astra.enterprise.api.deployment.DeploymentContext;

public class DeclaredPermissionsProcessor extends PermissionsProcessor {

    private PermissionCollection orginalDeclaredPc;
    private PermissionCollection declaredPc;
    
    public DeclaredPermissionsProcessor(SMGlobalPolicyUtil.CommponentType type, 
            DeploymentContext dc, PermissionCollection declPc)  throws SecurityException {
        super(type, dc);
        orginalDeclaredPc = declPc;
        convertPathDeclaredPerms();
    }

    /**
     * get the declared permissions which have the file path adjusted for the right module
     * @return  adjusted declared permissions
     */
    public PermissionCollection getAdjustedDeclaredPermissions() {
        return declaredPc;
    }
    
    //conver the path for permissions
    private void convertPathDeclaredPerms() throws SecurityException {
        
        //revise the filepermission's path
        try {
            declaredPc = 
                processPermisssonsForPath(orginalDeclaredPc, context);
        } catch (MalformedURLException e) {
            throw new SecurityException(e);
        }

    }
}
