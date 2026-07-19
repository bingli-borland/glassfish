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


package com.sun.enterprise.deployment.node.connector;

import com.sun.enterprise.deployment.ConnectorDescriptor;
import com.sun.enterprise.deployment.LicenseDescriptor;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.xml.ConnectorTagNames;
import org.w3c.dom.Node;

import java.util.Map;


/**
 * This node is responsible for handling license subtree.
 *
 */
public class LicenseNode extends DeploymentDescriptorNode {
    
    /**
     * all sub-implementation of this class can use a dispatch table to 
     * map xml element to method name on the descriptor class for 
     * setting the element value. 
     *  
     * @return the map with the element name as a key, the setter method 
     * as a value
     */    
    protected Map getDispatchTable() {    
        Map table = super.getDispatchTable();
        table.put(ConnectorTagNames.LICENSE_REQUIRED, "setLicenseRequired");
	return table;
    }   

    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node for the DOM tree
     * @param the descriptor to write
     * @return the DOM tree top node
     */    
    public Node writeDescriptor(Node parent, ConnectorDescriptor descriptor) {
        LicenseDescriptor licenseDesc = descriptor.getLicenseDescriptor();
        if (licenseDesc != null) {
            Node licenseNode = appendChild(parent, 
                ConnectorTagNames.LICENSE); 
            writeLocalizedDescriptions(licenseNode, licenseDesc);        
            appendTextChild(licenseNode, ConnectorTagNames.LICENSE_REQUIRED, 
                licenseDesc.getLicenseRequiredValue());  
        }
        return parent;
    }
}
