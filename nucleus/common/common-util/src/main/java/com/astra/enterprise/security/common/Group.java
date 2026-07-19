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


package com.astra.enterprise.security.common;

/**
 * This class implements the EJB concept of a Group. A Group is
 * a privilege attribute that several Principals share. Or, in
 * in other words, several Principals belong to a same group.
 *
 * @author Harish Prabandham
 */
public class Group extends PrincipalImpl {
    /** Creates a new Group attribute */
    public Group(String name) {
	super(name);
    }

    public boolean equals(Object other) {
	if(other instanceof Group) {
	    return getName().equals(((Group)other).getName());
	} else {
	    return false;
	}
    }
    public int hashCode() {
	return getName().hashCode();
    }
}
