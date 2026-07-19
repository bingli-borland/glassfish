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


/*
 * SimpleServer.java
 *
 * Created on September 13, 2004, 11:23 AM
 */

package stubprops;

import java.rmi.RemoteException; 
import java.rmi.Remote; 

/**
 * Simple WebServices Interface
 *
 * @author Jerome Dochez
 */
public interface SimpleServer extends Remote {
    
    public String sayHello(String who) throws RemoteException;
}
