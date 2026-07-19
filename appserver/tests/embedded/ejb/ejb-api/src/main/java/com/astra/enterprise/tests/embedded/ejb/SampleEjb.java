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


package com.astra.enterprise.tests.embedded.ejb;

import javax.ejb.Stateless;

/**
 * @author Jerome Dochez
 */
@Stateless
public class SampleEjb {

    public String saySomething() {
        return "Hello World";
    }
}
