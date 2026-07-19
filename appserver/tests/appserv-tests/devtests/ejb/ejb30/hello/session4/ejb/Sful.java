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


package com.sun.s1asdev.ejb.ejb30.hello.session4;

import javax.ejb.Remote;

@Remote
public interface Sful
{
    public void setId(String id);

    public Sful2 getSful2();

    public String hello();

    // defined on both remote business interfaces
    public void sameMethod();
    
}
