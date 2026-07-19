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


package com.sun.enterprise.deployment.node;

import java.util.HashMap;
import java.util.Map;

import com.sun.enterprise.deployment.xml.DeclaredPermissionsTagNames;
import com.sun.enterprise.deployment.PermissionItemDescriptor;

public class PermissionItemNode extends DeploymentDescriptorNode {


    private Map<String, String> dispatchTable;

    private PermissionItemDescriptor pemItemDes;
    
    
    public PermissionItemNode() {

        if (handlers != null) handlers.clear();
        initDispatchTable();
    }
    
    
    
    private void initDispatchTable() {
        assert(dispatchTable == null);

        Map<String, String> table = new HashMap<String, String>();
        table.put(DeclaredPermissionsTagNames.PERM_CLASS_NAME, "setPermissionClassName");
        table.put(DeclaredPermissionsTagNames.PERM_TARGET_NAME, "setTargetName");
        table.put(DeclaredPermissionsTagNames.PERM_ACTIONS, "setActions");
        this.dispatchTable = table;        
    }
    
    
    @Override
    public PermissionItemDescriptor getDescriptor() {
        if (pemItemDes == null)
            pemItemDes = new PermissionItemDescriptor();
            
        return pemItemDes;
    }
    
    @Override
    protected Map getDispatchTable() {
        return dispatchTable;
    }

}
