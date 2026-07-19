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


package com.sun.s1asdev.ejb.stubs.proxy;

import javax.ejb.*;


public interface BmpHome extends EJBLocalHome
{
    Bmp create(String s) throws CreateException;
    Bmp findByPrimaryKey(String s) throws CreateException;    
}
