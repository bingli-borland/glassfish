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
 * RpaHome.java
 *
 * Created on May 15, 2003, 5:21 PM
 */

package com.sun.devtest.admin.synchronization.api.security.shopping;
import javax.ejb.EJBHome;
/**
 *
 * @author  Harpreet Singh
 */
public interface RpaHome extends EJBHome{
    
    public RpaRemote create(java.lang.String shopperName) 
        throws java.rmi.RemoteException, javax.ejb.CreateException;
    
}
