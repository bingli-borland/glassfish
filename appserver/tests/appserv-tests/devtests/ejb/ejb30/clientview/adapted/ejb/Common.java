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


package com.sun.s1asdev.ejb.ejb30.clientview.adapted;

import javax.ejb.*;

public interface Common 
{
    public static final int STATELESS = 0;
    public static final int STATEFUL = 1;

    void notSupported();
    void required();
    void requiresNew();
    void mandatory();
    void never();
    void supports();

}
