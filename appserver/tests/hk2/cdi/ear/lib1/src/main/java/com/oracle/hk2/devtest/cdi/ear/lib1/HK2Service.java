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


package com.oracle.hk2.devtest.cdi.ear.lib1;

import org.jvnet.hk2.annotations.Contract;

/**
 * @author jwells
 *
 */
@Contract
public interface HK2Service {
    public final static String LIB1 = "lib1";
    public final static String EJB1 = "ejb1";
    public final static String EJB2 = "ejb2";
    public final static String WAR1 = "war1";
    public final static String WAR2 = "war2";
    
    public String getComponentName();

}
