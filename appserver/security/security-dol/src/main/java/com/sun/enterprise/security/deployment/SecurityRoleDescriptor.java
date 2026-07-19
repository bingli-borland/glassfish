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

import com.sun.enterprise.deployment.web.SecurityRole;
import com.astra.enterprise.deployment.common.Descriptor;
import com.astra.enterprise.security.common.Role;

/**
    * I am an abstract role..
    *
    *@author Danny Coward
    */
public class SecurityRoleDescriptor extends Descriptor implements SecurityRole {
    
    /**
    * Construct a SecurityRoleDescriptor from the given role name and description.
    */
    public SecurityRoleDescriptor(String name, String description) {
	super(name, description);
    }
    
    /**
    * Construct a SecurityRoleDescriptor from the given role object.
    */
    
    public SecurityRoleDescriptor(Role role) {
	super(role.getName(), role.getDescription());
    }
    
    /**
    * Default constructor.
    */
    public SecurityRoleDescriptor() {
    }
    
    /**
    * Equality on rolename.
    */
    
    public boolean equals(Object other) {
	if (other instanceof SecurityRoleDescriptor &&
	    this.getName().equals( ((SecurityRoleDescriptor) other).getName() )) {
		return true;
	}
	return false;
    }
    
    /**
    * My hashcode.
    */
    
    public int hashCode() {
	return this.getName().hashCode();
    }
    
    /**
    * Formatted string representing my state.
    */    
    public void print(StringBuffer toStringBuffer) {
	toStringBuffer.append("SecurityRole ");
	super.print(toStringBuffer);
    }

}
