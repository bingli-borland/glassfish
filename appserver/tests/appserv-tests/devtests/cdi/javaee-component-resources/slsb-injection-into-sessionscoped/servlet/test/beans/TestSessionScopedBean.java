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
import javax.inject.Inject;
import javax.inject.Named;

import test.ejb.slsb.TestSLSB;

@Named
@SessionScoped
public class TestSessionScopedBean implements Serializable{

    @Inject
    TestSLSB statelessSessionBean;

    public TestSessionScopedBean() {
    }
    
    public boolean testSLSBAccess(){
        if (statelessSessionBean != null)
            return statelessSessionBean.statelessMethod1();
        else return false;
    }
    
}
