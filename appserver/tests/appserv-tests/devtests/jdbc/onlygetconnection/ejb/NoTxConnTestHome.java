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


package com.sun.s1asdev.jdbc.onlygetconnection.ejb;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.util.*;
import java.io.*;

public interface NoTxConnTestHome extends EJBHome {
    public NoTxConnTest create() throws CreateException, java.rmi.RemoteException;
}
