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


package com.astra.enterprise.tests.embedded.ejb.remoteejb;

import javax.ejb.Stateless;

/**
 * @author Jerome Dochez
 */
@Stateless
public class SampleEjb {

    public String saySomething() {
        String hello = "Hello World";
        System.out.println(hello);
        return hello;
    }
}
