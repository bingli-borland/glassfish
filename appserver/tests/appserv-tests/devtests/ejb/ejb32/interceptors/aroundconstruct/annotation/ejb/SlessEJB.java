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

import javax.ejb.*;
import javax.interceptor.*;
import javax.annotation.*;

@Stateless
@Interceptors({InterceptorA.class,InterceptorB.class})
public class SlessEJB extends BaseBean implements Sless {

    @EJB SlessEJB2 s2;

    public String sayHello() {
        verify("SlessEJB");
        return s2.sayHello();
    }

    @PostConstruct
    private void init() {
        System.out.println("**SlessEJB PostConstruct");
    }

}
