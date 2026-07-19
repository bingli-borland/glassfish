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


package myejb;

import java.io.Serializable;
import java.rmi.RemoteException; 
import javax.ejb.SessionBean;
import javax.ejb.SessionContext;
import javax.ejb.EJBException;
import javax.naming.*;

public class InterestEJB implements SessionBean {

    private SessionContext sc;
    
    public InterestEJB(){}
    
    public void ejbCreate() throws RemoteException {
	System.out.println("In InterestEJB::ejbCreate !!");
    }

    public double calculateInterest(double balance, double period) {
        System.out.println(" Inside calculateInterest ");
        return (balance * period * 0.1);
    }

    public void setSessionContext(SessionContext sc) {
	
        this.sc = sc;
    }
    
    public void ejbRemove() throws RemoteException {}
    
    public void ejbActivate() {}
    
    public void ejbPassivate() {}
}
