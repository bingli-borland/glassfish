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


package com.sun.s1asdev.ejb31.timer.nonpersistenttimer;

//@javax.ejb.Remote
public interface StatefulWrapper {

    public boolean doMessageDrivenTest(String jndiName, boolean jms);

    public boolean doFooTest(String jndiName, boolean jms);

    public void removeFoo() throws java.rmi.RemoteException, javax.ejb.RemoveException;
}
