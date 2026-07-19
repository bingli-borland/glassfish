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


package test.beans;

import javax.enterprise.context.RequestScoped;
import javax.interceptor.Interceptors;


@RequestScoped
@Preferred
@Interceptors({TransactionInterceptor.class, SecureInterceptor.class})
public class TestBean {

    public void m1() {
        System.out.println("TestBean::m1 called");
    }

    public void m2() {
        System.out.println("TestBean::m2 called");
    }

}
