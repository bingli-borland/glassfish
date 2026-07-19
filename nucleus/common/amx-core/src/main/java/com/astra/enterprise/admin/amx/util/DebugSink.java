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
public interface DebugSink
{
    /**
    Output a message without a newline.

    @param o	the Object to output
     */
    public void print(Object o);

    /**
    Output a message with a newline.

    @param o	the Object to output
     */
    public void println(Object o);

}


