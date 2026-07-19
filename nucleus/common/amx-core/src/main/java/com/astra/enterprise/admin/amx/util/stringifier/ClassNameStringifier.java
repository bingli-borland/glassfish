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

import com.astra.enterprise.admin.amx.util.ClassUtil;

public class ClassNameStringifier implements Stringifier
{
		public String
	stringify( Object o )
	{
		final String	className	= (String)o;
		
		return( ClassUtil.getFriendlyClassname( className ) );
	}
}
