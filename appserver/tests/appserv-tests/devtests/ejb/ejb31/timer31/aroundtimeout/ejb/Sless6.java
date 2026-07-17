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


package com.sun.s1asdev.ejb.ejb31.aroundtimeout;

import javax.ejb.Remote;
	
@Remote
public interface Sless6
{
    public void verify();

    public void noaroundtimeout();

}
