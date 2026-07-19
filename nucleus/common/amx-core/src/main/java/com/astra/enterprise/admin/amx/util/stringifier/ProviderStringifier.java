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

import java.security.Provider;

/**
	Stringifies a java.security.Provider.
 */
 
public final class ProviderStringifier implements Stringifier
{
	public final static ProviderStringifier	DEFAULT	= new ProviderStringifier();
	
		public
	ProviderStringifier()
	{
	}
	
	
		public String
	stringify( Object object )
	{
		final Provider	provider	= (Provider)object;
		
		final StringBuffer	buf	= new StringBuffer();

		buf.append( provider.getInfo() );
		
		java.util.Iterator	iter	= provider.entrySet().iterator();
		while ( iter.hasNext() )
		{
			buf.append( iter.next().toString() + "\n" );
		}

		return( buf.toString() );
	}
}

