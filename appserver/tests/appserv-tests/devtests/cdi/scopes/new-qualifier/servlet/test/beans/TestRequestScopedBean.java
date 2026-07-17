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

import javax.enterprise.context.RequestScoped;

@RequestScoped
public class TestRequestScopedBean {
    private static int instantiationCount = 0;
    
    public TestRequestScopedBean(){
        instantiationCount++;
    }
    
    public int getInstantiationCount(){
        System.out.println("Instances of TestRequestScopedBean=" + instantiationCount);
        return this.instantiationCount;
    }

    
}
