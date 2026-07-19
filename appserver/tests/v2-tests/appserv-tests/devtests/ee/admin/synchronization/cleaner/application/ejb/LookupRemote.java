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


package com.sun.devtest.admin.notification.lookup.ejb;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;
import java.math.*;

/**
 *
 */
public interface LookupRemote extends EJBObject {

    /**
     */
    public BigDecimal dollarToYen(BigDecimal dollars) throws RemoteException;

    /**
     */
    public BigDecimal yenToEuro(BigDecimal yen) throws RemoteException;

    public boolean lookupResource(String jndiName) throws RemoteException;
}
