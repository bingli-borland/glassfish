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

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Meta-data store for resource method. Holds meta-data for message
 *  and query paramters of the method.
 *
 * @author Rajeshwar Patil
 */
public class MethodMetaData {

    public MethodMetaData() {
        __parameterMetaData = new TreeMap<String, ParameterMetaData>();
    }


    public ParameterMetaData getParameterMetaData(String parameter) {
        return __parameterMetaData.get(parameter);
    }


    public ParameterMetaData putParameterMetaData(String parameter,
            ParameterMetaData parameterMetaData) {
        return __parameterMetaData.put(parameter, parameterMetaData);
    }


    public ParameterMetaData removeParamMetaData(String param) {
        return __parameterMetaData.remove(param);
    }


    public int sizeParameterMetaData() {
        return __parameterMetaData.size();
    }


    public Set<String> parameters() {
        return __parameterMetaData.keySet();
    }


    public boolean isFileUploadOperation() {
        return __isFileUploadOperation;
    }


    public void setIsFileUploadOperation(boolean isFileUploadOperation) {
        __isFileUploadOperation = isFileUploadOperation;
    }


    Map<String, ParameterMetaData> __parameterMetaData;
    boolean __isFileUploadOperation = false;
}
