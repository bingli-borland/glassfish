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


package com.sun.enterprise.deployment.node.runtime;

import com.sun.enterprise.deployment.ResourcePrincipal;
import com.sun.enterprise.deployment.ResourceReferenceDescriptor;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import org.w3c.dom.Node;

/**
 * This node handles the runtime deployment descriptor tag 
 * default-resource-principal
 *
 * @author  Jerome Dochez
 * @version 
 */
public class DefaultResourcePrincipalNode extends DeploymentDescriptorNode {

    private String name = null;
    private String passwd = null;

   /**
    * @return the descriptor instance to associate with this XMLNode
    */    
    public Object getDescriptor() {
        return null;
    }
    
    /**
     * receives notification of the value for a particular tag
     * 
     * @param element the xml element
     * @param value it's associated value
     */
    public void setElementValue(XMLElement element, String value) {
        if (RuntimeTagNames.NAME.equals(element.getQName())) {
            name = value;
        } else  if (RuntimeTagNames.PASSWORD.equals(element.getQName())) {
            passwd = value;
        } else super.setElementValue(element, value);
    }
    
    /**
     * notification of the end of XML parsing for this node
     */
    public void postParsing() {   
        if (getParentNode().getDescriptor() instanceof ResourceReferenceDescriptor) {
            ((ResourceReferenceDescriptor) getParentNode().getDescriptor()).setResourcePrincipal(new ResourcePrincipal(name, passwd));
        } else {
            getParentNode().addDescriptor(new ResourcePrincipal(name, passwd));
        }
    }

    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node for the DOM tree
     * @param node name for the descriptor
     * @param the descriptor to write
     * @return the DOM tree top node
     */    
    public Node writeDescriptor(Node parent, String nodeName, ResourcePrincipal rpDescriptor) {     
        Node principalNode = super.writeDescriptor(parent, nodeName, null);
        appendTextChild(principalNode, RuntimeTagNames.NAME, rpDescriptor.getName());
	appendTextChild(principalNode, RuntimeTagNames.PASSWORD, rpDescriptor.getPassword()); 
        return principalNode;
    }    
}
