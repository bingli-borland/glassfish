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


package com.sun.s1asdev.ejb.ejb30.ee.local_sfsb;

import javax.ejb.Local;
	
@Local
public interface Sful
{
    public String hello();

    public void incrementCounter();

    public int getCounter();

    public void setSfulRef(Sful ref);

    public Sful getSfulRef();

}
