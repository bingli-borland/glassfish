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
import com.astra.enterprise.ejb.deployment.descriptor.runtime.PersistenceManagerInUse;
import org.w3c.dom.Node;

/**
 * This node handles the pm-inuse runtime xml element
 *
 * @author  Jerome Dochez
 * @version 
 */

public class PMInUseNode extends RuntimeDescriptorNode<PersistenceManagerInUse> {

    private PersistenceManagerInUse descriptor;

    @Override
    public PersistenceManagerInUse getDescriptor() {
        if (descriptor == null) descriptor = new PersistenceManagerInUse();
        return descriptor;
    }

    @Override
    protected Map getDispatchTable() {
        Map table = new HashMap();
        table.put(RuntimeTagNames.PM_IDENTIFIER, "set_pm_identifier");
        table.put(RuntimeTagNames.PM_VERSION, "set_pm_version");
        return table;
    }


    @Override
    public Node writeDescriptor(Node parent, String nodeName, PersistenceManagerInUse descriptor) {
        Node pmInUse = super.writeDescriptor(parent, nodeName, descriptor);
        appendTextChild(pmInUse, RuntimeTagNames.PM_IDENTIFIER, descriptor.get_pm_identifier());
        appendTextChild(pmInUse, RuntimeTagNames.PM_VERSION, descriptor.get_pm_version());
        return pmInUse;
    }
}
