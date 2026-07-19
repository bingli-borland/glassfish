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


package com.sun.s1peqe.transaction.txlao.ejb.beanB;

import javax.ejb.EJBObject;
import java.rmi.RemoteException;

public interface TxRemoteB extends EJBObject{
    public void firstXAJDBCSecondNonXAJDBC(String acc, float bal) throws RemoteException;
    public void firstNonXAJDBCSecondXAJDBC(String acc, float bal) throws RemoteException ;

    public void firstXAJDBCSecondXAJDBC(String acc, float bal) throws RemoteException ;

    public void firstNonXAJDBCSecondNonXAJDBC(String acc, float bal) throws RemoteException ;

    public void firstXAJMSSecondNonXAJDBC(String msg, String acc, float bal) throws RemoteException ;

    public void firstNonXAJDBCOnly(String acc, float bal) throws RemoteException ;
    public void rollbackXAJDBCNonXAJDBC(String acc, float bal)throws RemoteException;
    public void rollbackNonXAJDBCXAJDBC(String acc, float bal) throws RemoteException;
    public void delete(String dbURL,String account) throws RemoteException;
    public void delete(String account)  throws RemoteException;
    public void insert(String dbURL,String account, float balance) throws RemoteException;
    public void sendJMSMessage(String msg) throws RemoteException;
    public boolean verifyResults(String account, String resource, String resType)
    throws RemoteException;
}
