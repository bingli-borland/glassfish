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


package test.beans;

import javax.inject.Singleton;

//Simple TestBean to test CDI Singleton pseudo-scope.
@Singleton
//note: NOT serializable. So special care must be taken when injected
//into session scoped or conversation scoped bean
public class TestSingletonScopedBean {
    private static int instantiationCounter = 0;
    
    public TestSingletonScopedBean(){
        instantiationCounter++;
    }
    
    public int getInstancesCount(){
        return this.instantiationCounter;
    }
}
