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


package com.sun.s1asdev.jdbc.transactions.test2.ejb;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.*;
import java.io.*;

public interface bmsample1home extends EJBHome
{
    public bmsample1 create() throws CreateException, java.rmi.RemoteException;
}
