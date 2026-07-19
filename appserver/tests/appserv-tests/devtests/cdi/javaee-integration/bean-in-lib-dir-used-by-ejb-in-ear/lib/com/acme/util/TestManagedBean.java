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


package com.acme.util;

import javax.annotation.ManagedBean;
import javax.inject.Inject;

@ManagedBean
public class TestManagedBean {
    @Inject
    private TestDependentBeanInLib tdb;

    @Inject
    private TestSessionScopedBeanInLib tssil;

    public boolean isInjectionSuccessful(){
        System.out.println("TestManagedBean:isInjectionSuccessful");
        System.out.println("TestDependentBean:" + tdb);
        System.out.println("TestSessionScopedBean:" + tssil);
        return (tdb != null) && (tssil != null);
    }

}
