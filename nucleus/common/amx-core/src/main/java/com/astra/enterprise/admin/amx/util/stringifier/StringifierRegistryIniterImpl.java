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


/**
	Registers all standard Stringifiers.
 */
public class StringifierRegistryIniterImpl implements StringifierRegistryIniter
{
	private final StringifierRegistry	mRegistry;
	
		public
	StringifierRegistryIniterImpl( StringifierRegistry registry )
	{
		mRegistry			= registry;
		
		registerTypes();
	}
	
		void
	registerTypes()
	{
		if ( mRegistry.lookup( Iterator.class ) == null )
		{
			add( Iterator.class, IteratorStringifier.DEFAULT );
			add( Collection.class, CollectionStringifier.DEFAULT );
			add( Object.class, SmartStringifier.DEFAULT );
		
			add( java.security.Provider.class, ProviderStringifier.DEFAULT );
		}
	}

	
		public void
	add( Class theClass, Stringifier theStringifier )
	{
		mRegistry.add( theClass, theStringifier );
	}
	
		public StringifierRegistry
	getRegistry()
	{
		return( mRegistry );
	}
	
}



