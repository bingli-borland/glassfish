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

public interface AccountRemote extends javax.ejb.EJBObject
{
	public AccountDataObject getDAO() throws java.rmi.RemoteException;
}
