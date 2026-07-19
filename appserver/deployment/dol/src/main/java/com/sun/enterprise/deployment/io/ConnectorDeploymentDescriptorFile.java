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
import com.sun.enterprise.deployment.node.RootXMLNode;
import com.sun.enterprise.deployment.node.connector.ConnectorNode;


/**
 * This class is responsible for handling JCA DeploymentDescriptor files
 *
 * @author Jerome Dochez
 */
public class ConnectorDeploymentDescriptorFile extends DeploymentDescriptorFile {
    
    public final static String DESC_PATH = "META-INF/ra.xml";            
    
    public final static String VERSION_10 = "1.0";
    public final static String VERSION_15 = "1.5";
    public final static String VERSION_16 = "1.6";

    /** Creates a new instance of ConnectorDeploymentDescriptorFile */
    public ConnectorDeploymentDescriptorFile() {
    }
    
    /**
     * @return the location of the DeploymentDescriptor file for a
     * particular type of J2EE Archive
     */
    public String getDeploymentDescriptorPath() {
        return DESC_PATH;        
    }
    
    /**
     * @return a RootXMLNode responsible for handling the deployment
     * descriptors associated with this J2EE module
     *
     * @param the descriptor for which we need the node
     */
    public RootXMLNode getRootXMLNode(Descriptor descriptor) {
	
	return new ConnectorNode();  
    }
    
}
