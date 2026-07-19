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
 * SCODate.java
 *
 * created April 5, 2000
 *
 * @author Marina Vatkina
 * @version 1.0
 */

package com.sun.jdo.spi.persistence.support.sqlstore;

public interface SCODate extends SCO
{
	/**
	 * Sets initial date value without notifying the owner object
	 *
	 * @param time in milliseconds
	 */
	void setTimeInternal(long time);
}
