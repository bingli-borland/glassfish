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


package remoteview;

import javax.ejb.*;
import java.rmi.RemoteException;


public interface HelloHome extends EJBHome {

    HelloRemote create() throws CreateException, RemoteException;

}
