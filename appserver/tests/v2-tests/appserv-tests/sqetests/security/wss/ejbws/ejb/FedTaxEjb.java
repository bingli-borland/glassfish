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


import javax.ejb.SessionBean;
import javax.ejb.SessionContext;
import java.rmi.RemoteException;

/**
 * FedTax EJB WebService Bean implementation. Using in Web Services Security tests.
 *
 * @version 1.1  03 May 2004
 * @author Jagadesh Munta
 */

public class FedTaxEjb implements SessionBean {

    /**
     * Implements the service business method getFedTax as defined in the
     * Service Interface.
     */
    private SessionContext sc;
    private static final double FED_TAX_RATE = 0.2;

    public FedTaxEjb() {
    }

    public void ejbCreate() throws RemoteException {
	System.out.println("In FedTaxEjb::ejbCreate !!");
    }

    // Business service method implementation.
    public double getFedTax(double income, double deductions) {
        return ((income -  deductions) * FED_TAX_RATE);
    }

    public void setSessionContext(SessionContext sc) {
        this.sc = sc;
    }
    
    public void ejbRemove() throws RemoteException {
    }

    public void ejbActivate() {
    }

    public void ejbPassivate() {
    }
    
}
