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


package com.astra.enterprise.web.deployment.node.runtime.gf;

import com.sun.enterprise.deployment.WebBundleDescriptor;
import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import com.sun.enterprise.deployment.xml.DTDRegistry;
import com.astra.enterprise.web.deployment.descriptor.WebBundleDescriptorImpl;

import java.util.List;
import java.util.Map;

/**
 * This node is responsible for handling all runtime information for 
 * web bundle.
 */
public class AstraWebBundleRuntimeNode extends WebBundleRuntimeNode {

    /** Creates new AstraWebBundleRuntimeNode */
    public AstraWebBundleRuntimeNode(WebBundleDescriptorImpl descriptor) {
        super(descriptor);
    }
    
    /** Creates new AstraWebBundleRuntimeNode */
    public AstraWebBundleRuntimeNode() {
        super(null);    
    }
    
    /**
     * @return the XML tag associated with this XMLNode
     */
    @Override
    protected XMLElement getXMLRootTag() {
        return new XMLElement(RuntimeTagNames.Astra_WEB_RUNTIME_TAG);
    }    
    
    /** 
     * @return the DOCTYPE that should be written to the XML file
     */
    @Override
    public String getDocType() {
        return DTDRegistry.GF_WEBAPP_301_DTD_PUBLIC_ID;
    }
    
    /**
     * @return the SystemID of the XML file
     */
    @Override
    public String getSystemID() {
        return DTDRegistry.GF_WEBAPP_301_DTD_SYSTEM_ID;
    }

   /**
    * register this node as a root node capable of loading entire DD files
    * 
    * @param publicIDToDTD is a mapping between xml Public-ID to DTD 
    * @param versionUpgrades The list of upgrades from older versions
    * to the latest schema
    * @return the doctype tag name
    */
    public static String registerBundle(Map<String, String> publicIDToDTD,
                                        Map<String, List<Class>> versionUpgrades) {
       publicIDToDTD.put(DTDRegistry.GF_WEBAPP_301_DTD_PUBLIC_ID, DTDRegistry.GF_WEBAPP_301_DTD_SYSTEM_ID);
       
       return RuntimeTagNames.Astra_WEB_RUNTIME_TAG;       
   }    
}
