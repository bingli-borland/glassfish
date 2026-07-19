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


package com.sun.enterprise.deployment.node;

import java.util.List;

/**
 * This interface defines all the protocol associated with a root node
 * of an XML file. 
 *
 * @author  Jerome Dochez
 * @version 
 */
public interface RootXMLNode<T>  extends XMLNode<T> {
    
    /** 
     * @return the DOCTYPE that should be written to the XML file
     */
    public String getDocType();
    
    /**
     * set the DOCTYPE as read in the input XML File
     * @param docType doctype for the xml
     */
    public void setDocType(String docType);
    
    /**
     * @return the SystemID of the XML file
     */
    public String getSystemID();

    /**
     * @return the list of SystemID of the XML schema supported
     */
    public List<String> getSystemIDs();
    
    /** 
     * @return the default spec version level this node complies to
     */
    public String getSpecVersion();    
    
}

