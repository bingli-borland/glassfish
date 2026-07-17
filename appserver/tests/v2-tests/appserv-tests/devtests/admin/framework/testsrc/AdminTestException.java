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


package com.sun.enterprise.admin;

public class AdminTestException extends Exception
{
    /**
        Creates new <code>MBeanConfigException</code> without detail message.
    */
    
    public AdminTestException(int iLine, String strLine, String sampleLine)
    {
        super("AdminTest Compare Exception: line=" + iLine + "\n<<" + strLine + ">>\n<<" + sampleLine + ">> {sample}" );
    }

    public AdminTestException()
    {
        super();
    }


    /**
        Constructs an <code>MBeanConfigException</code> with the specified detail message.
        @param msg the detail message.
    */
    public AdminTestException(String msg)
    {
        super(msg);
    }
}
