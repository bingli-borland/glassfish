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

import java.rmi.RemoteException;

public class SayHelloImpl implements SayHello {

	public String message ="Bonjour ";

	public String sayHello(String s) throws RemoteException {
		return message + s;
	}
} 
