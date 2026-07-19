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

import com.sun.enterprise.deployment.MethodPermission;
import com.sun.enterprise.deployment.MethodPermissionDescriptor;
import com.sun.enterprise.deployment.node.DeploymentDescriptorNode;
import com.sun.enterprise.deployment.node.MethodNode;
import com.sun.enterprise.deployment.node.XMLElement;
import com.astra.enterprise.ejb.deployment.EjbTagNames;

/**
 * This class is responsible for handling the exclude-list DD tag
 *
 * @author  Jeromeochez
 * @version 
 */
public class ExcludeListNode extends DeploymentDescriptorNode<MethodPermissionDescriptor> {

    private MethodPermissionDescriptor descriptor;

    public ExcludeListNode() {
       registerElementHandler(new XMLElement(EjbTagNames.METHOD), 
                                                            MethodNode.class, "addMethod");
    }

    @Override
    public MethodPermissionDescriptor getDescriptor() {
        if (descriptor==null) {
            descriptor = new MethodPermissionDescriptor();
            descriptor.addMethodPermission(MethodPermission.getExcludedMethodPermission());
        }
        return descriptor;
    }
}
