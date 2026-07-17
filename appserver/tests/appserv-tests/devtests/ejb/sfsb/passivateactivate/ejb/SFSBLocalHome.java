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

import javax.ejb.EJBLocalHome;
import javax.ejb.CreateException;

public interface SFSBLocalHome
    extends EJBLocalHome
{
	public SFSBLocal create(String sfsbName)
            throws CreateException;
}
