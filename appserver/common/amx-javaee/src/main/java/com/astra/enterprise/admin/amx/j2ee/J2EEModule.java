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

/**
 */
public interface J2EEModule extends J2EEDeployedObject
{
		
	/**
		Note that the Attribute name is case-sensitive
		"javaVM" as defined by JSR 77.
		
	 	@return String[] of ObjectName
	 */
 	@ManagedAttribute
	public String[]	getjavaVMs();
	
}
