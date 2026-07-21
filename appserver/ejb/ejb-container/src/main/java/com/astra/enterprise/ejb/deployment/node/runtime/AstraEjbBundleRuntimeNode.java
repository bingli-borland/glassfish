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


package com.astra.enterprise.ejb.deployment.node.runtime;

import java.util.Map;

import com.sun.enterprise.deployment.node.XMLElement;
import com.sun.enterprise.deployment.xml.DTDRegistry;
import com.sun.enterprise.deployment.xml.RuntimeTagNames;
import com.astra.enterprise.ejb.deployment.descriptor.EjbBundleDescriptorImpl;


/**
 * This node is responsible for handling all runtime information for 
 * ejb.
 */
public class AstraEjbBundleRuntimeNode extends EjbBundleRuntimeNode {

    public AstraEjbBundleRuntimeNode(EjbBundleDescriptorImpl descriptor) {
        super(descriptor);
    }

    public AstraEjbBundleRuntimeNode() {
        super(null);
    }

    @Override
    protected XMLElement getXMLRootTag() {
        return new XMLElement(RuntimeTagNames.Astra_EJB_RUNTIME_TAG);
    }

    @Override
    public String getDocType() {
        return DTDRegistry.GF_EJBJAR_311_DTD_PUBLIC_ID;
    }

    @Override
    public String getSystemID() {
        return DTDRegistry.GF_EJBJAR_311_DTD_SYSTEM_ID;
    }

   /**
    * register this node as a root node capable of loading entire DD files
    * 
    * @param publicIDToDTD is a mapping between xml Public-ID to DTD 
    * @return the doctype tag name
    */
   public static String registerBundle(Map publicIDToDTD) {    
       publicIDToDTD.put(DTDRegistry.GF_EJBJAR_311_DTD_PUBLIC_ID, DTDRegistry.GF_EJBJAR_311_DTD_SYSTEM_ID);
       return RuntimeTagNames.Astra_EJB_RUNTIME_TAG;       
   }
}
