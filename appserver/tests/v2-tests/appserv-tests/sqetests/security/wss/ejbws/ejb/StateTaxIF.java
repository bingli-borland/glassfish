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


package com.sun.appserv.sqe.security.wss.ejbws.taxcal;

import java.rmi.RemoteException;
import java.rmi.Remote;

/**
 * StateTax EJB WebService Bean Remote interface. Using in Web Services Security
 * tests.
 *
 * @version 1.1  03 May 2004
 * @author Jagadesh Munta
 */
public interface StateTaxIF extends Remote{
        /*
         * Interface to declare one business method - getFedTax method.
         */
	public double getStateTax(double income, double deductions)
            throws RemoteException;

}
