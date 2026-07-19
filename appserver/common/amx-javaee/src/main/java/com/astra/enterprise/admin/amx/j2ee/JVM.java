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


package com.astra.enterprise.admin.amx.j2ee;

import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;


/**
	Identifies a Java VM being utilized by a server.
 */
@AMXMBeanMetadata(type=J2EETypes.JVM, leaf=true,singleton=true)
public interface JVM extends J2EEManagedObject
{
	/**
		Note that the Attribute name is case-sensitive
		"javaVendor" as defined by JSR 77.
	 */
 	@ManagedAttribute
	public String		getjavaVendor();
	
	/**
		Note that the Attribute name is case-sensitive
		"javaVersion" as defined by JSR 77.
	 */
 	@ManagedAttribute
	public String		getjavaVersion();
	
	/**
		Note that the Attribute name is case-sensitive
		"node" as defined by JSR 77.
	 
	 	@return the fully-qualified hostname
	 */
 	@ManagedAttribute
	public String	getnode();


}
