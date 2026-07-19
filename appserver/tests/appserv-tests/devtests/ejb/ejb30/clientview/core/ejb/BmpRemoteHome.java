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


package com.sun.s1asdev.ejb.ejb30.clientview.core;

import javax.ejb.*;
import java.rmi.RemoteException;

public interface BmpRemoteHome extends BmpRemoteHomeSuper
{
    BmpRemote findByPrimaryKey(String s) throws RemoteException, CreateException;    
}
