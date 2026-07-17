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


package com.sun.s1asdev.jdbc.contauth.ejb;

import javax.ejb.EJBLocalObject;
import java.rmi.*;

public interface SimpleBMP
    extends EJBLocalObject {
    public boolean test1();
    public boolean test2();
}
