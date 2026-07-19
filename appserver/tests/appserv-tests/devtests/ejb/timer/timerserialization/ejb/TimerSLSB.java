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


package com.sun.s1asdev.ejb.timer.timerserialization.ejb;

import javax.ejb.*;

public interface TimerSLSB
    extends EJBLocalObject
{

	public Timer createTimer(int ms);

}

