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

import com.sun.enterprise.security.auth.digest.api.DigestAlgorithmParameter;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;

/**
 * This Factory provides DigestParameterGenerator instances to generate 
 * DigestAlgorithmParameter objects from Http and Sip servlet requests. 
 *
 * @author K.Venugopal@sun.com
 */
public abstract class DigestParameterGenerator {

    public static final String HTTP_DIGEST="HttpDigest";
    public static final String SIP_DIGEST="SIPDigest";
    public DigestParameterGenerator() {
    }

    //TODO: Ability to return implementations through services mechanism.
    public static DigestParameterGenerator getInstance(String algorithm) {
        if (HTTP_DIGEST.equals(algorithm)) {
            return new HttpDigestParamGenerator();
        }
        return new HttpDigestParamGenerator();
    }
    
    public abstract DigestAlgorithmParameter[] generateParameters(AlgorithmParameterSpec value)throws InvalidAlgorithmParameterException;
}
