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

import org.omg.CORBA.ORB;


@Singleton
@Startup
@DependsOn("ejb-ejb31-full-ear-web.war#HelloS2")
public class HelloS {

    @PostConstruct
    public void init() {
        System.out.println("In HelloS::init()");
    }

    @PreDestroy
    private void destroy() {
	System.out.println("HelloS::destroy()");
    }

}


