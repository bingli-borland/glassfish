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


package com.sun.enterprise.admin.monitor.registry;

/**
 * Exception class to encompass exception events occuring while employing the
 * MonitoringRegistrationHelper to register or unregister Stats components
 * @author  Shreedhar Ganapathy
 */
public class MonitoringRegistrationException extends java.lang.Exception {
    
    /**
     * Creates a new instance of <code>MonitoringRegistrationException</code> without detail message.
     */
    public MonitoringRegistrationException() {
    }
    
    /**
     * Constructs an instance of <code>MonitoringRegistrationException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public MonitoringRegistrationException(String msg) {
        super(msg);
    }
	
	public MonitoringRegistrationException(String msg, Throwable cause){
		super(msg, cause);
	}
	
	public MonitoringRegistrationException(Throwable cause){
		super(cause);
	}
}
