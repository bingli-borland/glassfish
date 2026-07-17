/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package com.sun.s1asdev.ejb.ejb30.hello.session;

import javax.ejb.Stateful;
import javax.ejb.RemoteInterface;

@Stateful
@RemoteInterface({Sful.class})
public class SfulEJB implements Sful
{

    public String hello() {
        System.out.println("In SfulEJB:hello()");
        return "hello";
    }

}
