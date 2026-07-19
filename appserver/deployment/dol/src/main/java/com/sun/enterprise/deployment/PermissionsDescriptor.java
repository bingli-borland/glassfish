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


package com.sun.enterprise.deployment;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.Permissions;

import com.astra.enterprise.api.deployment.archive.ArchiveType;
import com.astra.enterprise.deployment.common.RootDeploymentDescriptor;
import com.sun.enterprise.security.integration.PermissionCreator;

public class PermissionsDescriptor extends RootDeploymentDescriptor {

    private RootDeploymentDescriptor parent;
    
    private PermissionCollection declaredPerms;
    
    
    public PermissionsDescriptor() {
        
    }
    
    public RootDeploymentDescriptor getParent() {
        return parent;
    }

    public void setParent(RootDeploymentDescriptor parent) {
        this.parent = parent;
    }

    
    @Override
    public String getModuleID() {
        throw new RuntimeException();
    }

    @Override
    public String getDefaultSpecVersion() {
        
        return "7";
    }

    @Override
    public boolean isEmpty() {
        return declaredPerms != null &&
                declaredPerms.elements().hasMoreElements();
    }

    @Override
    public ArchiveType getModuleType() {
        throw new RuntimeException();
    }

    @Override
    public ClassLoader getClassLoader() {
        if (parent == null)
            return null;
        return parent.getClassLoader();
    }

    @Override
    public boolean isApplication() {

        return false;
    }

    
    public void addPermissionItemdescriptor(PermissionItemDescriptor permItem) {
        permItem.setParent(this);
        addPermission(permItem);
    }
    
    public PermissionCollection getDeclaredPermissions() {
        return declaredPerms;
    }
    
    private void addPermission(PermissionItemDescriptor permItem)  {
        if (permItem == null)
            return;
        
        String classname = permItem.getPermissionClassName();
        String target = permItem.getTargetName();
        String actions = permItem.getActions();
        
        try {
            Permission pm = PermissionCreator.getInstance(classname, target, actions);
            
            if (pm != null) {
                if(declaredPerms == null)
                    declaredPerms = new Permissions();
                this.declaredPerms.add(pm);
            }
        } catch (ClassNotFoundException e) {
            throw new SecurityException(e);
        } catch (NoSuchMethodException e) {
            throw new SecurityException(e);
        } catch (InstantiationException e) {
            throw new SecurityException(e);
        } catch (IllegalAccessException e) {
            throw new SecurityException(e);
        } catch (InvocationTargetException e) {
            throw new SecurityException(e);
        }
    }

}
