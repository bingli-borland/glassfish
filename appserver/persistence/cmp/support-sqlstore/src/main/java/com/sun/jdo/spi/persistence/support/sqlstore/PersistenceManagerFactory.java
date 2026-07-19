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


/*
 * PersistenceManagerFactory.java
 *
 * Create on March 3, 2000
 */

package com.sun.jdo.spi.persistence.support.sqlstore;


import java.sql.*;

/**
 */
public interface PersistenceManagerFactory
	extends com.sun.jdo.api.persistence.support.PersistenceManagerFactory
{
	void registerPersistenceManager (PersistenceManager pm, javax.transaction.Transaction t);

	void releasePersistenceManager (PersistenceManager pm, javax.transaction.Transaction t);

	VersionConsistencyCache getVersionConsistencyCache();
}
