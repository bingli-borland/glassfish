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


package com.acme.ejb.impl;

import javax.ejb.*;
import javax.annotation.*;


@Singleton
public class Singleton4 {

    @PostConstruct
    public void init() {
        System.out.println("In SingletonBean4::init()");
    }
    
    @PreDestroy
    public void destroy() {
        System.out.println("In SingletonBean4::destroy()");
    }



}
