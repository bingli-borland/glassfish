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
 
import java.rmi.Remote;
import java.rmi.RemoteException;
 
 /*
  * This interface  is the service endpoint interface for a simple webservices 
  * interfacing a simple EJB
  * 
  * @author Jerome Dochez
  */
 public interface WebServiceToEjbSEI extends Remote {
 	
 	/*
 	 * Invoke the ejb
 	 */ 	
 	 public String payload(String requestInfo) throws RemoteException;
 	 
 }
