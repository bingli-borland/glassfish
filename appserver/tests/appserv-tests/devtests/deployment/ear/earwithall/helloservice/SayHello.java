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

 /*
  * This is a minimum WebService interface
  */
  public interface SayHello  extends Remote {
  	
  	/*
  	 * @return a hello string
  	 */
  	 public String sayHello(String name) throws RemoteException;
  
  }
  	
