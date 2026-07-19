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


package com.astra.enterprise.web.deployment.node;

import com.sun.enterprise.deployment.EnvironmentProperty;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.astra.enterprise.web.deployment.xml.WebTagNames;
import org.w3c.dom.Node;

import java.util.Map;

/**
 * This node is responsible for handling init-param and context-param xml subtree.
 *
 * @author  Jerome Dochez
 * @version 
 */
public class InitParamNode extends DeploymentDescriptorNode<EnvironmentProperty> {

    protected EnvironmentProperty descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public EnvironmentProperty getDescriptor() {
        if (descriptor==null) {
            descriptor = new EnvironmentProperty();
        }
        return descriptor;
    }

    /**
     * all sub-implementation of this class can use a dispatch table to map xml element to
     * method name on the descriptor class for setting the element value. 
     *  
     * @return the map with the element name as a key, the setter method as a value
     */
    @Override
    protected Map<String, String> getDispatchTable() {    
        Map<String, String> table = super.getDispatchTable();
        table.put(WebTagNames.PARAM_NAME, "setName");
        table.put(WebTagNames.PARAM_VALUE, "setValue");                
        return table;
    }
    
    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node in the DOM tree 
     * @param nodeName node name for the root element of this xml fragment
     * @param descriptor the descriptor to write
     * @return the DOM tree top node
     */
    @Override
    public Node writeDescriptor(Node parent, String nodeName, EnvironmentProperty descriptor) {       
        Node myNode = appendChild(parent, nodeName);
        
        writeLocalizedDescriptions(myNode, descriptor);        
        appendTextChild(myNode, WebTagNames.PARAM_NAME, descriptor.getName());
        appendTextChild(myNode, WebTagNames.PARAM_VALUE, descriptor.getValue());
        return myNode;
    }
}
