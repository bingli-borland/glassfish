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

import java.util.Map;

import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.DescriptorFactory;
import com.sun.enterprise.deployment.node.XMLElement;
import com.astra.enterprise.web.deployment.descriptor.OrderingOrderingDescriptor;
import com.astra.enterprise.web.deployment.xml.WebTagNames;
import org.w3c.dom.Node;
import org.xml.sax.Attributes;

/**
 * This node is responsible for handling the ordering-ordering xml tree.
 * This is for "before" and "after" element.
 *
 * @author  Shing Wai Chan
 * @version 
 */
public class OrderingOrderingNode extends DeploymentDescriptorNode<OrderingOrderingDescriptor> {
       
    protected OrderingOrderingDescriptor descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public OrderingOrderingDescriptor getDescriptor() {
        if (descriptor==null) {
            descriptor = new OrderingOrderingDescriptor();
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
        table.put(WebTagNames.COMMON_NAME, "addName");
        return table;
    }

    /**
     * SAX Parser API implementation, we don't really care for now.
     */
    @Override
    public void startElement(XMLElement element, Attributes attributes) {
        super.startElement(element, attributes);

        if (WebTagNames.OTHERS.equals(element.getQName())) {
            descriptor.addOthers();
        }
    }

    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node in the DOM tree 
     * @param node name for the root element of this xml fragment      
     * @param the descriptor to write
     * @return the DOM tree top node
     */
    @Override
    public Node writeDescriptor(Node parent, String nodeName, OrderingOrderingDescriptor descriptor) {
        Node myNode = appendChild(parent, nodeName);
        for (String name : descriptor.getNames()) {
            appendTextChild(myNode, WebTagNames.COMMON_NAME, name);
        }
        if (descriptor.containsOthers()) {
            appendChild(myNode, WebTagNames.OTHERS);
        }
        return myNode;
    }
}
