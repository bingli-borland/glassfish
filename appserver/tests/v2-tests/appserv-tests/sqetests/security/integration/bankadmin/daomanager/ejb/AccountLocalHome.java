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

import java.util.Collection;
import javax.ejb.CreateException;
import javax.ejb.EJBLocalHome;
import java.util.Date;
import javax.ejb.FinderException;

public interface AccountLocalHome extends javax.ejb.EJBLocalHome
{
	public AccountLocal createAccount (AccountDataObject dao)
	throws javax.ejb.CreateException;
        public AccountLocal findByPrimaryKey(String id) throws javax.ejb.FinderException;
}
