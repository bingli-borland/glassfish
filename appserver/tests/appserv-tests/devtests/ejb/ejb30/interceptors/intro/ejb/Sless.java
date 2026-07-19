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


package com.sun.s1asdev.ejb.ejb30.interceptors.intro;

import javax.ejb.Remote;

@Remote
public interface Sless
{
    public String concatAndReverse(String one, String two);

    public boolean isGreaterShort(Number one, Number two);

    public double plus(short s, int ival, long lval);

}

