/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.s1asdev.ejb.ejbc.redef;

import javax.ejb.*;

public interface FooLocal extends FooLocalSuper {

    // illegally override ejblocalobject methods.
    void remove() throws RemoveException;
    EJBLocalHome getEJBLocalHome();
    Object getPrimaryKey();
    boolean isIdentical(EJBLocalObject obj);

    void callHello();

}
