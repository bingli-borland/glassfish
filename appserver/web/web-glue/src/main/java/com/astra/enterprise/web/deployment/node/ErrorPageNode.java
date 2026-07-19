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

import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.astra.enterprise.web.deployment.descriptor.ErrorPageDescriptor;
import com.astra.enterprise.web.deployment.xml.WebTagNames;
import org.w3c.dom.Node;

import java.util.Map;

/**
 * This node handles the error-page xml tag
 *
 * @author  Jerome Dochez
 * @version 
 */
public class ErrorPageNode extends DeploymentDescriptorNode<ErrorPageDescriptor> {

    protected ErrorPageDescriptor descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public ErrorPageDescriptor getDescriptor() {
        if (descriptor==null) {
            descriptor = new ErrorPageDescriptor();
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
        table.put(WebTagNames.ERROR_CODE, "setErrorSignifierAsString");
        table.put(WebTagNames.EXCEPTION_TYPE, "setExceptionType");
        table.put(WebTagNames.LOCATION, "setLocation");        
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
    public Node writeDescriptor(Node parent, String nodeName, ErrorPageDescriptor descriptor) {       
        Node myNode = appendChild(parent, nodeName);    
        String exceptionType = descriptor.getExceptionType();
        if (exceptionType!=null && exceptionType.length()!=0) {
            appendTextChild(myNode, WebTagNames.EXCEPTION_TYPE, exceptionType);
        } else {
            String errorSignifier = descriptor.getErrorSignifierAsString();
            if (errorSignifier != null) {
                appendTextChild(myNode, WebTagNames.ERROR_CODE, errorSignifier);
            }
        }
        appendTextChild(myNode, WebTagNames.LOCATION, descriptor.getLocation());
        return myNode;
    }
}
