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


package com.sun.s1asdev.ejb.ejb30.interceptors.bindings;

import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;
import javax.annotation.PostConstruct;
import javax.naming.InitialContext;
import javax.ejb.SessionContext;
import javax.annotation.Resource;

public class InterceptorA {

    @Resource SessionContext sessionCtx;
    
    @PostConstruct
    private void postConstruct(InvocationContext ctx) {
        try {
            ctx.proceed();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    @AroundInvoke
    Object aroundInvoke(InvocationContext ctx)
	        throws Exception {

        // access injected environment dependency
        System.out.println("invoked business interface = " +
                           sessionCtx.getInvokedBusinessInterface());

        // look up ejb-ref defined within default interceptor in ejb-jar.xml
        InitialContext ic = new InitialContext();
        Sless3 sless3 = (Sless3) ic.lookup("java:comp/env/ejb/Sless3");
        
        
        Common.aroundInvokeCalled(ctx, "A");
        return ctx.proceed();
    }
   
}
