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

@Stateful
@StatefulTimeout(1) // defaults to 1 minute
public class StatefulBean2 {


    @PostConstruct
    public void init() {
        System.out.println("In StatefulBean2::init()");
    }

    public void hello() {
	System.out.println("In StatefulBean2::hello()");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("In StatefulBean2::destroy()");
    }



}
