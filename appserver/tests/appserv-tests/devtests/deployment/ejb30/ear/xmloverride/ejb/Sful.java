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


package com.sun.s1asdev.deployment.ejb30.ear.xmloverride;

import javax.ejb.Remote;
	
@Remote
public interface Sful
{
    public String hello();

    public String goodNight(String message);

    public String goodNight(String message1, String message2);

    public String bye();
}
