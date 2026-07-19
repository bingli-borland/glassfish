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


package com.sun.s1asdev.ejb31.timer.nonpersistenttimer;

import javax.ejb.*;

public interface FooHome extends EJBLocalHome {

    Foo create() throws CreateException, EJBException;
}
