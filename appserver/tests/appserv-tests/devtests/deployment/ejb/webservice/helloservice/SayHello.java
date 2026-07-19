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


package helloservice;
 
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SayHello  extends Remote {
	public String sayHello(String name) throws RemoteException;
}
  	
