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


package com.sun.enterprise.security.deployment;


import com.astra.enterprise.deployment.common.Descriptor;

/**
 * This class encapsulates the xmltags: description and security-permission-spec
 * @ Sheetal Vartak
 */
public class SecurityPermission extends Descriptor {

    private String permissionSpec;

    public SecurityPermission(){}

    public SecurityPermission(String description,String permissionSpec ){
        super.setDescription(description);
       	this.permissionSpec = permissionSpec;
    }

    /** get permission
     */
    public String getPermission(){
        return(permissionSpec);
    }

    /** set permission
     */
    public void setPermission(String permissionSpec){
        this.permissionSpec=permissionSpec;
    }

}	
