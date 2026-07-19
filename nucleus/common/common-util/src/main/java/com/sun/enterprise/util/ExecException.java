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


package com.sun.enterprise.util;

/**
	 @author  Kedar
	@version 1.0
*/

public class ExecException extends Exception
{

    /**
		Creates new <code>ExecException</code> without detail message.
    */
    
	public ExecException()
	{
    }

	/**
		Constructs an <code>ExecException</code> with the specified detail message.
		@param msg the detail message.
    */
	
    public ExecException(String msg)
	{
        super(msg);
    }
}
