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


package com.acme;

import javax.interceptor.InvocationContext;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptors;


import javax.ejb.*;
import javax.annotation.*;


@Stateful
@Interceptors(InterceptorB.class)
public class SfulEJB extends BaseBean {

    @EJB private SlessEJB sless;

    @Interceptors(InterceptorA.class)
    public SfulEJB() {}

    @Interceptors(InterceptorA.class)
    public String hello() {
        System.out.println("In SfulEJB:hello()");
        verify("SfulEJB");
	return sless.sayHello();
    }

    @Interceptors(InterceptorA.class)
    @Remove
    public void remove() {
        System.out.println("In SfulEJB:remove()");
    }

    @Interceptors(InterceptorA.class)
    @PostConstruct
    private void init0() {
	System.out.println("**SfulEJB PostConstruct");
        verifyMethod("init0");
    }

}
