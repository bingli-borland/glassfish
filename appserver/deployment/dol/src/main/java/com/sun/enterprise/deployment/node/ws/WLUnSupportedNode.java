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


package com.sun.enterprise.deployment.node.ws;

import com.astra.enterprise.deployment.common.Descriptor;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.util.DOLUtils;
import org.w3c.dom.Node;

/**
 * This class represents nodes that are not supported.
 * Basically it consumes all sub nodes of the unsupported node and ignores them.
 *
 * @author Rama Pulavarthi
 */
public class WLUnSupportedNode extends DeploymentDescriptorNode {
    private final XMLElement tag;

    public WLUnSupportedNode(XMLElement tag) {
        this.tag = tag;
    }

    @Override
    protected XMLElement getXMLRootTag() {
        return tag;
    }

    @Override
    public void setElementValue(XMLElement element, String value) {
        DOLUtils.getDefaultLogger().warning("Unsupported configuration " + element.getQName() + " in weblogic-webservices.xml");
    }

    public Node writeDescriptor(Node parent, String nodeName,
                                Descriptor descriptor) {
        // This node does not preserve the original node information
        // TODO, Fix to write it back.
        return parent;
    }

    @Override
    public Object getDescriptor() {
        return null;
    }

    @Override
    public void addDescriptor(Object descriptor) {
        
    }
}
