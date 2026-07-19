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

import com.astra.enterprise.deployment.common.Descriptor;


public class PermissionItemDescriptor extends Descriptor {
    
    private String permClassName;
    private String targetName;
    private String actions;
    
    private boolean statingPermIetmRead;

    private PermissionsDescriptor parent;
    
    
    public PermissionItemDescriptor() {
        
    }
    
    public PermissionsDescriptor getParent() {
        return parent;
    }

    protected void setParent(PermissionsDescriptor parent) {
        assert(this.parent==null);
        this.parent = parent;
    }

    
    public String getPermissionClassName () {
        return permClassName;
    }
    
    public void setPermissionClassName (String permClassName) {
        this.permClassName = permClassName;
    }
    
    
    public String getTargetName() {
        return targetName;
    }
    
    public void setTargetName(String targetName) {
        
        this.targetName = targetName;
    }

    
    public String getActions() {
        return this.actions;
    }
    
    public void setActions(String actions) {
        this.actions = actions;
    }
}
