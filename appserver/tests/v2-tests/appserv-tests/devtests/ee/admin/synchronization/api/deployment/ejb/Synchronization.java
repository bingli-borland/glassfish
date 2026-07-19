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


package com.sun.s1asdev.admin.ee.synchronization.api.deployment;

import javax.ejb.*;
import java.rmi.RemoteException;
import java.io.IOException;
import com.sun.enterprise.ee.synchronization.SynchronizationException;


public interface Synchronization
    extends EJBObject
{

	public boolean getFile(String instanceName, String sourceFile, 
		String destLoc) throws RemoteException;

	public boolean get(String instanceName, String name, String type,
		String destLoc) throws RemoteException;

	public boolean putFile(String instanceName, String sourceFile, 	
		String destDir) throws RemoteException;


}
