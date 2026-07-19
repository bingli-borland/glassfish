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


import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.MethodNode;
import com.sun.enterprise.deployment.node.XMLElement;
import com.astra.enterprise.ejb.deployment.EjbTagNames;
import com.astra.enterprise.ejb.deployment.descriptor.ConcurrentMethodDescriptor;
import com.astra.enterprise.ejb.deployment.descriptor.TimeoutValueDescriptor;
import org.w3c.dom.Node;

public class ConcurrentMethodNode extends DeploymentDescriptorNode<ConcurrentMethodDescriptor> {

    private static final String WRITE_LOCK = "Write";

    private ConcurrentMethodDescriptor descriptor = null;

    public ConcurrentMethodNode() {
        super();

        registerElementHandler(new XMLElement(EjbTagNames.METHOD), MethodNode.class,
                "setConcurrentMethod");
        registerElementHandler(new XMLElement(EjbTagNames.CONCURRENT_ACCESS_TIMEOUT),
                TimeoutValueNode.class, "setAccessTimeout");

    }

    @Override
    public ConcurrentMethodDescriptor getDescriptor() {
        if (descriptor == null) descriptor = new ConcurrentMethodDescriptor();
        return descriptor;
    }

    @Override
    public void setElementValue(XMLElement element, String value) {
        if (EjbTagNames.CONCURRENT_LOCK.equals(element.getQName())) {
            descriptor.setWriteLock(value.equals(WRITE_LOCK));
        } else {
            super.setElementValue(element, value);
        }
    }

    @Override
    public Node writeDescriptor(Node parent, String nodeName, ConcurrentMethodDescriptor desc) {
        Node concurrentNode = super.writeDescriptor(parent, nodeName, descriptor);

        MethodNode methodNode = new MethodNode();

        methodNode.writeJavaMethodDescriptor(concurrentNode, EjbTagNames.METHOD,
                desc.getConcurrentMethod());

        if( desc.hasLockMetadata() ) {
            String lockType = desc.isWriteLocked() ? "Write" : "Read";
            appendTextChild(concurrentNode, EjbTagNames.CONCURRENT_LOCK, lockType);
        }

        if( desc.hasAccessTimeout() ) {
            TimeoutValueNode timeoutValueNode = new TimeoutValueNode();
            TimeoutValueDescriptor timeoutDesc = new TimeoutValueDescriptor();
            timeoutDesc.setValue(desc.getAccessTimeoutValue());
            timeoutDesc.setUnit(desc.getAccessTimeoutUnit());
            timeoutValueNode.writeDescriptor(concurrentNode, EjbTagNames.CONCURRENT_ACCESS_TIMEOUT,
                timeoutDesc);
        }

        return concurrentNode;
     }

}
