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
 * JDOQueryException.java
 *
 * Created on March 28, 2000
 */

package com.sun.jdo.api.persistence.support;

/** 
 *
 * @author  Michael Bouschen
 * @version 0.1
 */
public class JDOQueryException 
    extends JDOUserException
{
    /**
     * Creates a new <code>JDOQueryException</code> without detail message.
     */
    public JDOQueryException() 
    {
    }

    /**
     * Constructs a new <code>JDOQueryException</code> with the specified detail message.
     * @param msg the detail message.
     */
    public JDOQueryException(String msg) 
    {
        super(msg);
    }
    
    /**
      * Constructs a new <code>JDOQueryException</code> with the specified detail message
      * and nested Exception.
      * @param msg the detail message.
      * @param nested the nested <code>Exception</code>.
      */
    public JDOQueryException(String msg, Exception nested) 
    {
        super(msg, nested);
    }
}
