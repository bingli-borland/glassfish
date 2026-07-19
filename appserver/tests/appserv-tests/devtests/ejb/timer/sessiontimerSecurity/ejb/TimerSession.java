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


package com.sun.s1asdev.ejb.timer.sessiontimersecurity;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface TimerSession extends EJBObject {
	public TimerHandle createTimer(int ms) throws RemoteException;

	public void dummyBusinessMethod() throws RemoteException;
}

