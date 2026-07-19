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


package com.astra.enterprise.security.deployment.node.runtime.common;

import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.node.runtime.RuntimeDescriptorNode;
import com.sun.enterprise.deployment.runtime.common.WLSecurityRoleAssignment;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import org.w3c.dom.Node;

import java.util.List;

/**
 * This node handles all the role mapping information for weblogic-application.xml
 *
 * @author  Sudarsan Sridhar
 * @version 
 */
public class WLSecurityRoleAssignmentNode extends RuntimeDescriptorNode {

    public WLSecurityRoleAssignmentNode() {
    }

    /**
     * receives notification of the value for a particular tag
     *                                               
     * @param element the xml element                
     * @param value it's associated value
     */
    public void setElementValue(XMLElement element, String value) {
        WLSecurityRoleAssignment sra = (WLSecurityRoleAssignment) getDescriptor();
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
    public Node writeDescriptor(Node parent, String nodeName, WLSecurityRoleAssignment descriptor) {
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
}
