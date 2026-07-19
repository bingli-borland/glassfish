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

public interface CustomerHome extends EJBHome {
    
    public CustomerRemote create (String id, String name) throws RemoteException, CreateException;
    
    public CustomerRemote findByPrimaryKey (String id)
        throws FinderException, RemoteException;     
}
