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
 * RuntimeNameValuePairNode.java
 *
 * Created on March 13, 2003, 1:26 PM
 */

package com.sun.enterprise.deployment.node.runtime.common;

import com.sun.enterprise.deployment.NameValuePairDescriptor;
import com.sun.enterprise.deployment.node.NameValuePairNode;

/**
 *
 * @author  Jerome Dochez
 */
public class RuntimeNameValuePairNode extends NameValuePairNode{
    
    NameValuePairDescriptor descriptor = null;
   /**
    * @return the descriptor instance to associate with this XMLNode
    */    
    public Object getDescriptor() {
        if (descriptor==null) {
            descriptor = new NameValuePairDescriptor();
        } 
        return descriptor;
    }
}
