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

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import javax.ejb.EJBException;
import javax.ejb.Singleton;
import javax.ejb.Startup;
import javax.inject.Inject;

import org.omg.CORBA.ORB;

@Singleton
@Startup
public class SingletonBean {

    @Resource
    private ORB orb;

    @Inject
    Foo foo;
    @Inject
    TestBean tb;
    
    Bar b;
    
    @Inject
    public SingletonBean(Bar b){
        this.b = b;
    }

    @PostConstruct
    public void init() {
        System.out.println("In SingletonBean::init()");
        System.out.println("orb = " + orb);
        if (orb == null) {
            throw new EJBException("null ORB");
        }
    }

    public String hello() {
        System.out.println("In SingletonBean::hello()");
        return "hello, world!\n";
    }

    public void testError() {
        throw new Error("test java.lang.Error");
    }

    public String testInjection() {
        if (foo == null)
            return "foo is null";
        if (tb == null)
            return "tb is null";
        if (!foo.testInjection())
            return "testInjection in Foo failed";
        if (b == null)
            return "Constructor Injection of bean failed"; 
        return "";
    }

    @PreDestroy
    public void destroy() {
        System.out.println("In SingletonBean::destroy()");
    }

}
