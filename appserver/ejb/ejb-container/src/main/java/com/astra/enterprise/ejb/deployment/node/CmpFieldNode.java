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


package com.astra.enterprise.ejb.deployment.node;

import java.util.Map;

import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.astra.enterprise.ejb.deployment.EjbTagNames;
import com.astra.enterprise.ejb.deployment.descriptor.FieldDescriptor;
import org.w3c.dom.Node;

/**
 * This node is responsible for handling all sub-element of cmp-field tag
 *
 * @author  Jerome Dochez
 * @version 
 */
public class CmpFieldNode extends DeploymentDescriptorNode<FieldDescriptor> {

    private FieldDescriptor fieldDescriptor;

    @Override
    public FieldDescriptor getDescriptor() {
        if (fieldDescriptor == null) fieldDescriptor = new FieldDescriptor();
        return fieldDescriptor;
    }

    @Override
    protected Map getDispatchTable() {    
        Map table = super.getDispatchTable();
        table.put(EjbTagNames.FIELD_NAME, "setName");
        return table;
    }

    @Override
    public Node writeDescriptor(Node parent, String nodeName, FieldDescriptor descriptor) {
        Node cmpField = appendChild(parent, nodeName);
        writeLocalizedDescriptions(cmpField, descriptor);
        appendTextChild(cmpField, EjbTagNames.FIELD_NAME, descriptor.getName());
        return cmpField;
    }
}
