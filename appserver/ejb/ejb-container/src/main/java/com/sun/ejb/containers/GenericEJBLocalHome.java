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


package com.sun.ejb.containers;

import javax.ejb.EJBLocalHome;

public interface GenericEJBLocalHome extends EJBLocalHome {

    // Method through which internal object creation request will take place.
    public Object create(String intfClassName);

}
