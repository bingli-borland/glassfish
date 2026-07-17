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


package com.sun.s1asdev.ejb.ejb30.hello.session2full;

import javax.interceptor.InvocationContext;

public class MyCallbackHandler {

    public void myPreDestroyMethod(InvocationContext invCtx) {
        System.out.println("In session2full.MyCallbackHandler::myPreDestroyMethod ");
        try {
            invCtx.proceed();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }


}
