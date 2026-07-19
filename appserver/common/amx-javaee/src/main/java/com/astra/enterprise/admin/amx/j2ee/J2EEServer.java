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

import javax.management.ObjectName;
import com.astra.enterprise.admin.amx.annotation.Description;
import com.astra.enterprise.admin.amx.core.AMXMBeanMetadata;

import com.astra.enterprise.admin.amx.annotation.ManagedAttribute;
import com.astra.enterprise.admin.amx.annotation.ManagedOperation;


/**
 */
@AMXMBeanMetadata(type=J2EETypes.J2EE_SERVER)
public interface J2EEServer extends J2EELogicalServer
{
	/**
	    Restart the server.
	    <b>Enterprise Edition only.</b>
	 */
 	@ManagedOperation
	public void restart();
	
	/**
		Note that the Attribute name is case-sensitive
		"deployedObjects" as defined by JSR 77.
		
	 	@return the ObjectNames as Strings
	 */
 	@ManagedAttribute
	public String[]	getdeployedObjects();
	
	
	/**
		In 8.1, there will only ever be one JVM for a J2EEServer.
		Note that the Attribute name is case-sensitive
		"javaVMs" as defined by JSR 77.
		
	 	@return the ObjectNames as Strings
	 */
 	@ManagedAttribute
	public String[]	getjavaVMs();
	
	/**
		There is always a single JVM for a J2EEServer.
		@return JVM
	 */
 	@ManagedAttribute
	public String		getjvm();
	
	/**
		Note that the Attribute name is case-sensitive
		"resources" as defined by JSR 77.
		
	 	@return the ObjectNames as Strings
	 */
 	@ManagedAttribute
	public String[]		getresources();
	
	
	/**
		Note that the Attribute name is case-sensitive
		"serverVendor" as defined by JSR 77.
		
	 	@return the server vendor, a free-form String
	 */
 	@ManagedAttribute
	public String		getserverVendor();
	
	/**
		Note that the Attribute name is case-sensitive
		"serverVersion" as defined by JSR 77.
		
	 	@return the server version, a free-form String
	 */
 	@ManagedAttribute
	public String		getserverVersion();


 	@ManagedAttribute
    @Description( "Get the ObjectName of the corresponding config MBean, if any" )
    public ObjectName getCorrespondingConfig();
}



