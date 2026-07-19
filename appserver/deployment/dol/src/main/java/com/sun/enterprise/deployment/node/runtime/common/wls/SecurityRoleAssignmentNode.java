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


package com.sun.enterprise.deployment.node.runtime.common.wls;

import com.sun.enterprise.deployment.WebBundleDescriptor;
import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.node.runtime.RuntimeDescriptorNode;
import com.sun.enterprise.deployment.runtime.common.wls.SecurityRoleAssignment;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;

import com.astra.enterprise.deployment.common.Descriptor;
import org.w3c.dom.Node;

import java.util.List;

/**
 * This node handles all the role mapping information for weblogic-application.xml
 *
 * @author  Sudarsan Sridhar
 * @version 
 */
public class SecurityRoleAssignmentNode extends RuntimeDescriptorNode {

    public SecurityRoleAssignmentNode() {
    }

    @Override
    protected SecurityRoleAssignment createDescriptor() {
        return new SecurityRoleAssignment();
    }

    
    /**
     * receives notification of the value for a particular tag
     *                                               
     * @param element the xml element                
     * @param value it's associated value
     */
    public void setElementValue(XMLElement element, String value) {
        SecurityRoleAssignment sra = (SecurityRoleAssignment) getDescriptor();
        if (RuntimeTagNames.ROLE_NAME.equals(element.getQName())) {
            sra.setRoleName(value);
        } else if (RuntimeTagNames.PRINCIPAL_NAME.equals(element.getQName())) {
            sra.addPrincipalName(value);
        } else if (RuntimeTagNames.EXTERNALLY_DEFINED.equals(element.getQName())) {
            sra.setExternallyDefined();
        } else {
            super.setElementValue(element, value);
        }
    }

    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node for the DOM tree
     * @param node name 
     * @param the descriptor to write
     * @return the DOM tree top node
     */
    public Node writeDescriptor(Node parent, String nodeName, SecurityRoleAssignment descriptor) {
        Node roleMapping = appendChild(parent, nodeName);

        //role-name
        appendTextChild(roleMapping, RuntimeTagNames.ROLE_NAME, descriptor.getRoleName());

        //externally-defined
        if (descriptor.isExternallyDefined()){
            appendChild(roleMapping, RuntimeTagNames.EXTERNALLY_DEFINED);
        }

        //principal-name+
        List<String> principals = descriptor.getPrincipalNames();
        for (int i = 0; i < principals.size(); i++) {
            appendTextChild(roleMapping, RuntimeTagNames.PRINCIPAL_NAME, principals.get(i));
        }
        return roleMapping;
    }

    /**
     * write all occurrences of the descriptor corresponding to the current
     * node from the parent descriptor to an JAXP DOM node and return it
     *
     * This API will be invoked by the parent node when the parent node
     * writes out a mix of statically and dynamically registered sub nodes.
     *
     * This method should be overriden by the sub classes if it
     * needs to be called by the parent node.
     *
     * @param parent node in the DOM tree
     * @param nodeName the name of the node
     * @param parentDesc parent descriptor of the descriptor to be written
     * @return the JAXP DOM node
     */
    @Override
    public Node writeDescriptors(Node parent, String nodeName, Descriptor parentDesc) {
        if (parentDesc instanceof WebBundleDescriptor) {
            WebBundleDescriptor webBundleDescriptor = (WebBundleDescriptor)parentDesc;
            // security-role-assignment*
            SecurityRoleAssignment[]securityRoleAssignments =
                webBundleDescriptor.getSunDescriptor().getSecurityRoleAssignments();
            for (SecurityRoleAssignment securityRoleAssignment : 
                    securityRoleAssignments) {
                writeDescriptor(parent, nodeName, securityRoleAssignment);
            }
        }
        return parent;
    }

}
