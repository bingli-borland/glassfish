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


package com.acme;

import javax.interceptor.InvocationContext;
import javax.interceptor.AroundInvoke;


public class InterceptorSuper {

    @AroundInvoke
    protected Object roundInvoke(InvocationContext c) throws Exception {
	throw new RuntimeException("Should not reach here");
    }

}
