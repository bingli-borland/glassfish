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

import java.util.HashMap;
import java.util.Map;

import com.sun.enterprise.deployment.node.runtime.RuntimeDescriptorNode;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import com.astra.enterprise.ejb.deployment.descriptor.runtime.IASPersistenceManagerDescriptor;
import org.w3c.dom.Node;

/**
 * This node handles the pm-descriptor runtime xml element
 *
 * @author  Jerome Dochez
 * @version 
 */

public class PMDescriptorNode extends RuntimeDescriptorNode<IASPersistenceManagerDescriptor> {

    private IASPersistenceManagerDescriptor descriptor;

    @Override
    public IASPersistenceManagerDescriptor getDescriptor() {
        if (descriptor == null) {
            descriptor = new IASPersistenceManagerDescriptor();
        }
        return descriptor;
    }

    @Override
    protected Map getDispatchTable() {    
        Map table = new HashMap();
        table.put(RuntimeTagNames.PM_IDENTIFIER, "setPersistenceManagerIdentifier");
        table.put(RuntimeTagNames.PM_VERSION, "setPersistenceManagerVersion");
        table.put(RuntimeTagNames.PM_CONFIG, "setPersistenceManagerConfig");
        table.put(RuntimeTagNames.PM_CLASS_GENERATOR, "setPersistenceManagerClassGenerator");
        table.put(RuntimeTagNames.PM_MAPPING_FACTORY, "setPersistenceManagerMappingFactory");
        return table;
    }

    @Override
    public Node writeDescriptor(Node parent, String nodeName, IASPersistenceManagerDescriptor descriptor) {
	Node pd = super.writeDescriptor(parent, nodeName, descriptor);
	appendTextChild(pd, RuntimeTagNames.PM_IDENTIFIER, descriptor.getPersistenceManagerIdentifier());
	appendTextChild(pd, RuntimeTagNames.PM_VERSION, descriptor.getPersistenceManagerVersion());
	appendTextChild(pd, RuntimeTagNames.PM_CONFIG, descriptor.getPersistenceManagerConfig());
	appendTextChild(pd, RuntimeTagNames.PM_CLASS_GENERATOR, descriptor.getPersistenceManagerClassGenerator());
	appendTextChild(pd, RuntimeTagNames.PM_MAPPING_FACTORY, descriptor.getPersistenceManagerMappingFactory());
        return pd;
    }
}
