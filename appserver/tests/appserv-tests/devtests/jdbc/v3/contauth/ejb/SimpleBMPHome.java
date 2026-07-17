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

import javax.ejb.EJBLocalHome;
import javax.ejb.CreateException;

public interface SimpleBMPHome
    extends EJBLocalHome
{
    SimpleBMP create()
        throws CreateException;

}
