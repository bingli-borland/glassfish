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

import java.io.Serializable;

import javax.enterprise.context.SessionScoped;
import javax.enterprise.inject.Instance;
import javax.inject.Inject;

@SessionScoped
public class TestSessionScopedBean implements Serializable{
    @Inject
    Instance<TestSingletonScopedBean> tssInstance;
    
    public TestSingletonScopedBean getSingletonScopedBean(){
        return tssInstance.get();
    }

}
