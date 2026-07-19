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


package wstoejb;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

/**
 *  Simple interface for a statefull session bean.
 * 
 * @author Jerome Dochez
 */
public interface StatefulSessionBean extends EJBObject {

	/**
	 * perform some kind of processing
	 * @param payload is the request info
	 * @return the processed info
	 * @throws RemoteException
	 */
	public String payLoad(String payload) throws RemoteException;	
}
