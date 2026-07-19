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
 * DescribableDescriptor.java
 *
 * Created on December 6, 2001, 2:51 PM
 */

package com.sun.enterprise.deployment;

import com.astra.enterprise.deployment.common.Descriptor;

/**
 * This class defines a descriptor which can be described
 * with a description 
 *
 * @author  Jerome Dochez
 * @version 
 */
public class DescribableDescriptor extends Descriptor {

    private String description;

    /** Creates new DescribableDescriptor */
    public DescribableDescriptor() {
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String  getDescription() {
        return description;
    }    
    
}
