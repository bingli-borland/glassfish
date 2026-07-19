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


import javax.ejb.*;
import java.rmi.*;

public interface TestHome extends EJBHome {
    Test create(int i) throws RemoteException, CreateException;
    Test findByPrimaryKey(int i) throws RemoteException, FinderException;
}
