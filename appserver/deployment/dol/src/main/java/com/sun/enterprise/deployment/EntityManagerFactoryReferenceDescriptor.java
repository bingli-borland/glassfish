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

import com.sun.enterprise.deployment.types.EntityManagerFactoryReference;
import com.sun.enterprise.deployment.util.DOLUtils;

/**
 * An object representing a component environment reference 
 * to an EntityManagerFactory
 *
*/
public class EntityManagerFactoryReferenceDescriptor extends 
    EnvironmentProperty implements EntityManagerFactoryReference {

    private String unitName = null;
    private BundleDescriptor referringBundle;

    public EntityManagerFactoryReferenceDescriptor(String name, 
                                                   String unitName) {
        super(name, "", "");

        this.unitName = unitName;
    }

    public EntityManagerFactoryReferenceDescriptor() {}

    public void setUnitName(String unitName) {
        
        this.unitName = unitName;
    }

    public String getUnitName() {

        return unitName;

    }

    public String getInjectResourceType() {
        return "javax.persistence.EntityManagerFactory";
    }

    public void setInjectResourceType(String resourceType) {
    }

    public void setReferringBundleDescriptor(BundleDescriptor referringBundle)
    {
	this.referringBundle = referringBundle;
    }
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    @Override
    public boolean equals(Object other) {
        return super.equals(other);
    }

    public BundleDescriptor getReferringBundleDescriptor()
    {
	return referringBundle;
    }    
    
    public boolean isConflict(EntityManagerFactoryReferenceDescriptor other) {
        return (getName().equals(other.getName())) &&
            (!DOLUtils.equals(getUnitName(), other.getUnitName())
            || isConflictResourceGroup(other));
    }
}

