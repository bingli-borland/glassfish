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


package test.framework;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Inject;

import test.beans.Preferred;
import test.beans.TestBean;
import test.beans.TestNamedBean;


public class TestFrameworkClassWithSetterAndFieldInjection {
    
    @Inject TestNamedBean tnb;

    private TestBean tb;
    
    private String msg = "";

    private boolean postConstructCalled = false;
    private boolean preDestroyCalled = false;

    // must have default no-arg constructor or weld will puke
    public TestFrameworkClassWithSetterAndFieldInjection() {
    }

    public TestFrameworkClassWithSetterAndFieldInjection(String magicKey){
        if(!magicKey.equals("test")) throw new RuntimeException();
    }
    
    
    @Inject
    public void setTestBean(@Preferred TestBean tb){
        System.out.println("Setter based injection " +
                "into a framework class" + tb);
        this.tb = tb;
        if (tb == null) {
            msg += "Constructor injection in a test framework class failed";
        }
        
    }
    
    @PostConstruct
    private void beanPostConstruct() {
        this.postConstructCalled = true;
        if (tnb == null) {
            msg += "regular field injection in a test framework class failed";
        }
    }

    @PreDestroy
    private void beanPreDestroy() {
        this.preDestroyCalled = true;
    }

    public String getInitialTestResults() {
        if (!postConstructCalled)
            msg += "PostConstruct was not called in test framework class";
        String response = msg;
        msg = "";
        return response;
    }

    public String getFinalTestResults() {
        if (!preDestroyCalled)
            msg += "PreDestroy was not called " + "in test framework class";
        return msg;
    }
}
