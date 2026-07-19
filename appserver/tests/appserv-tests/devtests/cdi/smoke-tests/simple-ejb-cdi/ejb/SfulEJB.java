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


package com.sun.s1asdev.cdi.ejb.hello.session;

import javax.ejb.Stateful;
import javax.inject.Inject;

@Stateful
public class SfulEJB implements Sful
{
    @Inject TestBean tb; // field injection

/*
@todo: check why constructor injection doesn't work
    TestBean tb;
    @Inject
    public SfulEJB(TestBean tb){
        this.tb = tb;
        if (tb == null) throw new RuntimeException("tb is null");
    }
*/
    public String hello() {
        System.out.println("In SfulEJB:hello()");
        if (tb != null) return "hello";
        else return null;
    }

}
