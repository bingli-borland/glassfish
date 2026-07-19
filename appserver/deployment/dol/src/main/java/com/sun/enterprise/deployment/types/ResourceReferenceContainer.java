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


package com.sun.enterprise.deployment.types;

import com.sun.enterprise.deployment.ResourceReferenceDescriptor;

import java.util.Set;

/**
 * This class defines the behaviour of a descriptor containing resource references
 *
 * @author  Jerome Dochez
 * @version 
 */
public interface ResourceReferenceContainer {

    /** 
     * Add a resource reference to the J2EEE component
     * 
     * @param the reference descriptor to add
     */
    public void addResourceReferenceDescriptor(ResourceReferenceDescriptor ejbReference);
    
    /**
     * Looks up a reference to a resource by its name (getName()). Throws an IllegalArgumentException
     * if no such descriptor is found.
     *
     * @param the name of the resource reference
     */
    public ResourceReferenceDescriptor getResourceReferenceByName(String name);
    
    /**
    * Return the set of references to resources that I have.
    */
    public Set getResourceReferenceDescriptors();    
}

