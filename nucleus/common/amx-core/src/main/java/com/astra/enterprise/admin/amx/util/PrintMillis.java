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
Useful for printing elapsed timings out. Example:

<code>
final PrintMillis	timer	= new PrintMillis();
...
timer.println( "start" );
...
timer.println( "middle" );
...
...
timer.println( "end" );
</code>
 */
public class PrintMillis
{
    private long mLast = System.currentTimeMillis();

    public PrintMillis()
    {
        mLast = System.currentTimeMillis();
    }

    /**
    Print out the milliseconds that have elapsed since the last call.
     */
    public void println(String msg)
    {
        final long elapsed = System.currentTimeMillis() - mLast;

        // this printing to System.out is BY DESIGN, so leave it.
        System.out.println((msg == null ? "" : msg) + ": " + elapsed);

        mLast = System.currentTimeMillis();
    }

}
