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


package com.sun.enterprise.util.zip;

public class ZipFileException extends Exception
{
    // the constructors are all package scope...
    ZipFileException(Throwable t)
    {
        super(t.toString());
    }

    ZipFileException(String s)
    {
        super(s);
    }

    ZipFileException()
    {
    }
}
