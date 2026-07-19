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

import java.util.Iterator;


/**
	Stringifies an Iterator, using an optional element Stringifier.
	
	Must be subclassed to provide Stringification of an element.
 */
 
public abstract class IteratorStringifierBase implements Stringifier
{
	public final String			mDelim;
	public final Stringifier	mElementStringifier;
	
		public 
	IteratorStringifierBase()
	{
		this( ObjectStringifier.DEFAULT );
	}
	
		public 
	IteratorStringifierBase( String delim )
	{
		this( delim, new SmartStringifier( delim ) );
	}
	
		public 
	IteratorStringifierBase( Stringifier elementStringifier )
	{
		this( ",", elementStringifier );
	}
	
		public 
	IteratorStringifierBase( String delim, Stringifier elementStringifier )
	{
		mDelim				= delim;
		mElementStringifier	= elementStringifier;
	}
	
		public String
	stringify( Object o )
	{
		assert( o != null );
		Iterator	iter	= (Iterator)o;
		
		return( this.stringify( iter, mDelim, mElementStringifier ) );
	}
	
	
	/*
		Subclass may choose to override this.
	 */
		protected abstract void
	stringifyElement(
		Object			elem,
		String			delim,
		StringBuffer	buf);
		
		
	
		public String
	stringify( Iterator iter, String delim, Stringifier stringifier )
	{
		assert( iter != null );
		
		StringBuffer	buf	= new StringBuffer();
	
		while ( iter.hasNext() )
		{
			final Object	elem	= iter.next();
			
			stringifyElement( elem, delim, buf );
			buf.append( delim );
		}
		
		// strip trailing delimiter
		final int	length	= buf.length();
		if ( length != 0 )
		{
			buf.setLength( length - delim.length() );
		}

		return( buf.toString() );
	}
	
	public final static IteratorStringifier DEFAULT = new IteratorStringifier( "," );
}

