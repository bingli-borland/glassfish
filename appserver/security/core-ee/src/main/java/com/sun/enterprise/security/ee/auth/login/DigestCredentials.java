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


package com.sun.enterprise.security.ee.auth.login;
import com.sun.enterprise.security.auth.digest.api.DigestAlgorithmParameter;

/**
 *
 * @author K.Venugopal@sun.com
 */
public class DigestCredentials {

    private String realmName = "";
    private String username = "";
    private DigestAlgorithmParameter [] params = null;    

    public DigestCredentials(String realmName, String username,DigestAlgorithmParameter [] params) {
        this.realmName = realmName;
        this.username = username;        
        this.params = params;
    }

    public String getRealmName() {
        return this.realmName;
    }

    public String getUserName() {
        return this.username;
    }

    public DigestAlgorithmParameter [] getParameters(){
        return params;
    }
}
