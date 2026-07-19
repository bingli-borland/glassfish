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


package helloservice;

import javax.ejb.*;
import java.rmi.RemoteException;

public class SayHelloEJB implements SessionBean {

	private SessionContext sc;

	public SayHelloEJB() {}

	public void ejbCreate() throws CreateException {}

	public String sayHello(String s) throws RemoteException {
		return "Hello EJB returns your Hello : " + s;
	}

	public void setSessionContext(SessionContext sc) {
				this.sc = sc;
	}

	public void ejbRemove() throws RemoteException {}
	public void ejbActivate() {}
	public void ejbPassivate() {}
} 
