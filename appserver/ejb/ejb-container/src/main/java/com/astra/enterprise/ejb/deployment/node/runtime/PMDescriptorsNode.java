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


package com.astra.enterprise.ejb.deployment.node.runtime;

import java.util.Iterator;
import java.util.Vector;

import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.node.runtime.RuntimeDescriptorNode;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import com.astra.enterprise.ejb.deployment.descriptor.EjbBundleDescriptorImpl;
import com.astra.enterprise.ejb.deployment.descriptor.runtime.IASPersistenceManagerDescriptor;
import com.astra.enterprise.ejb.deployment.descriptor.runtime.PersistenceManagerInUse;
import org.w3c.dom.Node;

/**
 * This node handles the pm-descriptors runtime xml element
 *
 * @author  Jerome Dochez
 * @version 
 */

public class PMDescriptorsNode extends RuntimeDescriptorNode {

    public PMDescriptorsNode() {
        registerElementHandler(new XMLElement(RuntimeTagNames.PM_DESCRIPTOR), 
                               PMDescriptorNode.class, "addPersistenceManager");
        registerElementHandler(new XMLElement(RuntimeTagNames.PM_INUSE), 
                               PMInUseNode.class, "setPersistenceManagerInUse");        
    }

    /**
     * write the descriptor class to a DOM tree and return it
     *
     * @param parent node for the DOM tree
     * @param node name 
     * @param the descriptor to write
     * @return the DOM tree top node
     */    
    public Node writeDescriptor(Node parent, String nodeName, EjbBundleDescriptorImpl descriptor) {
		
	Node pms = null;
	Vector pmDescriptors = descriptor.getPersistenceManagers();
	if (pmDescriptors!=null && !pmDescriptors.isEmpty()) {
            pms = super.writeDescriptor(parent, nodeName, descriptor);
            PMDescriptorNode pmNode = new PMDescriptorNode();
            
            for (Iterator pmIterator = pmDescriptors.iterator();pmIterator.hasNext();) {
                IASPersistenceManagerDescriptor pmDescriptor = (IASPersistenceManagerDescriptor) pmIterator.next();
                pmNode.writeDescriptor(pms, RuntimeTagNames.PM_DESCRIPTOR, pmDescriptor);
            }
            PersistenceManagerInUse inUse = descriptor.getPersistenceManagerInUse();
            if (inUse!=null) {
		PMInUseNode inUseNode = new PMInUseNode();
		inUseNode.writeDescriptor(pms, RuntimeTagNames.PM_INUSE, inUse);
            }
        }
	return pms;
    }
}
