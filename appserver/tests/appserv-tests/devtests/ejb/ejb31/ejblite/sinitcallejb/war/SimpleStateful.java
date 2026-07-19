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
public class SimpleStateful {

     @PostConstruct
     private void init() {
	 System.out.println("In SimpleStateful:init()");
     }

    public void hello() {
	 System.out.println("In SimpleStateful:hello()");
    }

     @PreDestroy
     private void destroy() {
	 System.out.println("In SimpleStateful:destroy()");
     }

    

}
