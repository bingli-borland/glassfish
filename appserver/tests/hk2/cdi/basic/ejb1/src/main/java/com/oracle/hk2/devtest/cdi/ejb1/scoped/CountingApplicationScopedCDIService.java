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


package com.oracle.hk2.devtest.cdi.ejb1.scoped;

import javax.annotation.ManagedBean;
import javax.enterprise.context.ApplicationScoped;

/**
 * This is a CDI ApplicationScoped (a NormalScope) class that will be injected
 * into an HK2 service
 * 
 * @author jwells
 *
 */
@ApplicationScoped
@ManagedBean
public class CountingApplicationScopedCDIService {
    private static int constructedCount;  // static to be class wide
    
    private int methodCalledCount;  // not static, to be instance wide
    
    public CountingApplicationScopedCDIService() {
        synchronized (CountingApplicationScopedCDIService.class) {
            constructedCount++;
        }
    }
    
    public int getConstructedCount() {
        synchronized (CountingApplicationScopedCDIService.class) {
            return constructedCount;
        }
    }
    
    public int getNumberOfTimesMethodCalled() {
        return ++methodCalledCount;
    }

}
