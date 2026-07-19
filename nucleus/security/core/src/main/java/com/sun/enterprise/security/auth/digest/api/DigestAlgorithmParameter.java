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


package com.sun.enterprise.security.auth.digest.api;

import java.security.spec.AlgorithmParameterSpec;

/**
 * Interface to Digest algorithm parameters 
 * @author K.Venugopal@sun.com
 */
public interface DigestAlgorithmParameter extends AlgorithmParameterSpec {
    /**
     * @returns the delimiter to be used while performing digest calculation, null otherwise.
     *
     */
     public byte[] getDelimiter(); 
     /**
      * 
      * @returns the parameter value. 
      */
     public byte[] getValue() ;
     /**
      * @returns the digest algorithm to be used.eg: MD5,MD5-sess etc..
      *  
      */
     public String getAlgorithm();    
     /**
      * @returns the name of the parameter, null if no name is present.
      */
     public String getName();
}
