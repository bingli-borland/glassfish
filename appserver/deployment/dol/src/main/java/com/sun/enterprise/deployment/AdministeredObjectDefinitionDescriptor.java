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

import com.sun.enterprise.deployment.util.DOLUtils;

import static com.astra.enterprise.deployment.common.JavaEEResourceType.*;

/**
 * @author Dapeng Hu
 */

public class AdministeredObjectDefinitionDescriptor extends AbstractConnectorResourceDescriptor {

    private static final long serialVersionUID = -892751088457716458L;
    // the <description> element will be processed by base class
    private String interfaceName;
    private String className;
    
    public AdministeredObjectDefinitionDescriptor() {
        super();
        setResourceType(AODD);
    }
    
    public String getInterfaceName() {
        return interfaceName;
    }

    public void setInterfaceName(String interfaceName) {
        this.interfaceName = interfaceName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void addAdministeredObjectPropertyDescriptor(ResourcePropertyDescriptor propertyDescriptor){
        getProperties().put(propertyDescriptor.getName(), propertyDescriptor.getValue());
    }

    public boolean isConflict(AdministeredObjectDefinitionDescriptor other) {
        return (getName().equals(other.getName())) &&
            !(
                DOLUtils.equals(getInterfaceName(), other.getInterfaceName()) &&
                DOLUtils.equals(getClassName(), other.getClassName()) &&
                DOLUtils.equals(getResourceAdapter(), other.getResourceAdapter()) &&
                getProperties().equals(other.getProperties())
            );
    }

}
