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


package com.astra.enterprise.devtests.web.@testpackage@;

import com.sun.appserv.test.BaseDevTest;

public class WebTest extends BaseDevTest {
    public static void main(String[] args) {
        new WebTest().run();
    }

    @Override
    protected String getTestName() {
        return "@dashed-name@";
    }

    @Override
    protected String getTestDescription() {
        return "@dashed-name@";
    }

    public void run() {
        try {
            // test content
        } finally {
            stat.printSummary();
        }
    }
}
