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


package com.sun.enterprise.security;

import java.security.BasicPermission;


/**
 * This object represents the permission to invoke on a set of CORBA objects
 * that are not EJBs.
 * The name is the CORBA Object's name (currently only "*" is supported).
 * The actions are the methods on the object.
 *
 * This class extends BasicPermission to support wildcard matching.
 */
public class CORBAObjectPermission extends BasicPermission {

    public CORBAObjectPermission() {
	
	super("*", "*");
    }

    public CORBAObjectPermission(String name) {

	super("*", "*");

	// currently only name "*" is supported
	if ( !name.equals("*") ) {
	    throw new RuntimeException("CORBAObjectPermission name must be *");
	}
    }

    public CORBAObjectPermission(String name, String actions) {

	super("*", actions);
	
	// currently only name "*" is supported
	if ( !name.equals("*") ) {
	    throw new RuntimeException("CORBAObjectPermission name must be *");
	}
    }
}
