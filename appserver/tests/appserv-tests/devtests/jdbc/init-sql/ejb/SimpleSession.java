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


package com.sun.s1asdev.jdbc.initsql.ejb;

import javax.ejb.*;
import java.rmi.*;
import javax.sql.DataSource;

public interface SimpleSession extends EJBObject {
    public boolean test1(boolean caseSensitive) throws RemoteException;
}
