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


package com.sun.s1peqe.connector.cci;

import javax.ejb.EJBLocalObject;

public interface CoffeeRemote extends EJBLocalObject {
    public void insertCoffee(String name, int quantity);

    public int getCoffeeCount();
}
