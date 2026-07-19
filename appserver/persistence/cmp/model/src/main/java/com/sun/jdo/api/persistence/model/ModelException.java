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
 * ModelException.java
 *
 * Created on February 29, 2000, 12:22 PM
 */

package com.sun.jdo.api.persistence.model;

/** 
 *
 * @author  raccah
 * @version %I%
 */
public class ModelException extends Exception
{
	/**
	 * Creates new <code>ModelException</code> without detail message.
	 */
	public ModelException ()
	{
	}


	/**
	 * Constructs an <code>ModelException</code> with the specified detail message.
	 * @param msg the detail message.
	 */
	public ModelException (String msg)
	{
		super(msg);
	}
}
