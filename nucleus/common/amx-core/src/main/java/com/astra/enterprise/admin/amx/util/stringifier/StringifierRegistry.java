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


package com.astra.enterprise.admin.amx.util.stringifier;



/**
	A registry for mapping classes to Stringifiers
 */
public interface StringifierRegistry
{
	/**
		Add a mapping from a Class to a Stringifier
		
		@param theClass	the Class to which the Stringifier should be associated
		@param stringifier	the Stringifier for the class
	 */
		public void
	add( Class<?> theClass, Stringifier stringifier );
	
	
	/**
		Lookup a Stringifier from a Class.
		
		@param theClass	the Class
		@return the Stringifier, or null if not found
	 */
		public Stringifier
	lookup( Class<?> theClass );
}



