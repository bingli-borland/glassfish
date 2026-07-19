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


package com.sun.enterprise.security.auth.digest.impl;

import com.sun.enterprise.security.auth.digest.api.NestedDigestAlgoParam;
import java.security.spec.AlgorithmParameterSpec;

/**
 *
 * @author K.Venugopal@sun.com
 */
public class NestedDigestAlgoParamImpl implements NestedDigestAlgoParam {

    private byte[] delimeter = ":".getBytes();
    private String algorithm = "";
    private AlgorithmParameterSpec[] params = null;
    private String name = "";

    public NestedDigestAlgoParamImpl(String algorithm, String name,AlgorithmParameterSpec[] values) {
        this.algorithm = algorithm;
        this.params = values;
        this.name = name;
    }

    public NestedDigestAlgoParamImpl(String name,AlgorithmParameterSpec[] values) {
        this.params = values;
        this.name = name;
    }

    public NestedDigestAlgoParamImpl(String algorithm,String name, AlgorithmParameterSpec[] values, byte[] delimiter) {
        this.algorithm = algorithm;
        this.params = values;
        this.delimeter = delimiter;
        this.name = name;
    }

    public NestedDigestAlgoParamImpl(AlgorithmParameterSpec[] values,String name,  byte[] delimiter) {
        this.params = values;
        this.delimeter = delimiter;
        this.name = name;
    }

    public AlgorithmParameterSpec[] getNestedParams() {
        return params;
    }

    public byte[] getDelimiter() {
        return delimeter;
    } 

    public String getAlgorithm() {
        return algorithm;
    }

    public byte[] getValue() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getName() {
        return name;
    }
}
