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


package test.ejb.session;

import javax.annotation.PostConstruct;
import javax.ejb.Remote;
import javax.ejb.Stateless;
import javax.enterprise.inject.spi.BeanManager;
import javax.inject.Inject;

import test.beans.BeanToTestTimerUse;
import test.beans.TestApplicationScopedBean;
import test.beans.TestRequestScopedBean;

@Stateless
@Remote( { HelloSless.class })
public class HelloStatelessRemoteBean implements HelloSless {

    @Inject
    TestApplicationScopedBean tasb;
    @Inject
    TestRequestScopedBean trsb;

    @Inject
    BeanManager bm;
    
    @Inject BeanToTestTimerUse timerBeanTest;

    @PostConstruct
    public void afterCreate() {
        System.out
                .println("In StatelessRemoteBean::afterCreate() marked as PostConstruct");
    }

    public String hello() {
        System.out.println("In HelloStatelessRemoteBean:hello()");
        String msg = "hello";
        System.out.println("tasb=" + tasb);
        System.out.println("trsb=" + trsb);
        if (tasb == null)
            msg += "Injection of Application scoped bean in EJB remote method failed";
        if (trsb == null)
            msg += "Injection of Request scoped bean in EJB remote method failed";
        
        if (!timerBeanTest.getResult()) 
            msg += "Injection of session scoped bean into EJB timer beans failed";
                
        return msg;
    }
}
