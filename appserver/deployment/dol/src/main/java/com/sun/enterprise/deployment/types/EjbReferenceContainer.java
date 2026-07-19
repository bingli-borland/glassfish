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

import java.util.Set;

/**
 * This interface defines the behaviour of a J2EE component containaing ejb
 * references
 *
 * @author Jerome Dochez
 * @version 
 */
public interface EjbReferenceContainer {

    /**
     * Add a reference to an ejb.
     * 
     * @param the ejb reference
     */
    public void addEjbReferenceDescriptor(EjbReference ejbReference);
    
    /**
     * Looks up an ejb reference with the given name. Throws an IllegalArgumentException
     * if it is not found.
     *
     * @param the name of the ejb-reference
     */
    public EjbReference getEjbReference(String name);
    
    /**
     * Return the set of references to ejbs that I have.
     */
    public Set getEjbReferenceDescriptors();
}

