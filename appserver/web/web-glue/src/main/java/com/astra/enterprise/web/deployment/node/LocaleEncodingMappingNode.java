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

import com.sun.enterprise.deployment.LocaleEncodingMappingDescriptor;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.astra.enterprise.web.deployment.xml.WebTagNames;
import org.w3c.dom.Node;

import java.util.Map;

/**
 */
public class LocaleEncodingMappingNode extends DeploymentDescriptorNode<LocaleEncodingMappingDescriptor> {

    protected LocaleEncodingMappingDescriptor descriptor = null;

    /**
     * @return the descriptor instance to associate with this XMLNode
     */
    @Override
    public LocaleEncodingMappingDescriptor getDescriptor() {
        if (descriptor==null) {
            descriptor = new LocaleEncodingMappingDescriptor();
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
        table.put(WebTagNames.LOCALE, "setLocale");
        table.put(WebTagNames.ENCODING, "setEncoding");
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
    public Node writeDescriptor(Node parent, String nodeName, LocaleEncodingMappingDescriptor descriptor) {    
        Node envEntryNode = super.writeDescriptor(parent, nodeName, descriptor);
        appendTextChild(envEntryNode, WebTagNames.LOCALE, descriptor.getLocale());
        appendTextChild(envEntryNode, WebTagNames.ENCODING, descriptor.getEncoding());        
        return envEntryNode;
    }
}
