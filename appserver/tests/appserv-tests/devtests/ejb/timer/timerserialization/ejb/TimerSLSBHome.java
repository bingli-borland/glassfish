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

import javax.ejb.EJBLocalHome;
import javax.ejb.CreateException;

public interface TimerSLSBHome
    extends EJBLocalHome
{
	TimerSLSB create()
        throws CreateException;
}
