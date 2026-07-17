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


import javax.ejb.Stateless;
import javax.inject.Inject;


@Stateless
public class SlessEJB implements Sless {

    @Inject ImplicitTestBean tb; //Field Injection

    public String hello() {
        System.out.println("In SlessEJB:hello()");
        if (tb != null) return "hello";
        else return null;
    }

}
