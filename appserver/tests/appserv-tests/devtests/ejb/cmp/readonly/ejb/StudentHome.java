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


package com.sun.s1asdev.ejb.cmp.readonly.ejb;

import javax.ejb.EJBHome;
import java.rmi.RemoteException;
import javax.ejb.CreateException;
import javax.ejb.FinderException;

public interface StudentHome extends EJBHome {

 /**
     * Gets a reference to the remote interface to the StudentBean bean.
     * @exception throws CreateException and RemoteException.
     *
     */
    public Student create(String studentId, String name)
        throws RemoteException, CreateException;

    /**
     * Gets a reference to the remote interface to the StudentBean object by Primary Key.
     * @exception throws FinderException and RemoteException.
     *
     */
 
    public Student findByPrimaryKey(String studentId) 
        throws FinderException, RemoteException;

    public java.util.Collection findFoo() throws FinderException, RemoteException;
    public Student findBar(String s) throws FinderException, RemoteException;

    public Student findByRemoteStudent(Student student) throws FinderException, RemoteException;

    // only to be called on read-only StudentHome
    public void testLocalCreate(String pk) throws RemoteException;
    public void testLocalRemove(String pk) throws RemoteException;
    public void testLocalFind(String pk) throws RemoteException;
    public void testFind(String pk) throws RemoteException;
}
