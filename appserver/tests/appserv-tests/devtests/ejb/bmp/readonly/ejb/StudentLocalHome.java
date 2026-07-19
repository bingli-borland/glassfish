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


package com.sun.s1asdev.ejb.bmp.readonly.ejb;

import javax.ejb.EJBLocalHome;

import javax.ejb.CreateException;
import javax.ejb.FinderException;

public interface StudentLocalHome extends EJBLocalHome {

    /**
     * Gets a reference to the remote interface to the StudentBean bean.
     * @exception throws CreateException
     *
     */
    public Student create(String studentId, String name)
        throws CreateException;

    /**
     * Gets a reference to the remote interface to the StudentBean object by Primary Key.
     * @exception throws FinderException.
     *
     */
 
    public Student findByPrimaryKey(String studentId) 
        throws FinderException;
}
