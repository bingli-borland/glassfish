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


package  com.sun.appserv.sqe.security.wss.servletws.taxcal;

import java.rmi.RemoteException;
import java.rmi.Remote;


public interface FedTaxIF extends Remote{

	public double getFedTax(double income, double deductions) throws RemoteException;

}
