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


package test.web;

import javax.annotation.*;
import javax.jms.Queue;

@ManagedBean("barmanagedbean")
public class BarManagedBean {
    @Resource(name="servletQueue")
    Queue def;

    public void sayHello() {
        System.out.println("Hello from BMB");
    }
}
