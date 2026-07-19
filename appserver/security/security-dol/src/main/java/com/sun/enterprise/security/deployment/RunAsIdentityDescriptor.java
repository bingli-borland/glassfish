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
 * This class encapsulates information in the runAs-specified-identity
 * XML element as well as the runtime principal to be used.
 *
 * @author Sanjeev Krishnan
 */ 

public final class RunAsIdentityDescriptor extends Descriptor {

    private String roleName="";
    private String principal="";

    public RunAsIdentityDescriptor() 
    {}

    public RunAsIdentityDescriptor(String description) 
    {
	super("no name", description);
    }

    public void setRoleName(String roleName)
    {
	this.roleName = roleName;
    }

    public String getRoleName()
    {
	return roleName;
    }

    public void setPrincipal(String principal)
    {
	this.principal = principal;
    }

    public String getPrincipal()
    {
	return principal;
    }    
}
