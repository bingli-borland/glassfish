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


package com.sun.s1asdev.ejb.ejb32.mdb.ejb;

import javax.interceptor.AroundInvoke;
import javax.interceptor.InvocationContext;

/**
 * @author David Blevins
 */
public class EnsureProxied {

    @AroundInvoke
    public Object invoke(InvocationContext context) throws Exception {
        context.getContextData().put("data", " - intercepted");
        return context.proceed();
    }
}
