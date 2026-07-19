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


package com.sun.ejb.containers;

import java.io.Serializable;

public class TimerPrimaryKey implements Serializable
{
    public String timerId;

    public TimerPrimaryKey() {}

    public TimerPrimaryKey(String pk)
    {
        timerId = pk;
    }

    public String getTimerId() {
        return  timerId;
    }

    public boolean equals(Object other)
    {
	if ( other instanceof TimerPrimaryKey ) {
            TimerPrimaryKey tpk = (TimerPrimaryKey) other;
	    return (tpk.timerId.equals(timerId));
        }
	return false;
    }

    public int hashCode()
    {
	return timerId.hashCode();
    }

    public String toString()
    {
	return timerId;
    }
}
