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


package servlet;

import java.rmi.*;
import javax.ejb.SessionBean;
import javax.ejb.SessionContext;

public class ServletHandlerTestImpl implements SessionBean {
    SessionContext sc;
    
    public String sayHello(String hello) throws RemoteException {
        return "salut " + hello;
    }
    
    public void ejbCreate() throws RemoteException {
	System.out.println("In SimpleServer:::ejbCreate !!");
    }
    
     public void setSessionContext(SessionContext sc) {
	
        this.sc = sc;
    }
    
    public void ejbRemove() throws RemoteException {}
    
    public void ejbActivate() {}
    
    public void ejbPassivate() {}   
}
