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


package Bank;

public interface Account extends java.rmi.Remote {
  String name () throws java.rmi.RemoteException;
  float getBalance () throws java.rmi.RemoteException;
  void setBalance (float bal) throws java.rmi.RemoteException;
}
  
