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


package com.astra.enterprise.admin.amx.test;

import org.junit.Ignore;

@Ignore
class TestBase extends junit.framework.TestCase {

    /** some tests might need this */
    protected static void initBootUtil() {
        System.setProperty( "com.sun.aas.instanceRoot", "/tmp/amx-test" );
    }

    
    protected void
    checkAssertsOn() {
        try {
            assert false;
            throw new Error("Assertions must be enabled for unit tests");
        }
        catch (AssertionError a) {
            // OK, this is the desired outcome
        }
    }


    public TestBase() {
        checkAssertsOn();
    }
}






