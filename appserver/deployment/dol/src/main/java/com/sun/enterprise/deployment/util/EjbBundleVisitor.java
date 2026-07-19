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


package com.sun.enterprise.deployment.util;

import com.sun.enterprise.deployment.EjbBundleDescriptor;

/**
 * This class defines a Visitor API for the DOL Ejb bundle related 
 * descriptors. 
 *
 * @author  Jerome Dochez
 * @version 
 */
public interface EjbBundleVisitor extends ComponentVisitor {

    /**
     * visits an ejb bundle descriptor
     * @param bundleDescriptor ejb bundle descriptor
     */
    public void accept(EjbBundleDescriptor bundleDescriptor);    

}

