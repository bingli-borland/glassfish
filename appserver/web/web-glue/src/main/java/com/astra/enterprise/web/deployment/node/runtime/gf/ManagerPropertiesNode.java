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
import com.astra.enterprise.web.deployment.runtime.ManagerProperties;

/**
 * This node is the superclass for all web related runtime nodes
 *
 * @version 
 */
public class ManagerPropertiesNode extends RuntimeDescriptorNode {

    /**
     * Initialize the child handlers
     */
    public ManagerPropertiesNode() {

        registerElementHandler(new XMLElement(RuntimeTagNames.PROPERTY),
                WebPropertyNode.class, "addWebProperty");
    }

    protected ManagerProperties descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public ManagerProperties getDescriptor() {
        if (descriptor==null) {
            descriptor = new ManagerProperties();
        }
        return descriptor;
    }
}
