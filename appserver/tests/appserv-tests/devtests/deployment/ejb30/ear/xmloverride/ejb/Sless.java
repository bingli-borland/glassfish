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
public interface Sless
{
    public String hello();

    public String goodMorning();

    public String goodBye();
}
