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


package com.astra.enterprise.tests.ejb.sample;

/**
 * @author mvatkina
 */
public class SimpleBase implements SimpleInterface {

    public String saySomething() {
        return "in SimpleBase";
    }

    public String testJPA() {
        throw new IllegalStateException("Should not be called in base class!!!!");
    }

}
