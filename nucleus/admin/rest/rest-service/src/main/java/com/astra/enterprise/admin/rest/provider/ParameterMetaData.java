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


package com.astra.enterprise.admin.rest.provider;

import java.util.HashMap;
import java.util.Set;

/**
 * Meta-data store for a method parameter. Used to hold meta-data for
 * a message or query parameter of the resource method.
 *
 * @author Rajeshwar Patil
 */
public class ParameterMetaData {

    public ParameterMetaData() {
        __metaData = new HashMap<String, String>();
    }


    public String getAttributeValue(String attributeName) {
        return __metaData.get(attributeName);
    }


    public String putAttribute(String attributeName, String attributeValue) {
        return __metaData.put(attributeName, attributeValue);
    }


    public Set<String> attributes() {
        return __metaData.keySet();
    }


    public boolean isFileParameter() {
        return __isFileParameter;
    }


    public void setIsFileParameter(boolean isFileParameter) {
        __isFileParameter = isFileParameter;
    }


    HashMap<String, String> __metaData;
    boolean __isFileParameter = false;
}
