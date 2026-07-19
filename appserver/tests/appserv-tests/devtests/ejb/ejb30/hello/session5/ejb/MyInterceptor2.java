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


package com.sun.s1asdev.ejb.ejb30.hello.session5;

import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;
import javax.annotation.PostConstruct;

public class MyInterceptor2
{
    private static boolean postConstructCalled = false;

    static boolean getPostConstructCalled() {
        return postConstructCalled;
    }


    @PostConstruct 
    private void postConstruct(InvocationContext ctx) {
        postConstructCalled = true;
        System.out.println("MyInterceptor2::postConstruct called");
    }


}
