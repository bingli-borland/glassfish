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
 */
public interface DebugOut extends DebugSink
{
    /**
    Return true if debugging is on.
     */
    public boolean getDebug();

    /**
    Return the arbitrary identifier for this instance.
     */
    public String getID();

    /**
    If getDebug() returns true, output the arguments
     */
    public void debug(final Object... args);

    public void debugMethod(final String methodName, final Object... args);

    public void debugMethod(final String methodName, final String msg, final Object... args);

}


