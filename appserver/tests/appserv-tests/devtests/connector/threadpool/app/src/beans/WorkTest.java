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


package beans;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface WorkTest extends EJBObject {
    void executeTest() throws RemoteException;
}
