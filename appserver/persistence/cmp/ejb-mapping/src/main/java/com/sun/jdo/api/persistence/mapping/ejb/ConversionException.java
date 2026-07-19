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
 * ConversionException.java
 *
 */

package com.sun.jdo.api.persistence.mapping.ejb;

/** 
 *
 * @author Jie Leng 
 * @version %I%
 */
public class ConversionException extends Exception
{
    /**
     * Creates new <code>ConversionException</code> without detail message.
    */
    public ConversionException () {}

    /**
     * Constructs an <code>ConversionException</code> with the 
     * specified detail message.
     * @param msg the detail message.
    */
    public ConversionException (String msg) {
        super(msg);
    }
}
