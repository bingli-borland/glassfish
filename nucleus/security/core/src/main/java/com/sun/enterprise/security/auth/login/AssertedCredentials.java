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


package com.sun.enterprise.security.auth.login;

/**
 *
 * @author K.Venugopal@sun.com
 */

public class AssertedCredentials {

    private String realmName = "";
    private String userName = "";
    private Object info = null;
    
    public AssertedCredentials(String realmName,String userName) {
        this.realmName = realmName;
        this.userName = userName;
    }
    
    public AssertedCredentials(String realmName,String userName,Object info) {
        this.realmName = realmName;
        this.userName = userName;
        this.info = info;
    }
    
    public String getRealmName(){
        return realmName;
    }
    
    public String getUserName(){
        return userName;
    }
    
    public Object getInfo(){
        return info;
    }
}
