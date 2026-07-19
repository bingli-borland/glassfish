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


package com.sun.s1asdev.jdbc.connsharing.nonxa.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface SimpleSession2Home extends EJBHome
{
    SimpleSession2 create()
        throws RemoteException, CreateException;

}
