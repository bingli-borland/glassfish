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

import javax.inject.Inject;

@Singleton
@Startup
public class SingletonBeanA {

    Bar bar;

    @Inject 
    public SingletonBeanA(Bar bar) {
        this.bar = bar;
    }

    @PostConstruct
    public void init() {
        System.out.println("In SingletonBeanA::init()");
	if( bar == null ) {
	    throw new EJBException("bar is null");
	}
	System.out.println("bar inject = " + bar);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("In SingletonBeanA::destroy()");
    }

    public Bar getBar() {
        return bar;
    }

}
