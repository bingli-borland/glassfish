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
 * ComponentVisitor.java
 *
 * Created on January 31, 2002, 11:29 AM
 */

package com.sun.enterprise.deployment.util;

import com.sun.enterprise.deployment.*;
import com.sun.enterprise.deployment.types.EjbReference;
import com.sun.enterprise.deployment.types.MessageDestinationReferencer;
import com.astra.enterprise.deployment.common.DescriptorVisitor;

/**
 * This class defines the protocol for visiting J2EE Component DOL  
 * related classes 
 *
 * @author  Jerome Dochez
 * @version 
 */
public interface ComponentVisitor extends DescriptorVisitor {

    /**
     * visits a J2EE component bundle descriptor.
     */
    public void accept(BundleDescriptor bundleDesc);
}

