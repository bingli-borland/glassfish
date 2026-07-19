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

import javax.ejb.EJBLocalObject;

public interface AccountLocal extends javax.ejb.EJBLocalObject
{
	public AccountDataObject getDAO();
	

}
