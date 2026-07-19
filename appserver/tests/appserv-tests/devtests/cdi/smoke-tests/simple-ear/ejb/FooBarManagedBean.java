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

import javax.annotation.*;

@ManagedBean("foobarmanagedbean")
public class FooBarManagedBean {

    @PostConstruct
    private void init() {
	System.out.println("In FooBarManagedBean::init() " + this);
    }
    
    @PreDestroy
    private void destroy() {
	System.out.println("In FooBarManagedBean::destroy() ");
    }

}
