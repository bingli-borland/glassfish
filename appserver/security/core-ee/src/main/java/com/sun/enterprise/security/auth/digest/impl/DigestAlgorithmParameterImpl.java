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




/**
 * Implementation class for Digest algorithm parameters. 
 * @author K.Venugopal@sun.com
 */

public class DigestAlgorithmParameterImpl implements  com.sun.enterprise.security.auth.digest.api.DigestAlgorithmParameter {
    
    private static byte[] delimeter = ":".getBytes();
    private String algorithm = "";
    private byte[] data = null;          
    private String name = "";

    public DigestAlgorithmParameterImpl(String name,byte[] data) {        
        this.data = data;
        this.name = name;
    }
    
    public DigestAlgorithmParameterImpl(String name,byte[] data,byte delimiter) {        
        this.data = data;
        this.delimeter = delimeter;
        this.name = name;
    }
    
    
    public DigestAlgorithmParameterImpl(String name,String algorithm, byte[] data) {
        this.algorithm = algorithm;
        this.data = data;
        this.name = name;
    }
    
    public DigestAlgorithmParameterImpl(String name,String algorithm, byte[] data,byte [] delimiter) {
        this.algorithm = algorithm;
        this.data = data;
        this.delimeter = delimeter;
        this.name = name;
    }
    
    public String getAlgorithm() {
        return this.algorithm;
    }
    
    public  byte[] getValue() {
        return data;
    }    
   
    public byte[] getDelimiter() {
        return delimeter;
    }

    public String getName() {
        return this.name;
    }
}
