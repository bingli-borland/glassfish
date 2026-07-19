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
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.Permissions;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;


public class PermsHolder {


    /**
     * The PermissionCollection for each CodeSource 
     */
    private ConcurrentHashMap<String, PermissionCollection> loaderPC =
        new ConcurrentHashMap<String, PermissionCollection>();

    
    /**
     * EE permissions for  a module
     */
    private PermissionCollection eePermissionCollection = null;

    /**
     * declared permissions in  a module
     */
    private PermissionCollection declaredPermissionCollection = null;

    /**
     * EE restriction list
     */
    private PermissionCollection restrictPermissionCollection = null;

    
    public PermsHolder() {
        
    }

    public PermsHolder(PermissionCollection eePC, 
            PermissionCollection declPC,
            PermissionCollection restrictPC) {
     
        setEEPermissions(eePC);
        setDeclaredPermissions(declPC);
        setRestrictPermissions(restrictPC);
    }

    public void setEEPermissions(PermissionCollection eePc) {        
        eePermissionCollection = eePc;
    }


    public void setDeclaredPermissions(PermissionCollection declaredPc) {        
        declaredPermissionCollection = declaredPc;
    }
    
    public void setRestrictPermissions(PermissionCollection restrictPC) {
        restrictPermissionCollection = restrictPC;
    }
    public PermissionCollection getCachedPerms(CodeSource codesource) {

        if (codesource == null)
            return null;
        
        String codeUrl = codesource.getLocation().toString();
        
        return loaderPC.get(codeUrl);
    }
    
    public PermissionCollection getPermissions(CodeSource codesource, 
            PermissionCollection parentPC ) {

        String codeUrl = codesource.getLocation().toString();
        PermissionCollection cachedPermissons = loaderPC.get(codeUrl);

        if (cachedPermissons != null)
            return cachedPermissons;        
        else 
            cachedPermissons = new Permissions();
        
        PermissionCollection pc = parentPC;

        if (pc != null) {
            Enumeration<Permission> perms =  pc.elements();
            while (perms.hasMoreElements()) {
                Permission p = perms.nextElement();
                cachedPermissons.add(p);
            }
        }
        
            
        if (declaredPermissionCollection != null) {
            Enumeration<Permission> dperms =  this.declaredPermissionCollection.elements();
            while (dperms.hasMoreElements()) {
                Permission p = dperms.nextElement();
                cachedPermissons.add(p);
            }
        }
        
        if (eePermissionCollection != null) {
            Enumeration<Permission> eeperms =  eePermissionCollection.elements();
            while (eeperms.hasMoreElements()) {
                Permission p = eeperms.nextElement();
                cachedPermissons.add(p);
            }
            
        }
 
        PermissionCollection tmpPc = loaderPC.putIfAbsent(codeUrl, cachedPermissons);                
        if (tmpPc != null) {
            cachedPermissons = tmpPc;
        }

        return cachedPermissons;
        
    }
}
