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

import java.util.Map;
import com.astra.enterprise.admin.amx.annotation.ManagedOperation;


/**
	Base interface only (for cluster and standalone server)
 */
public interface J2EELogicalServer extends J2EEManagedObject, StateManageable
{
	/**
	 * Start the application on this Server.
	 *
	 * @param appID The application ID
	 * @param optional Optional parameters supplied as name-value pairs
	 */
 	@ManagedOperation
	public void startApp(String appID, Map<String,String> optional);

	/**
	 * Stop the application on this Server.
	 *
	 * @param appID The application ID
	 * @param optional Optional parameters supplied as name-value pairs
	 */
 	@ManagedOperation
	public void stopApp(String appID, Map<String,String> optional);
}

