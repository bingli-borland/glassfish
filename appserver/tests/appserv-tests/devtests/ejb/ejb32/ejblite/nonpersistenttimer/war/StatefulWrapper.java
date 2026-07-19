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


package com.sun.s1asdev.ejb32.ejblite.timer;

@javax.ejb.Local
public interface StatefulWrapper {

    public boolean doFooTest(boolean bmt);

    public void removeFoo() throws java.rmi.RemoteException, javax.ejb.RemoveException;
}
