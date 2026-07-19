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


package com.sun.s1asdev.ejb.ejb30.interceptors.session;

import java.lang.reflect.Method;

import javax.interceptor.InvocationContext;
import javax.interceptor.AroundInvoke;

import javax.ejb.*;
import javax.annotation.*;

public class ErrorRecoveryInterceptor {

    @Resource(name="sc") SessionContext sc;

    @EJB(name="foobar") Sless foobar;

    @AroundInvoke
    public Object interceptCall(InvocationContext ctx)
   	throws MyBadException, AssertionFailedException, Exception 
    {
	System.out.println("In ErrorREcoveryInterceptor");
	System.out.println("sless = " + foobar);
	System.out.println("sc = " + sc);

        Method method = ctx.getMethod();
        String methodName = method.getName();
        Object[] params = ctx.getParameters();
        boolean recoverFromError = false;
        Object retVal = ctx.proceed();

        if (methodName.equals("assertIfTrue")) {
            params[0] = new Boolean(false);
 
            try {
                ctx.setParameters(params);
            } catch (IllegalArgumentException illArgEx) {
                throw new MyBadException("Invalid type as argument", illArgEx);
            }

            retVal = ctx.proceed();
        }

        return retVal;
    }

}
