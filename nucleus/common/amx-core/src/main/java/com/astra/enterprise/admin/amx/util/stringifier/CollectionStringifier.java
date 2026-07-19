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

import java.util.Collection;
import java.util.Iterator;

public class CollectionStringifier implements Stringifier
{
	public final static CollectionStringifier DEFAULT = new CollectionStringifier( "," );
	
	public final String			mDelim;
	public final Stringifier	mElementStringifier;
	
		public 
	CollectionStringifier( String delim )
	{
		this( delim, SmartStringifier.DEFAULT );
	}
	
		public 
	CollectionStringifier( Stringifier elementStringifier )
	{
		this( ",", elementStringifier );
	}
	
		public 
	CollectionStringifier( String delim, Stringifier elementStringifier )
	{
		mDelim				= delim;
		mElementStringifier	= elementStringifier;
	}
	
		public String
	stringify( Object o )
	{
		final Collection	c		= (Collection)o;
		final Iterator		iter	= c.iterator();
		
		String	result	= IteratorStringifier.DEFAULT.stringify( iter, mDelim, mElementStringifier);
		
		return( result );
	}
	
	
		public static String
	toString( final Object o, final String delim )
	{
		final Collection	c		= (Collection)o;
		final Iterator		iter	= c.iterator();
		
		String	result	= IteratorStringifier.DEFAULT.stringify( iter, delim );
		
		return( result );
	}
}
