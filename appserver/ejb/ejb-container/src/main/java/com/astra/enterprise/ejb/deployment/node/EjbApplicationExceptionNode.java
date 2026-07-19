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
import com.astra.enterprise.ejb.deployment.descriptor.EjbApplicationExceptionInfo;
import org.w3c.dom.Node;

public class EjbApplicationExceptionNode extends DeploymentDescriptorNode<EjbApplicationExceptionInfo> {

    private EjbApplicationExceptionInfo eaeInfo;

    public EjbApplicationExceptionNode() {
       super();
    }

    @Override
    public EjbApplicationExceptionInfo getDescriptor() {
        if (eaeInfo == null) eaeInfo = new EjbApplicationExceptionInfo();
        return eaeInfo;
    }

    @Override
    protected Map getDispatchTable() {
        // no need to be synchronized for now
        Map table = super.getDispatchTable();
        table.put(EjbTagNames.APP_EXCEPTION_CLASS, "setExceptionClassName");
        table.put(EjbTagNames.APP_EXCEPTION_ROLLBACK, "setRollback");
        table.put(EjbTagNames.APP_EXCEPTION_INHERITED, "setInherited");
        return table;
    }

    @Override
    public Node writeDescriptor(Node parent, String nodeName, 
                                EjbApplicationExceptionInfo descriptor) {
        Node appExceptionNode = appendChild(parent, nodeName);
        appendTextChild(appExceptionNode, EjbTagNames.APP_EXCEPTION_CLASS,
                        descriptor.getExceptionClassName());
        appendTextChild(appExceptionNode, EjbTagNames.APP_EXCEPTION_ROLLBACK,
                        Boolean.toString(descriptor.getRollback()));
        appendTextChild(appExceptionNode, EjbTagNames.APP_EXCEPTION_INHERITED,
                        Boolean.toString(descriptor.getInherited()));
        return appExceptionNode;
    }
}
