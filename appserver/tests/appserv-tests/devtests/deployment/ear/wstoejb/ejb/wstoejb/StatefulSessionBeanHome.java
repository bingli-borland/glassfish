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

import java.rmi.RemoteException;
import javax.ejb.EJBHome;
import javax.ejb.CreateException;

/**
 * Simple interface to create a statefull session bean
 * 
 * @author Jerome Dochez
 */
public interface StatefulSessionBeanHome extends EJBHome {

	public StatefulSessionBean create () throws RemoteException, CreateException;

}
