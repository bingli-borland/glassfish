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
	Interface for adding a Stringifier.
 */
public interface StringifierRegistryIniter
{
	/**
		Add a mapping from the class to its Stringifier
	 */
	public void					add( Class theClass, Stringifier theStringifier );
	
	/**
		Get the registry in use by this Stringifier
	 */
	public StringifierRegistry	getRegistry();
}



