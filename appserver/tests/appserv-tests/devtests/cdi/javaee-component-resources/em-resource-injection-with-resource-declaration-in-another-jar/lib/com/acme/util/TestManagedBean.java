/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.acme.util;

import javax.annotation.ManagedBean;
import javax.inject.Inject;

@ManagedBean
public class TestManagedBean {
    @Inject
    private TestDependentBeanInLib tdbl;
    
    public boolean isInjectionSuccessful(){
        return tdbl != null;
    }

}
