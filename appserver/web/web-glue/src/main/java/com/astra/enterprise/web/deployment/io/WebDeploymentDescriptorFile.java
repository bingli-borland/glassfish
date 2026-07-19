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


package com.astra.enterprise.web.deployment.io;

import com.sun.enterprise.deployment.WebBundleDescriptor;
import com.sun.enterprise.deployment.io.DeploymentDescriptorFile;
import com.sun.enterprise.deployment.io.DescriptorConstants;
import com.sun.enterprise.deployment.node.RootXMLNode;
import com.astra.enterprise.web.deployment.descriptor.WebBundleDescriptorImpl;
import com.astra.enterprise.web.deployment.node.WebBundleNode;

/**
 * This class is responsible for handling Web DeploymentDescriptor files
 *
 * @author Jerome Dochez
 */
public class WebDeploymentDescriptorFile extends DeploymentDescriptorFile<WebBundleDescriptorImpl> {

    /**
     * @return the location of the DeploymentDescriptor file for a
     * particular type of J2EE Archive
     */
    @Override
    public String getDeploymentDescriptorPath() {
        return DescriptorConstants.WEB_JAR_ENTRY;        
    }
    
    /**
     * @return a RootXMLNode responsible for handling the deployment
     * descriptors associated with this J2EE module
     *
     * @param descriptor descriptor for which we need the node
     */
    @Override
    public RootXMLNode<WebBundleDescriptorImpl> getRootXMLNode(WebBundleDescriptorImpl descriptor) {
        return new WebBundleNode();
    }

    
}
