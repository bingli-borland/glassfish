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


package test;

public class FlushException extends Exception {

	String flushEx;

	public FlushException() {
		super();             // call superclass constructor
	}

	public FlushException(String flushException) {
		super(flushException);
		flushEx = flushException;
	}

	public String getError()
  	{
    		return flushEx;
  	}

}

		

