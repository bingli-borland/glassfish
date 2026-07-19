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
import com.sun.enterprise.deployment.node.ApplicationNode;
import com.sun.enterprise.deployment.node.RootXMLNode;

/**
 * This class is responsible for handling J2EE applications 
 * DeploymentDescriptor files
 *
 * @author Jerome Dochez
 */
public class ApplicationDeploymentDescriptorFile extends DeploymentDescriptorFile {
    
    public final static String DESC_PATH = "META-INF/application.xml";        
    
    /** Creates a new instance of ApplicationDeploymentDescriptorFile */
    public ApplicationDeploymentDescriptorFile() {
    }
    
    /**
     * @return the location of the DeploymentDescriptor file for a
     * particular type of J2EE Archive
     */
    public String getDeploymentDescriptorPath() {
        return DescriptorConstants.APPLICATION_JAR_ENTRY;        
    }
    
    /**
     * @return a RootXMLNode responsible for handling the deployment
     * descriptors associated with this J2EE module
     *
     * @param the descriptor for which we need the node
     */
    public RootXMLNode getRootXMLNode(Descriptor descriptor) {
        return new ApplicationNode();
    }
    
}
