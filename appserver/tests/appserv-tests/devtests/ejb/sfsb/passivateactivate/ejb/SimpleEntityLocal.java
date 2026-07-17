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


package com.sun.s1asdev.ejb.sfsb.passivateactivate.ejb;

import javax.ejb.*;
import java.rmi.*;

public interface SimpleEntityLocal
    extends EJBLocalObject
{
    public String getName();

    public void setName(String val);
}
