/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.jdo.spi.persistence.support.sqlstore;

import java.sql.*;
import javax.transaction.*;

public interface Transaction extends com.sun.jdo.api.persistence.support.Transaction, Synchronization
{
	Connection getConnection();
	void releaseConnection();
	void replaceConnection();
	void setRollbackOnly() throws java.lang.IllegalStateException,
                            SystemException;
	void begin(javax.transaction.Transaction t);
}

