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


package com.sun.s1asdev.jdbc.reconfig.maxpoolsize.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface SimpleBMP extends EJBObject {
    public boolean test1(int maxPoolSize, boolean expectToPass, boolean useXA ) 
        throws RemoteException;
}
