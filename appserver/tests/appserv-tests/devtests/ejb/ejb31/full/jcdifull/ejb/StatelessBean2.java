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

import javax.inject.Inject;
import javax.inject.Named;
import javax.enterprise.event.Observes;

@Stateless
public class StatelessBean2 implements StatelessLocal2 {

    private Foo foo;

    @Inject
	public StatelessBean2(Foo f, Foo sr) {
	foo = f;
	System.out.println("In StatelessBean2()  foo = " + foo + 
			   " sr = " + sr);
    }

    @PostConstruct
	public void init() {
	System.out.println("In StatelessBean2::init()");
    }

    public void hello() {
	System.out.println("In StatelessBean2::hello() " +
			   foo);
    }

    @PreDestroy
	public void destroy() {
	System.out.println("In StatelessBean2::destroy()");
    }

    

}
