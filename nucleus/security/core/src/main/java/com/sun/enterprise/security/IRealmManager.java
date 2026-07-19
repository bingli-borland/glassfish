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


package com.sun.enterprise.security;

/**
 * This is an remote interface provided to the RealmManager
 * This allows the realms to be updated while the server is
 * running.
 * @author Harpreet Singh (harpreet.singh@sun.com)
 */
public interface IRealmManager extends java.rmi.Remote{

    /** 
     * This refreshes the realm information. This is used by 
     * a client program e.g. realmtool. The client manipulates
     * the realm information and then calls this method. This then
     * updates the realm information in an already running server.
     * If the server is not running the call should not be made. 
     * This interface is obtained by looking up the <i>RealmManager</> 
     * from the Naming service.
     * @param String realmName
     */
    public void refreshRealms(String realmName) 
	throws java.rmi.RemoteException;
}
