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


package test;

import javax.ejb.Stateless;

@Stateless(mappedName="myejb")
public class StatelessBean implements Sless {

    public String hello() {
        return "Hello";
    }
}
