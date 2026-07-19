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


package com.sun.s1asdev.jdbc.stmtcaching.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface SimpleBMP
        extends EJBObject {
    public boolean testHit() throws RemoteException;
    public boolean testMiss() throws RemoteException;
    public boolean testHitColumnIndexes() throws RemoteException;
    public boolean testHitColumnNames() throws RemoteException;
}
