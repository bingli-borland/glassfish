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

import com.sun.enterprise.deployment.node.runtime.RuntimeDescriptorNode;
import com.astra.enterprise.web.deployment.runtime.CookieProperties;

/**
 * This node is the superclass for all web related runtime nodes
 *
 * @author  Jerome Dochez
 * @version 
 */
public class CookiePropertiesNode extends WebPropertyContainerNode {
    // tag class

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public CookieProperties getDescriptor() {
        if (descriptor==null) {
            descriptor = new CookieProperties();
        }
        return (CookieProperties) descriptor;
    }

}
