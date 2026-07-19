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


/*
 * $Header: /cvs/glassfish/appserv-api/src/java/com/sun/appserv/management/util/jmx/stringifier/AttributeStringifier.java,v 1.2 2007/05/05 05:31:04 tcfujii Exp $
 * $Revision: 1.2 $
 * $Date: 2007/05/05 05:31:04 $
 */
 
package com.astra.enterprise.admin.amx.util.jmx.stringifier;

import com.astra.enterprise.admin.amx.util.stringifier.SmartStringifier;
import com.astra.enterprise.admin.amx.util.stringifier.Stringifier;

import javax.management.Attribute;



public final class AttributeStringifier implements Stringifier
{
	public final static AttributeStringifier	DEFAULT	= new AttributeStringifier();
	
		public
	AttributeStringifier()
	{
	}
		public String
	stringify( Object o )
	{
		final Attribute	attr	= (Attribute)o;
		
		final String	prefix	= attr.getName() + "=";
		
		final String	stringValue	= SmartStringifier.toString( attr.getValue() );
		
		return( prefix + stringValue );
	}
}
