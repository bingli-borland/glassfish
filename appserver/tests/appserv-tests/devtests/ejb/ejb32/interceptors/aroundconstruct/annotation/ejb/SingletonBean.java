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
import javax.annotation.*;
import javax.interceptor.*;

@Singleton
//@Startup
@Interceptors({InterceptorA.class,InterceptorB.class})
public class SingletonBean extends BaseBean implements Snglt {


    @EJB Sful sful;

    @PostConstruct
    public void init() {
        System.out.println("In SingletonBean::init()");
        sful.hello();
    }
    
    public String hello() {
        verify("SingletonBean");
	System.out.println("In SingletonBean::hello()");
        sful.remove();
	return "hello, world!\n";
    }

    @PreDestroy
    public void destroy() {
        System.out.println("In SingletonBean::destroy()");
    }
}
