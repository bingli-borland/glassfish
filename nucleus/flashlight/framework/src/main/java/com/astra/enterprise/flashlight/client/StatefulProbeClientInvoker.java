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


package com.astra.enterprise.flashlight.client;

public interface StatefulProbeClientInvoker extends ProbeClientInvoker {
	public Object invokeBefore(Object[] params);    
	public void invokeAfter(Object state, Object returnValue);
	public void invokeOnException(Object state, Object exceptionValue);
}
