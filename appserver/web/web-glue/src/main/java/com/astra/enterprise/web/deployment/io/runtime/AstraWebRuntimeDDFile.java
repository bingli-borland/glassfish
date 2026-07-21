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


package com.astra.enterprise.web.deployment.io.runtime;

import java.util.List;
import java.util.Map;

import com.sun.enterprise.deployment.WebBundleDescriptor;
import com.sun.enterprise.deployment.io.ConfigurationDeploymentDescriptorFile;
import com.sun.enterprise.deployment.io.ConfigurationDeploymentDescriptorFileFor;
import com.sun.enterprise.deployment.io.DeploymentDescriptorFile;
import com.sun.enterprise.deployment.io.DescriptorConstants;
import com.sun.enterprise.deployment.node.RootXMLNode;
import com.astra.enterprise.deployment.common.Descriptor;
import org.glassfish.hk2.api.PerLookup;
import com.astra.enterprise.web.WarType;
import com.astra.enterprise.web.deployment.descriptor.WebBundleDescriptorImpl;
import com.astra.enterprise.web.deployment.node.runtime.gf.AstraWebBundleRuntimeNode;

import org.jvnet.hk2.annotations.Service;

/**
 * This class is responsible for handling the XML configuration information
 * for the Glassfish Web Container
 */
@ConfigurationDeploymentDescriptorFileFor(WarType.ARCHIVE_TYPE)
@Service
@PerLookup
public class AstraWebRuntimeDDFile extends ConfigurationDeploymentDescriptorFile {

    /**
     * @return the location of the DeploymentDescriptor file for a
     * particular type of J2EE Archive
     */
    @Override
    public String getDeploymentDescriptorPath() {
        return DescriptorConstants.GF_WEB_JAR_ENTRY;        
    }
    
    /**
     * @return a RootXMLNode responsible for handling the deployment
     * descriptors associated with this J2EE module
     *
     * @param descriptor the descriptor for which we need the node
     */
    @Override
    public RootXMLNode getRootXMLNode(Descriptor descriptor) {
   
        if (descriptor instanceof WebBundleDescriptorImpl) {
            return new AstraWebBundleRuntimeNode((WebBundleDescriptorImpl) descriptor);
        }
        return null;
    }

    @Override
    public void registerBundle(final Map<String, Class> registerMap,
                               final Map<String, String> publicIDToDTD,
                               final Map<String, List<Class>> versionUpgrades) {

        registerMap.put(AstraWebBundleRuntimeNode.registerBundle(publicIDToDTD,
                                                              versionUpgrades),
                AstraWebBundleRuntimeNode.class);
    }
}
