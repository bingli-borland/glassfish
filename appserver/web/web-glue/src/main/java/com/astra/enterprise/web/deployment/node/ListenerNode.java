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

import com.sun.enterprise.deployment.node.DisplayableComponentNode;
import com.astra.enterprise.web.deployment.descriptor.AppListenerDescriptorImpl;
import com.astra.enterprise.web.deployment.xml.WebTagNames;
import org.w3c.dom.Node;

import java.util.HashMap;
import java.util.Map;

/**
 * This node handles the web listener xml fragment
 *
 * @author Jerome Dochez
 */
public class ListenerNode extends DisplayableComponentNode<AppListenerDescriptorImpl> {

    protected AppListenerDescriptorImpl descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public AppListenerDescriptorImpl getDescriptor() {
        if (descriptor==null) {
            descriptor = new AppListenerDescriptorImpl();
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
        Map<String, String> table = new HashMap<String, String>();
        table.put(WebTagNames.LISTENER_CLASS, "setListener");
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
    public Node writeDescriptor(Node parent, String nodeName, AppListenerDescriptorImpl descriptor) {       
        Node myNode = appendChild(parent, nodeName);
        writeDisplayableComponentInfo(myNode, descriptor);
        appendTextChild(myNode, WebTagNames.LISTENER_CLASS, descriptor.getListener());
        return myNode;
    }
}
