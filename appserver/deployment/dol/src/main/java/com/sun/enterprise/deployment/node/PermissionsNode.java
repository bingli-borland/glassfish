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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.sun.enterprise.deployment.xml.DeclaredPermissionsTagNames;
import com.sun.enterprise.deployment.PermissionItemDescriptor;
import com.sun.enterprise.deployment.PermissionsDescriptor;

public class PermissionsNode extends AbstractBundleNode {

    public final static String SCHEMA_ID = "permissions_7.xsd";
    public final static String SPEC_VERSION = "7";
    
    private final static List<String> systemIDs = initSystemIDs();
    
    // The XML tag associated with this Node
    public final static XMLElement ROOT_ELEMENT = new XMLElement(
            DeclaredPermissionsTagNames.PERMS_ROOT);
    
    private final static List<String> initSystemIDs() {
        
        List<String> systemIDs = new ArrayList<String>();
        systemIDs.add(SCHEMA_ID);
        return Collections.unmodifiableList(systemIDs);
    }
    
    private PermissionsDescriptor permDescriptor;
    
    
    public PermissionsNode() {
        if (handlers != null) handlers.clear();

        permDescriptor = new PermissionsDescriptor();
        
        registerElementHandler(
                new XMLElement(DeclaredPermissionsTagNames.PERM_ITEM),
                PermissionItemNode.class);
        
        SaxParserHandler.registerBundleNode(this, 
                DeclaredPermissionsTagNames.PERMS_ROOT);
    }
    
    
    public PermissionsNode(PermissionsDescriptor permDescriptor) {
        this();
        this.permDescriptor = permDescriptor;
    }
    
    
    @Override
    public PermissionsDescriptor getDescriptor() {
        return permDescriptor;
    }
    
    
    
    @Override
    public String registerBundle(Map<String, String> publicIDToSystemIDMapping) {
        
        return ROOT_ELEMENT.getQName();
    }

    @Override
    public Map<String, Class> registerRuntimeBundle(
            Map<String, String> publicIDToSystemIDMapping,
            final Map<String, List<Class>> versionUpgrades) {
        
        return Collections.EMPTY_MAP;
    }

    @Override
    public String getDocType() {

        return null;
    }

    @Override
    public String getSystemID() {
        return SCHEMA_ID;
    }

    @Override
    public List getSystemIDs() {
        return systemIDs;
    }

    @Override
    public String getSpecVersion() {
        return SPEC_VERSION;
    }

    protected XMLElement getXMLRootTag() {
        return ROOT_ELEMENT;
    }

    @Override
    public void addDescriptor(Object descriptor) {

        if (descriptor instanceof PermissionItemDescriptor) {
            final PermissionItemDescriptor pid =
                PermissionItemDescriptor.class.cast(descriptor);
            this.getDescriptor().addPermissionItemdescriptor(pid);
        }
    }
}
