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


package com.sun.s1peqe.ejb.cmp.preselect.ejb;

import java.util.*;
import javax.ejb.*;
import java.rmi.RemoteException;

public interface ItemHome extends EJBHome {
    
    public ItemRemote create (String id, String name, double price) throws CreateException, RemoteException;
    
    public ItemRemote findByPrimaryKey (String id)
        throws FinderException, RemoteException;     
}
