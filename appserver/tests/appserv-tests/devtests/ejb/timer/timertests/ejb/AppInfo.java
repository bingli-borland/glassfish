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


package com.sun.s1asdev.ejb.timer.timertests;

import java.io.Serializable;

public class AppInfo implements Serializable
{
    private String foo;

    public AppInfo(String f){
        foo = f;
    }

    public String toString()
    {
	return foo;
    }
}
