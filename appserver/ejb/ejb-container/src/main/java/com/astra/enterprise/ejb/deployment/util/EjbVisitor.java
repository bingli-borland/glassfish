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


/*
 * EjbVisitor.java
 *
 * Created on January 31, 2002, 11:28 AM
 */

package com.astra.enterprise.ejb.deployment.util;

import com.astra.enterprise.ejb.deployment.descriptor.EjbDescriptor;

import com.sun.enterprise.deployment.util.ComponentVisitor;


/**
 * This class is responsible for visiting DOL ejb related descriptors
 * 
 * @author  Jerome Dochez
 * @version 
 */
public interface EjbVisitor extends ComponentVisitor {
    
    /**
     * visits an ejb descriptor
     * @param ejb descriptor
     */
    public void accept(EjbDescriptor ejb);
    
}

