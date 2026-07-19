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
public class HelloS2 {

    @PostConstruct
    public void init() {
        System.out.println("In HelloS2::init()");
    }

    @PreDestroy
    private void destroy() {
	System.out.println("HelloS2::destroy()");
    }

}


