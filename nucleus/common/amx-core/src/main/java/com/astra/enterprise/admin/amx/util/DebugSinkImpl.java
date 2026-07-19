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

import java.io.PrintStream;

/**
 */
public final class DebugSinkImpl implements DebugSink
{
    private final PrintStream mPrintStream;

    public DebugSinkImpl(final PrintStream out)
    {
        mPrintStream = out;
    }

    public void print(final Object o)
    {
        mPrintStream.print("" + o);
    }

    public void println(Object o)
    {
        mPrintStream.println("" + o);
    }

}


