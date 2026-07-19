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


package com.sun.s1peqe.jndi.url.ejb;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface HTMLReader extends EJBObject {
 
   public StringBuffer getContents() 
      throws RemoteException, HTTPResponseException;

}
