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


package com.sun.s1asdev.ejb.bmp.handle.mix.ejb;

import java.util.ArrayList;
import javax.ejb.EJBObject;
import java.rmi.RemoteException;


public interface Course extends EJBObject {
 
    /**
     * Returns an arraylist of StudentIds taking the course.
     * @exception RemoteException 
     */
    public ArrayList getStudentIds() throws RemoteException;

    /**
     * Returns the name of the course.
     * @exception RemoteException 
     * 
     */
    public String getName() throws RemoteException;

    /**
     * Sets the name of the course.
     * @exception RemoteException 
     * 
     */
    public void setName(String name) throws RemoteException;

}
