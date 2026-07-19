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

import com.sun.enterprise.security.auth.digest.api.Key;
import com.sun.enterprise.security.auth.digest.api.DigestAlgorithmParameter;

/**
 *
 *  @author K.Venugopal@sun.com
 */
public class KeyDigestAlgoParamImpl implements DigestAlgorithmParameter, Key {

    private String userName;
    private String realmName;
    private String algorithm = null;
    private String name = "A1";
    private static byte[] delimeter = ":".getBytes();

    public KeyDigestAlgoParamImpl(String user, String realm) {
        this.userName = user;
        this.realmName = realm;
    }

    public KeyDigestAlgoParamImpl(String algorithm, String user, String realm) {
        this.userName = user;
        this.realmName = realm;
        this.algorithm = algorithm;
    }

    public String getUsername() {
        return userName;
    }

    public String getRealmName() {
        return realmName;
    }

    public byte[] getValue() {
        throw new UnsupportedOperationException();
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public byte[] getDelimiter() {
        return delimeter;
    }

    public String getName() {
        return name;
    }
}
