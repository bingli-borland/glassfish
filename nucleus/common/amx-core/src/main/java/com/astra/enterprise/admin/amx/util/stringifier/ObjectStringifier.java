/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.astra.enterprise.admin.amx.util.stringifier;

/**
	Useful as a default Stringifier even though it does nothing more than
	call toString().
 */
public final class ObjectStringifier implements Stringifier
{
		public String
	stringify( Object o )
	{
		return( o.toString() );
	}
	
	public final static ObjectStringifier DEFAULT = new ObjectStringifier();
}
