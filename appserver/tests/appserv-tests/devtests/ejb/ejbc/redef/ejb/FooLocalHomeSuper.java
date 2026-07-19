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


package com.sun.s1asdev.ejb.ejbc.redef;

import javax.ejb.EJBLocalHome;
import javax.ejb.CreateException;
import javax.ejb.RemoveException;


public interface FooLocalHomeSuper {
    void remove(Object o) throws RemoveException;

    FooLocal create () throws CreateException;

}
