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


package com.sun.enterprise.deployment.io;

import com.astra.enterprise.deployment.common.Descriptor;

import com.sun.enterprise.deployment.node.PermissionsNode;
import com.sun.enterprise.deployment.node.RootXMLNode;

public class PermissionsDeploymentDescriptorFile extends
        DeploymentDescriptorFile {

    @Override
    public String getDeploymentDescriptorPath() {

        return "META-INF/permissions.xml";
    }

    @Override
    public RootXMLNode getRootXMLNode(Descriptor descriptor) {

        return new PermissionsNode();

    }

}
