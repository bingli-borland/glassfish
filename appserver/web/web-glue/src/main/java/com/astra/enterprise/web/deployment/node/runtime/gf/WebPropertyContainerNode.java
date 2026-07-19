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


package com.astra.enterprise.web.deployment.node.runtime.gf;

import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.node.runtime.RuntimeDescriptorNode;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import com.astra.enterprise.web.deployment.runtime.WebPropertyContainer;

/**
* superclass node for WebProperty container 
*
* @author Jerome Dochez
*/
public class WebPropertyContainerNode extends RuntimeDescriptorNode {

    /**
     * Initialize the child handlers
     */
    public WebPropertyContainerNode() {
	
        registerElementHandler(new XMLElement(RuntimeTagNames.PROPERTY), 
                               WebPropertyNode.class, "addWebProperty");		       
    }

    protected WebPropertyContainer descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public WebPropertyContainer getDescriptor() {
        if (descriptor==null) {
            descriptor = new WebPropertyContainer();
        }
        return descriptor;
    }
}
