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


package statelesshello;

import java.io.Serializable;
import java.rmi.RemoteException; 
import javax.ejb.SessionBean;
import javax.ejb.SessionContext;
import javax.ejb.EJBException;
import javax.naming.*;

public class StatelesshelloEJB implements SessionBean {
    private SessionContext sc;
    
    public StatelesshelloEJB(){}
    
    public void ejbCreate() throws RemoteException {
	System.out.println("In ejbCreate !!");
    }

    public String sayStatelesshello() throws EJBException {
	System.out.println("StatelesshelloEJB is saying hello to user\n");
        return("A Big hello from stateless HELLO");
    }
    
    public void setSessionContext(SessionContext sc) {
	
        this.sc = sc;
    }
    
    public void ejbRemove() throws RemoteException {}
    
    public void ejbActivate() {}
    
    public void ejbPassivate() {}
}
