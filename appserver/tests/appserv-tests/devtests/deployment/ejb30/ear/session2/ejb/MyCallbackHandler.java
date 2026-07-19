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


package com.sun.s1asdev.ejb.ejb30.hello.session2;

import javax.annotation.PreDestroy;
import javax.interceptor.InvocationContext;

public class MyCallbackHandler {

    @PreDestroy 
    public void myPreDestMethod(InvocationContext invCtx) {
        System.out.println("In MyCallbackHandler::myPreDestMethod ");
        
        try {
            invCtx.proceed();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }


}
