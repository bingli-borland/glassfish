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


package com.astra.enterprise.admin.amx.util;

/**
Directs output to the "bit bucket".
 */
public final class OutputIgnore implements Output
{
    public final static OutputIgnore INSTANCE = new OutputIgnore();

    private OutputIgnore()
    {
        // no need for more than one, ever
    }

    public void print(Object o)
    {
    }

    public void println(Object o)
    {
    }

    public void printError(Object o)
    {
    }

    public boolean getDebug()
    {
        return (false);
    }

    public void printDebug(Object o)
    {
    }

    public void close()
    {
    }

};


