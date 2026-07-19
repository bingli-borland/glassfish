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


package com.sun.s1asdev.security.wss.defprovider.servlet.taxcal;

import java.rmi.RemoteException;
import java.rmi.Remote;


public interface StateTaxIF extends Remote{

	public double getStateTax(double income, double deductions) throws RemoteException;

}
