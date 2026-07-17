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


package com.sun.s1asdev.ejb.allowedmethods.ctxcheck;

import javax.ejb.*;

public interface HereLocal
    extends EJBLocalObject
{
    public void doSomethingHere();

    public void accessEJBObject();

    public void accessEJBLocalObject();

    public void accessEJBHome();

    public void accessEJBLocalHome();
}
