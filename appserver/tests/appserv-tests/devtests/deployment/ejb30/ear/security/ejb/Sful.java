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


package com.sun.s1asdev.deployment.ejb30.ear.security;

import javax.ejb.Remote;
	
@Remote
public interface Sful
{
    public String hello();

    public String goodAfternoon();

    public String goodNight();
}
