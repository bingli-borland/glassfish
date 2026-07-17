/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.security.auth.digest.api;

import java.security.spec.AlgorithmParameterSpec;

/**
 * Interface representing  nested DigestAlgorithm parameter values
 * @author K.Venugopal@sun.com
 */
public interface NestedDigestAlgoParam extends DigestAlgorithmParameter{
    /**
     * @returns array of parameter values. 
     */
    public AlgorithmParameterSpec[] getNestedParams();
}
