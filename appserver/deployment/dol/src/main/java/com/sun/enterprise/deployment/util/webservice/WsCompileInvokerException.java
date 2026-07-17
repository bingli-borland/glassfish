/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.enterprise.deployment.util.webservice;

/**
 * Represents an error in wscompile invocation 
 */

public class WsCompileInvokerException extends Exception 
{
	public WsCompileInvokerException() {}
        
	public WsCompileInvokerException(String s) 
	{
		super(s);
	}
}
