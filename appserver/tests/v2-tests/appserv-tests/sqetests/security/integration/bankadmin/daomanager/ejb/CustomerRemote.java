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


package com.sun.s1peqe.security.integration.bankadmin.daomanager;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface CustomerRemote extends javax.ejb.EJBObject
{
  public String getCustomerID() throws java.rmi.RemoteException;
  public String getCustomerName() throws java.rmi.RemoteException;
  public void setCustomerName(String name) throws java.rmi.RemoteException;
  public void addAccount(AccountDataObject ado) throws java.rmi.RemoteException;
  public boolean TestCallerInRole() throws java.rmi.RemoteException;

}
