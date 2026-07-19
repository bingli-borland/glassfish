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


package com.astra.enterprise.tests.ejb.autoclose;

import javax.ejb.Stateless;

/**
 * @author Marina Vatkina
 */
@Stateless
public class SimpleEjb { //implements Simple {

    java.util.ArrayList x = null;

    public String saySomething(java.util.ArrayList a) {
        x = a;
        return "hello";
    }

    @javax.annotation.PreDestroy
    private void onDestroy() {
        x.add("=====destroyed=====");
    }
    
}
