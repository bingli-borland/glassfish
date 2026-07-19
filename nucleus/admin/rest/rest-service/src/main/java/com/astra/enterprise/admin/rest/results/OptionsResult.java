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


package com.astra.enterprise.admin.rest.results;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import com.astra.enterprise.admin.rest.provider.MethodMetaData;

/**
 * Response information object. Returned on call to OPTIONS method.
 * Information used by provider to generate the appropriate output.
 *
 * @author Rajeshwar Patil
 */
public class OptionsResult extends Result {

    /**
     * Default Constructor
     */
    public OptionsResult() {
        this(null);
    }


    public OptionsResult(String name) {
        __name = name;
        __metaData = new HashMap<String, MethodMetaData>();
    }


    /**
     * Returns meta-data object for the given method
     */
    public MethodMetaData getMethodMetaData(String method) {
        return __metaData.get(method);
    }


    /**
     * Adds meta-data object for the given method
     */
    public MethodMetaData putMethodMetaData(String method, MethodMetaData methodMetaData) {
        return __metaData.put(method, methodMetaData);
    }

    /**
     * Returns no of method meta-data available.
     * Should be equal to the number of methods on resource.
     */
    public int size() {
        return __metaData.size();
    }

    /**
     * Returns set of method names for which meta-data is available.
     */
    public Set<String> methods() {
        return __metaData.keySet();
    }

    Map<String, MethodMetaData> __metaData;
}
