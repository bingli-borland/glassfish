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


package com.sun.s1asdev.ejb.ejb30.sfsb.lifecycle.ejb;

import javax.ejb.PostActivate;

public class LifecycleListener {

    public LifecycleListener() {
    }

    @PostActivate
    public void postActivate(Object target) {
        ((SFSBEJB) target).postActivate();
    }

}
