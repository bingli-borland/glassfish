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

import javax.ejb.EJBLocalObject;
import java.rmi.RemoteException;

public interface VersionChecker extends EJBLocalObject {
    int getVersion() ;
}
